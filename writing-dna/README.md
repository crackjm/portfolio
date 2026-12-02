# 문체 DNA

사용자가 쓴 글을 한국 근대문학 작가 15명의 작품과 비교하는 교육용 웹 서비스입니다. 문장 길이와 품사 배열을 분석해 비슷한 작가를 찾고 결과를 레이더 차트로 보여줍니다.

- 역할은 2조 조장입니다.
- Python, Flask, JavaScript, Kiwi, scikit-learn을 사용했습니다.
- POS n-gram과 TF-IDF로 특징을 추출하고, LinearSVC와 작품 단위 교차검증을 적용했습니다.
- 생성형 AI로 문체를 변환한 글을 다시 분석해 원문과 어떤 차이가 생겼는지 비교할 수 있도록 했습니다.

## 프로젝트 자료

- [발표자료 미리보기](slides/) · [원본 PDF 다운로드](https://github.com/crackjm/portfolio/raw/refs/heads/main/writing-dna/presentation.pdf)
- [문체 DNA 시연 영상(MOV)](https://github.com/crackjm/portfolio/releases/download/portfolio-assets/writing-dna-demo.mov)
