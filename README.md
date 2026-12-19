# 박지민 | 전공 프로젝트 포트폴리오

광운대학교 정보융합학부에서 수행한 7개 전공 팀 프로젝트를 정리한 저장소입니다. 각 프로젝트 README에서 **어떤 문제를 해결하기 위해 시작했는지, 어떤 방식으로 구현·분석했는지, 어떤 결과가 나왔는지, 확인 가능한 소스코드와 자료는 무엇인지** 볼 수 있습니다.

## 소스코드 및 분석 노트북을 확인할 수 있는 프로젝트

Java 콘솔 프로그램, 이상탐지 모델의 학습·평가 노트북, 로봇팔 제어 소스 ZIP, 공공데이터 분석 노트북을 우선 검토할 수 있습니다. 각 프로젝트의 코드 공개 범위와 실제 실행 조건은 해당 README에 구분해 기록했습니다.

| 프로젝트 | 목표와 결과물 | 주요 기술 | 확인 자료 |
|---|---|---|---|
| [객체지향프로그래밍 - 미용실 예약 관리 시스템](%EA%B0%9D%EC%B2%B4%EC%A7%80%ED%96%A5%ED%94%84%EB%A1%9C%EA%B7%B8%EB%9E%98%EB%B0%8D%20-%20%EB%AF%B8%EC%9A%A9%EC%8B%A4%20%EC%98%88%EC%95%BD%20%EA%B4%80%EB%A6%AC%20%EC%8B%9C%EC%8A%A4%ED%85%9C/) | 디자이너의 빈 시간을 조회하고 예약·요금 계산·일정 갱신을 처리하는 콘솔 프로그램 | Java, 객체지향 설계, 배열·집합, 예외 처리 | [Project.java](%EA%B0%9D%EC%B2%B4%EC%A7%80%ED%96%A5%ED%94%84%EB%A1%9C%EA%B7%B8%EB%9E%98%EB%B0%8D%20-%20%EB%AF%B8%EC%9A%A9%EC%8B%A4%20%EC%98%88%EC%95%BD%20%EA%B4%80%EB%A6%AC%20%EC%8B%9C%EC%8A%A4%ED%85%9C/Project.java), 보고서·발표 |
| [인공지능응용 - Campaign 데이터 이상탐지](%EC%9D%B8%EA%B3%B5%EC%A7%80%EB%8A%A5%EC%9D%91%EC%9A%A9%20-%20Campaign%20%EB%8D%B0%EC%9D%B4%ED%84%B0%20%EC%9D%B4%EC%83%81%ED%83%90%EC%A7%80/) | Campaign 데이터에서 10개 모델을 비교하고 라벨 가용성에 따른 성능 차이를 분석 | Python, scikit-learn, PyTorch, Optuna | [LOF 코드](%EC%9D%B8%EA%B3%B5%EC%A7%80%EB%8A%A5%EC%9D%91%EC%9A%A9%20-%20Campaign%20%EB%8D%B0%EC%9D%B4%ED%84%B0%20%EC%9D%B4%EC%83%81%ED%83%90%EC%A7%80/notebooks/Campaign_LOF_Colab.ipynb), [One-Class SVM 코드](%EC%9D%B8%EA%B3%B5%EC%A7%80%EB%8A%A5%EC%9D%91%EC%9A%A9%20-%20Campaign%20%EB%8D%B0%EC%9D%B4%ED%84%B0%20%EC%9D%B4%EC%83%81%ED%83%90%EC%A7%80/notebooks/Campaign_OneClassSVM_Colab.ipynb), [TabM 코드](%EC%9D%B8%EA%B3%B5%EC%A7%80%EB%8A%A5%EC%9D%91%EC%9A%A9%20-%20Campaign%20%EB%8D%B0%EC%9D%B4%ED%84%B0%20%EC%9D%B4%EC%83%81%ED%83%90%EC%A7%80/notebooks/Campaign_TabM_AppendixD_50Trials_Colab.ipynb), [PCA·AE 코드](%EC%9D%B8%EA%B3%B5%EC%A7%80%EB%8A%A5%EC%9D%91%EC%9A%A9%20-%20Campaign%20%EB%8D%B0%EC%9D%B4%ED%84%B0%20%EC%9D%B4%EC%83%81%ED%83%90%EC%A7%80/src/run_pca_ae.py), [실험 보고서](%EC%9D%B8%EA%B3%B5%EC%A7%80%EB%8A%A5%EC%9D%91%EC%9A%A9%20-%20Campaign%20%EB%8D%B0%EC%9D%B4%ED%84%B0%20%EC%9D%B4%EC%83%81%ED%83%90%EC%A7%80/reports/) |
| [피지컬AI - DOFBOT 자율 분리수거 로봇](%ED%94%BC%EC%A7%80%EC%BB%ACAI%20-%20DOFBOT%20%EC%9E%90%EC%9C%A8%20%EB%B6%84%EB%A6%AC%EC%88%98%EA%B1%B0%20%EB%A1%9C%EB%B4%87/) | 폐기물 인식과 로봇팔 작업을 연결하고, 새로운 물체에 대응하는 방법을 실험한 자동 분류·이송 프로토타입 | Python, OpenCV, YOLO, Raspberry Pi, FSM, MuJoCo, LLM | [소스·자료 목록](%ED%94%BC%EC%A7%80%EC%BB%ACAI%20-%20DOFBOT%20%EC%9E%90%EC%9C%A8%20%EB%B6%84%EB%A6%AC%EC%88%98%EA%B1%B0%20%EB%A1%9C%EB%B4%87/SOURCE_MAP.md), [Pi FSM 소스 ZIP](%ED%94%BC%EC%A7%80%EC%BB%ACAI%20-%20DOFBOT%20%EC%9E%90%EC%9C%A8%20%EB%B6%84%EB%A6%AC%EC%88%98%EA%B1%B0%20%EB%A1%9C%EB%B4%87/07-pi-fsm-source.zip), [실기 영상](https://github.com/crackjm/portfolio/releases/tag/dofbot-demo-v1), [최종 보고서](%ED%94%BC%EC%A7%80%EC%BB%ACAI%20-%20DOFBOT%20%EC%9E%90%EC%9C%A8%20%EB%B6%84%EB%A6%AC%EC%88%98%EA%B1%B0%20%EB%A1%9C%EB%B4%87/04-final-report-v2.pdf) |
| [빅데이터프로그래밍 - 따릉이와 자전거도로 안전 분석](%EB%B9%85%EB%8D%B0%EC%9D%B4%ED%84%B0%ED%94%84%EB%A1%9C%EA%B7%B8%EB%9E%98%EB%B0%8D%20-%20%EB%94%B0%EB%A6%89%EC%9D%B4%EC%99%80%20%EC%9E%90%EC%A0%84%EA%B1%B0%EB%8F%84%EB%A1%9C%20%EC%95%88%EC%A0%84%20%EB%B6%84%EC%84%9D/) | 공공데이터로 겸용도로와 사고 건수의 관계를 분석하고 자전거도로 개선 후보지를 지도에 제안 | Python, pandas, SciPy, Folium, Jupyter | [분석 노트북](%EB%B9%85%EB%8D%B0%EC%9D%B4%ED%84%B0%ED%94%84%EB%A1%9C%EA%B7%B8%EB%9E%98%EB%B0%8D%20-%20%EB%94%B0%EB%A6%89%EC%9D%B4%EC%99%80%20%EC%9E%90%EC%A0%84%EA%B1%B0%EB%8F%84%EB%A1%9C%20%EC%95%88%EC%A0%84%20%EB%B6%84%EC%84%9D/notebooks/), [발표자료](%EB%B9%85%EB%8D%B0%EC%9D%B4%ED%84%B0%ED%94%84%EB%A1%9C%EA%B7%B8%EB%9E%98%EB%B0%8D%20-%20%EB%94%B0%EB%A6%89%EC%9D%B4%EC%99%80%20%EC%9E%90%EC%A0%84%EA%B1%B0%EB%8F%84%EB%A1%9C%20%EC%95%88%EC%A0%84%20%EB%B6%84%EC%84%9D/presentation.pdf), [슬라이드 미리보기](%EB%B9%85%EB%8D%B0%EC%9D%B4%ED%84%B0%ED%94%84%EB%A1%9C%EA%B7%B8%EB%9E%98%EB%B0%8D%20-%20%EB%94%B0%EB%A6%89%EC%9D%B4%EC%99%80%20%EC%9E%90%EC%A0%84%EA%B1%B0%EB%8F%84%EB%A1%9C%20%EC%95%88%EC%A0%84%20%EB%B6%84%EC%84%9D/slides/) |

## 발표자료·설계·실험 기록 중심 프로젝트

| 프로젝트 | 목표와 결과물 | 주요 기술 | 확인 자료 |
|---|---|---|---|
| [텍스트마이닝 - 문체 DNA](%ED%85%8D%EC%8A%A4%ED%8A%B8%EB%A7%88%EC%9D%B4%EB%8B%9D%20-%20%EB%AC%B8%EC%B2%B4%20DNA/) | 15명의 한국 근대문학 작가와 사용자 글의 문체를 비교하고 변환 전후를 분석하는 교육용 웹 서비스 | Python, Flask, JavaScript, Kiwi, TF-IDF, LinearSVC, 생성형 AI | [발표자료](%ED%85%8D%EC%8A%A4%ED%8A%B8%EB%A7%88%EC%9D%B4%EB%8B%9D%20-%20%EB%AC%B8%EC%B2%B4%20DNA/presentation.pdf), [시연 영상](%ED%85%8D%EC%8A%A4%ED%8A%B8%EB%A7%88%EC%9D%B4%EB%8B%9D%20-%20%EB%AC%B8%EC%B2%B4%20DNA/demo.mp4) |
| [모바일프로그래밍 - HUMAN MAP](%EB%AA%A8%EB%B0%94%EC%9D%BC%ED%94%84%EB%A1%9C%EA%B7%B8%EB%9E%98%EB%B0%8D%20-%20HUMAN%20MAP/) | 친구의 방문 장소와 후기를 지도에서 확인하는 Android 앱 설계 및 시연 | Android, 모바일 UI, 지도 기반 데이터 구성 | [발표자료](%EB%AA%A8%EB%B0%94%EC%9D%BC%ED%94%84%EB%A1%9C%EA%B7%B8%EB%9E%98%EB%B0%8D%20-%20HUMAN%20MAP/human_map.pdf) |
| [피지컬AI - 고무줄 터렛 영상 인식](%ED%94%BC%EC%A7%80%EC%BB%ACAI%20-%20%EA%B3%A0%EB%AC%B4%EC%A4%84%20%ED%84%B0%EB%A0%9B%20%EC%98%81%EC%83%81%20%EC%9D%B8%EC%8B%9D/) | 고무줄 터렛으로 종이 표적을 맞히는 대학 수업용 실습 및 Raspberry Pi 기반 영상 인식 결과 분석(종이 표적 외 용도로 사용하지 않음) | Python, Raspberry Pi, YOLO, CNN, NCNN | [실험 기록](%ED%94%BC%EC%A7%80%EC%BB%ACAI%20-%20%EA%B3%A0%EB%AC%B4%EC%A4%84%20%ED%84%B0%EB%A0%9B%20%EC%98%81%EC%83%81%20%EC%9D%B8%EC%8B%9D/experiment-notes.md), 설계 자료·시연 |

## 포트폴리오 검토 안내

- **업무 로직과 객체지향 프로그래밍:** 미용실 예약 시스템에서 클래스 설계, 입력 검증, 일정 상태 변경, 예외 처리 코드를 확인할 수 있습니다.
- **자동화·설비 연동과 검증:** DOFBOT에서 인식과 하드웨어 제어의 연결, 모듈 구성, 실패 로그에 따른 개선, 실험 조건별 성과를 확인할 수 있습니다.
- **데이터 처리와 의사결정 지원:** 따릉이 분석에서 데이터 전처리, 집계, 통계분석, 지도 시각화까지 이어지는 노트북을 확인할 수 있습니다.
- **이상탐지 구현 및 검증 경험:** LOF, One-Class SVM, TabM, TabM-mini 실험 노트북과 PCA·Autoencoder 혼합 학습 코드를 확인할 수 있습니다. 전체 10개 모델의 코드와 최종 공용 5-fold 데이터는 포함되어 있지 않으며, 나머지는 실험 보고서에서 확인할 수 있습니다.
- **AI 및 서비스 설계 경험:** 문체 DNA, HUMAN MAP, 터렛 실험은 현재 공개된 발표자료·보고서·시연 중심으로 설명합니다. 이 프로젝트들의 전체 실행 소스코드는 저장소에 포함되어 있지 않습니다.

각 프로젝트의 구현과 실험 결과는 팀 결과물 기준입니다. 개인이 맡은 역할은 확인 가능한 경우 프로젝트 문서에 표시하였으며, 전체 팀 결과를 개인의 단독 개발로 표기하지 않습니다. 프로젝트의 실제 구현 범위와 추가 검증이 필요한 부분도 각 README에 기록했습니다.
