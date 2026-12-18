# 박지민 | 전공 프로젝트 포트폴리오

광운대학교 정보융합학부에서 수행한 7개 전공 팀 프로젝트를 정리한 저장소입니다. 각 프로젝트 README에서 **어떤 문제를 해결하기 위해 시작했는지, 어떤 방식으로 구현·분석했는지, 어떤 결과가 나왔는지, 확인 가능한 소스코드와 자료는 무엇인지** 볼 수 있습니다.

## 소스코드 및 분석 노트북을 확인할 수 있는 프로젝트

Java 콘솔 프로그램, 이상탐지 모델의 학습·평가 노트북, 로봇팔 제어 소스 ZIP, 공공데이터 분석 노트북을 우선 검토할 수 있습니다. 각 프로젝트의 코드 공개 범위와 실제 실행 조건은 해당 README에 구분해 기록했습니다.

| 프로젝트 | 목표와 결과물 | 주요 기술 | 확인 자료 |
|---|---|---|---|
| [미용실 예약 관리 시스템](hair-salon-reservation/) | 디자이너의 빈 시간을 조회하고 예약·요금 계산·일정 갱신을 처리하는 콘솔 프로그램 | Java, 객체지향 설계, 배열·집합, 예외 처리 | [Project.java](hair-salon-reservation/Project.java), 보고서·발표 |
| [인공지능응용 — 이상탐지](applied-ai-anomaly-detection/) | Campaign 데이터에서 10개 모델을 비교하고 라벨 가용성에 따른 성능 차이를 분석 | Python, scikit-learn, PyTorch, Optuna | [LOF 코드](applied-ai-anomaly-detection/notebooks/Campaign_LOF_Colab.ipynb), [One-Class SVM 코드](applied-ai-anomaly-detection/notebooks/Campaign_OneClassSVM_Colab.ipynb), [TabM 코드](applied-ai-anomaly-detection/notebooks/Campaign_TabM_AppendixD_50Trials_Colab.ipynb), [PCA·AE 코드](applied-ai-anomaly-detection/src/run_pca_ae.py), [실험 보고서](applied-ai-anomaly-detection/reports/) |
| [DOFBOT 자율 분리수거 로봇](physical-ai-dofbot/) | 폐기물 인식과 로봇팔 작업을 연결하고, 새로운 물체에 대응하는 방법을 실험한 자동 분류·이송 프로토타입 | Python, OpenCV, YOLO, Raspberry Pi, FSM, MuJoCo, LLM | [소스·자료 목록](physical-ai-dofbot/SOURCE_MAP.md), [Pi FSM 소스 ZIP](physical-ai-dofbot/07-pi-fsm-source.zip), [실기 영상](https://github.com/crackjm/portfolio/releases/tag/dofbot-demo-v1), [최종 보고서](physical-ai-dofbot/04-final-report-v2.pdf) |
| [따릉이와 자전거도로 안전 분석](bike-safety-analysis/) | 공공데이터로 겸용도로와 사고 건수의 관계를 분석하고 자전거도로 개선 후보지를 지도에 제안 | Python, pandas, SciPy, Folium, Jupyter | [분석 노트북](bike-safety-analysis/notebooks/), [발표자료](bike-safety-analysis/presentation.pdf), [슬라이드 미리보기](bike-safety-analysis/slides/) |

## 발표자료·설계·실험 기록 중심 프로젝트

| 프로젝트 | 목표와 결과물 | 주요 기술 | 확인 자료 |
|---|---|---|---|
| [문체 DNA](writing-dna/) | 15명의 한국 근대문학 작가와 사용자 글의 문체를 비교하고 변환 전후를 분석하는 교육용 웹 서비스 | Python, Flask, JavaScript, Kiwi, TF-IDF, LinearSVC, 생성형 AI | [발표자료](writing-dna/presentation.pdf), [시연 영상](writing-dna/demo.mp4) |
| [HUMAN MAP](human-map/) | 친구의 방문 장소와 후기를 지도에서 확인하는 Android 앱 설계 및 시연 | Android, 모바일 UI, 지도 기반 데이터 구성 | [발표자료](human-map/human_map.pdf) |
| [Physical AI — 고무줄 터렛 영상 인식](physical-ai-turret/) | Raspberry Pi 기반 모형 인식 및 색상 분류의 정확도와 오류를 비교한 수업 실험 | Python, Raspberry Pi, YOLO, CNN, NCNN | [실험 기록](physical-ai-turret/experiment-notes.md), 설계 자료·시연 |

## 포트폴리오 검토 안내

- **업무 로직과 객체지향 프로그래밍:** 미용실 예약 시스템에서 클래스 설계, 입력 검증, 일정 상태 변경, 예외 처리 코드를 확인할 수 있습니다.
- **자동화·설비 연동과 검증:** DOFBOT에서 인식과 하드웨어 제어의 연결, 모듈 구성, 실패 로그에 따른 개선, 실험 조건별 성과를 확인할 수 있습니다.
- **데이터 처리와 의사결정 지원:** 따릉이 분석에서 데이터 전처리, 집계, 통계분석, 지도 시각화까지 이어지는 노트북을 확인할 수 있습니다.
- **이상탐지 구현 및 검증 경험:** LOF, One-Class SVM, TabM, TabM-mini 실험 노트북과 PCA·Autoencoder 혼합 학습 코드를 확인할 수 있습니다. 전체 10개 모델의 코드와 최종 공용 5-fold 데이터는 포함되어 있지 않으며, 나머지는 실험 보고서에서 확인할 수 있습니다.
- **AI 및 서비스 설계 경험:** 문체 DNA, HUMAN MAP, 터렛 실험은 현재 공개된 발표자료·보고서·시연 중심으로 설명합니다. 이 프로젝트들의 전체 실행 소스코드는 저장소에 포함되어 있지 않습니다.

각 프로젝트의 구현과 실험 결과는 팀 결과물 기준입니다. 개인이 맡은 역할은 확인 가능한 경우 프로젝트 문서에 표시하였으며, 전체 팀 결과를 개인의 단독 개발로 표기하지 않습니다. 프로젝트의 실제 구현 범위와 추가 검증이 필요한 부분도 각 README에 기록했습니다.
