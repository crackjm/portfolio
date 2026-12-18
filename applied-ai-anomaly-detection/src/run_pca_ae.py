"""Campaign PCA / AE: fixed shared splits, validation selection, no bootstrap."""
import os
os.environ.setdefault('CUBLAS_WORKSPACE_CONFIG', ':4096:8')
import argparse
import copy
import csv
import hashlib
import json
import random
import sys
import time
from datetime import datetime
from pathlib import Path

import numpy as np
import sklearn
import torch
from sklearn.decomposition import PCA
from sklearn.metrics import average_precision_score
from sklearn.preprocessing import StandardScaler
from metrics import evaluate_scores, select_validation_threshold, METRICS

ROOT = Path(__file__).resolve().parent
KS = [4, 8, 16]
STRUCTURES = {'basic': [24], 'wide': [64], 'deep': [64, 32]}
SEEDS = [0, 1, 2, 3, 4]


def write_csv(path, rows):
    if not rows:
        return
    with path.open('w', newline='', encoding='utf-8-sig') as f:
        w = csv.DictWriter(f, fieldnames=list(rows[0]))
        w.writeheader()
        w.writerows(rows)


def write_json(path, data):
    path.write_text(json.dumps(data, ensure_ascii=False, indent=2), encoding='utf-8')


def digest(path):
    return hashlib.sha256(path.read_bytes()).hexdigest()


def load_splits(folder):
    folds, test_ids = {}, []
    for fold in range(1, 6):
        parts = {}
        for name in ('train', 'validation', 'test'):
            with np.load(folder / f'fold_{fold}/{name}.npz', allow_pickle=False) as d:
                parts[name] = {k: d[k] for k in ('X', 'y', 'row_id')}
            a = parts[name]
            if a['X'].shape != (len(a['y']), 62) or not np.isfinite(a['X']).all():
                raise ValueError(f'Invalid Campaign features: fold {fold}, {name}')
            if a['y'].ndim != 1 or set(np.unique(a['y'])) != {0, 1}:
                raise ValueError('Each split must contain aligned binary labels.')
            if a['row_id'].shape != a['y'].shape:
                raise ValueError('Misaligned row IDs.')
        ids = np.concatenate([p['row_id'] for p in parts.values()])
        if not np.array_equal(np.sort(ids), np.arange(41188)):
            raise ValueError('Split overlap, missing rows, or wrong dataset.')
        expected_test = 8238 if fold <= 3 else 8237
        if [len(parts[n]['y']) for n in ('train','validation','test')] != [26360,41188-26360-expected_test,expected_test]:
            raise ValueError('Expected shared 64/16/20 partition sizes.')
        if sum(int(p['y'].sum()) for p in parts.values()) != 4640:
            raise ValueError('Incorrect Campaign anomaly count.')
        folds[fold] = parts
        test_ids.append(parts['test']['row_id'])
    if not np.array_equal(np.sort(np.concatenate(test_ids)), np.arange(41188)):
        raise ValueError('Test folds must cover the dataset exactly once.')
    return folds


def make_ae(dim, hidden, k):
    dims = [dim, *hidden, k, *reversed(hidden), dim]
    layers = []
    for i, (a,b) in enumerate(zip(dims, dims[1:])):
        layers.append(torch.nn.Linear(a,b))
        if i < len(dims)-2:
            layers.append(torch.nn.ReLU())
    return torch.nn.Sequential(*layers)


def ae_scores(model, x, device):
    model.eval()
    result = []
    with torch.no_grad():
        for start in range(0, len(x), 4096):
            batch = torch.as_tensor(x[start:start+4096],device=device)
            result.append((model(batch)-batch).square().mean(dim=1).cpu().numpy())
    return np.concatenate(result)


def fit_ae(xt, xv, hidden, k, seed, device, epochs, patience, history_path):
    random.seed(seed); np.random.seed(seed); torch.manual_seed(seed)
    if torch.cuda.is_available():
        torch.cuda.manual_seed_all(seed)
    model = make_ae(xt.shape[1],hidden,k).to(device)
    opt = torch.optim.Adam(model.parameters(),lr=0.001)
    train = torch.as_tensor(xt,device=device)
    generator = torch.Generator().manual_seed(seed)
    best, stale, best_epoch, state = float('inf'), 0, 0, None
    history = []
    started = time.perf_counter()
    for epoch in range(1,epochs+1):
        model.train(); total = 0.0
        order = torch.randperm(len(xt),generator=generator).to(device)
        for ids in order.split(64):
            batch = train[ids]
            opt.zero_grad(set_to_none=True)
            loss = (model(batch)-batch).square().mean()
            loss.backward(); opt.step()
            total += float(loss.detach()) * len(ids)
        mse = float(ae_scores(model,xv,device).mean())
        if not np.isfinite(mse) or not np.isfinite(total):
            raise ValueError('Non-finite AE loss.')
        history.append(dict(epoch=epoch,train_mse=total/len(xt),validation_mse=mse))
        if mse < best:
            best, stale, best_epoch = mse, 0, epoch
            state = {key:value.detach().cpu().clone() for key,value in model.state_dict().items()}
        else:
            stale += 1
        if stale >= patience:
            break
    model.load_state_dict(state)
    write_csv(history_path,history)
    return model, best_epoch, len(history), time.perf_counter()-started


def pca_scores(model,x):
    return np.square(x-model.inverse_transform(model.transform(x))).mean(axis=1)


def evaluate(model_name, fold, seed, k, structure, epoch, validation, test, vs, ts, folder):
    threshold = select_validation_threshold(validation['y'],vs)
    vm = evaluate_scores(validation['y'],vs,threshold)
    metrics = evaluate_scores(test['y'],ts,threshold)
    top = np.lexsort((test['row_id'],-ts))[:50]
    hits = int(test['y'][top].sum())
    row = dict(model=model_name,fold=fold,seed=seed,selected_k=k,selected_structure=structure,
               best_epoch=epoch,validation_ap=float(average_precision_score(validation['y'],vs)),
               validation_f1=vm['f1'],**metrics,precision_at_50=hits/50,
               recall_at_50=hits/int(test['y'].sum()),hits_at_50=hits)
    write_json(folder/'threshold.json',dict(method='validation-f1',threshold=threshold,
               validation_f1=vm['f1'],tie_break='largest threshold',prediction='score >= threshold'))
    for name,data,scores in [('validation',validation,vs),('test',test,ts)]:
        write_csv(folder/f'{name}_scores.csv',[dict(row_id=int(i),y_true=int(y),anomaly_score=float(s),
                  y_pred=int(s>=threshold)) for i,y,s in zip(data['row_id'],data['y'],scores)])
    write_csv(folder/'metrics.csv',[row])
    (folder/'COMPLETE.txt').write_text('Completed\n',encoding='utf-8')
    return row


def summarize(rows,out):
    fold_rows, summaries = [], []
    for name in ('PCA','Autoencoder'):
        selected = [r for r in rows if r['model']==name]
        fs = sorted({r['fold'] for r in selected})
        for f in fs:
            subset = [r for r in selected if r['fold']==f]
            row = dict(model=name,fold=f,runs=len(subset))
            for key in METRICS:
                values = [r[key] for r in subset]
                row[key+'_mean'] = float(np.mean(values))
                row[key+'_seed_std'] = float(np.std(values,ddof=1)) if len(values)>1 else ''
            fold_rows.append(row)
        if fs:
            row = dict(model=name,folds=len(fs),seeds_per_fold=1 if name=='PCA' else 5)
            for key in METRICS:
                values = [r[key+'_mean'] for r in fold_rows if r['model']==name]
                row[key+'_mean'] = float(np.mean(values))
                row[key+'_fold_std'] = float(np.std(values,ddof=1)) if len(values)>1 else ''
            summaries.append(row)
    write_csv(out/'run_metrics.csv',rows)
    write_csv(out/'fold_metrics.csv',fold_rows)
    write_csv(out/'summary.csv',summaries)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--splits-dir',type=Path,default=ROOT/'splits')
    parser.add_argument('--device',choices=['auto','cpu','cuda'],default='auto')
    parser.add_argument('--prepare-only',action='store_true',help='Validate input splits without training')
    args = parser.parse_args()
    folds = load_splits(args.splits_dir)
    print('Verified shared Campaign splits: 5 folds, 64/16/20, no bootstrap.',flush=True)
    if args.prepare_only:
        return
    device = torch.device('cuda' if torch.cuda.is_available() else 'cpu') if args.device=='auto' else torch.device(args.device)
    if device.type=='cuda' and not torch.cuda.is_available():
        parser.error('CUDA unavailable; choose --device cpu.')
    torch.set_num_threads(1)
    torch.use_deterministic_algorithms(True)
    torch.backends.cudnn.benchmark = False
    torch.backends.cudnn.deterministic = True
    out = ROOT/'results'/('pca_ae_'+datetime.now().strftime('%Y%m%d_%H%M%S_%f'))
    out.mkdir(parents=True,exist_ok=False)
    config = dict(dataset='Campaign',folds=5,train_fraction=.64,validation_fraction=.16,test_fraction=.2,
        bootstrap=False,training='all mixed training rows; no class labels used in model fitting',
        seed_list=SEEDS,pca_seeds='deterministic full SVD; one evaluation per fold',k_candidates=KS,
        ae_structures=STRUCTURES,ae=dict(lr=.001,batch_size=64,max_epochs=100,patience=10,
        optimizer='Adam',activation='ReLU including bottleneck',output='linear',checkpoint='minimum validation reconstruction MSE'),
        selection='PCA: maximum validation AP; AE: maximum mean validation AP over five seeds per configuration',
        tie_break='candidate order: basic, wide, deep; then k=4,8,16',
        threshold='per-run maximum validation F1; largest threshold on exact tie',refit=False,
        score='mean squared reconstruction error; larger is anomalous',
        scaler='fit once on all 64% training rows per fold',metrics=METRICS,
        aggregation='seed mean within fold, then mean and sample SD across five folds',
        device=str(device),device_name=torch.cuda.get_device_name(device) if device.type=='cuda' else 'CPU',
        versions=dict(python=sys.version,numpy=np.__version__,sklearn=sklearn.__version__,torch=str(torch.__version__),cuda=torch.version.cuda),
        code_sha256={p.name:digest(p) for p in [Path(__file__),ROOT/'metrics.py']},
        split_sha256={p.relative_to(args.splits_dir).as_posix():digest(p) for p in sorted(args.splits_dir.glob('fold_*/*.npz'))})
    write_json(out/'config.json',config)
    print(f'Device: {device}; 15 PCA candidates + 225 AE candidate fits. Output: {out}',flush=True)
    candidates, metrics = [], []
    for fold, parts in folds.items():
        fold_out = out/f'fold_{fold}'; fold_out.mkdir()
        scaler = StandardScaler().fit(parts['train']['X'])
        xt,xv = [scaler.transform(parts[n]['X']).astype(np.float32) for n in ('train','validation')]
        np.savez_compressed(fold_out/'scaler.npz',mean=scaler.mean_,scale=scaler.scale_,var=scaler.var_)
        pca_best, pca_model, pca_k = -1., None, None
        for k in KS:
            started = time.perf_counter()
            model = PCA(n_components=k,svd_solver='full').fit(xt)
            ap = float(average_precision_score(parts['validation']['y'],pca_scores(model,xv)))
            candidates.append(dict(model='PCA',fold=fold,structure='PCA',k=k,seed=-1,validation_ap=ap,
                                   best_epoch=0,epochs_run=0,fit_seconds=time.perf_counter()-started))
            if ap>pca_best:
                pca_best,pca_model,pca_k = ap,model,k
        # No test scoring until both models' hyperparameter choices are frozen.
        best_mean, winner = -1., None
        for structure, hidden in STRUCTURES.items():
            for k in KS:
                aps=[]
                for seed in SEEDS:
                    folder=fold_out/'candidates'/f'{structure}_k{k}'/f'seed_{seed}'
                    folder.mkdir(parents=True)
                    model,epoch,epochs_run,seconds = fit_ae(xt,xv,hidden,k,seed,device,100,10,folder/'history.csv')
                    vs = ae_scores(model,xv,device)
                    ap = float(average_precision_score(parts['validation']['y'],vs)); aps.append(ap)
                    torch.save({'state_dict':{n:v.detach().cpu() for n,v in model.state_dict().items()},
                                'input_dim':62,'hidden':hidden,'k':k,'seed':seed,'best_epoch':epoch},folder/'model.pt')
                    candidates.append(dict(model='Autoencoder',fold=fold,structure=structure,k=k,seed=seed,
                                validation_ap=ap,best_epoch=epoch,epochs_run=epochs_run,fit_seconds=seconds))
                    write_csv(out/'candidates.csv',candidates)
                    print(f'Fold {fold}/5 | {structure} k={k} seed={seed} | val AP={ap:.4f} | epoch {epoch}/{epochs_run}',flush=True)
                if np.mean(aps)>best_mean:
                    best_mean,winner = float(np.mean(aps)),(structure,k)
        structure,k=winner
        write_json(fold_out/'selection.json',dict(pca_k=pca_k,pca_validation_ap=pca_best,
                   ae_structure=structure,ae_k=k,ae_mean_validation_ap=best_mean,refit=False))
        xte=scaler.transform(parts['test']['X']).astype(np.float32)
        folder=fold_out/'PCA'; folder.mkdir()
        np.savez_compressed(folder/'model.npz',components=pca_model.components_,mean=pca_model.mean_,
                            explained_variance=pca_model.explained_variance_,explained_variance_ratio=pca_model.explained_variance_ratio_)
        metrics.append(evaluate('PCA',fold,-1,pca_k,'PCA',0,parts['validation'],parts['test'],
                                pca_scores(pca_model,xv),pca_scores(pca_model,xte),folder))
        for seed in SEEDS:
            source=fold_out/'candidates'/f'{structure}_k{k}'/f'seed_{seed}'
            state=torch.load(source/'model.pt',map_location='cpu',weights_only=True)
            model=make_ae(62,STRUCTURES[structure],k).to(device); model.load_state_dict(state['state_dict'])
            folder=fold_out/'Autoencoder'/f'seed_{seed}'; folder.mkdir(parents=True)
            vs,ts=ae_scores(model,xv,device),ae_scores(model,xte,device)
            metrics.append(evaluate('Autoencoder',fold,seed,k,structure,state['best_epoch'],
                                    parts['validation'],parts['test'],vs,ts,folder))
            state['threshold']=metrics[-1]['threshold']; torch.save(state,folder/'model.pt')
        summarize(metrics,out)
        print(f'Fold {fold} complete | PCA k={pca_k} | AE {structure} k={k}',flush=True)
    (out/'COMPLETE.txt').write_text('Completed: PCA 5 folds; Autoencoder 5 folds x 5 seeds.\n',encoding='utf-8')
    print(f'ALL COMPLETE: {out}',flush=True)


if __name__=='__main__':
    main()
