# 학교식당 리뷰 시스템 기술 문서

브라우저에서 [HTML 기술 문서](doxygen/html/index.html)를 연다. [정적 분석 보충 문서](doxygen/html/analysis/index.html)에는 전체 메서드·SQL·요청 흐름과 검증 기록이 있다. 외부 CDN이나 로컬 서버가 필요 없다.

## 재생성

프로젝트 루트에서 Node.js와 JDK 17 이상을 사용한다. 추가 패키지를 설치하지 않는다.

```powershell
node tools/documentation/generate.cjs
```

기존 소스 주석은 재생성 시 변경하지 않는다. 최초 주석 작성은 --annotate 옵션으로 수행했으며 반복 실행 시 표식이 있는 주석은 건너뛴다. Doxygen과 Graphviz는 PATH에서 탐색한다. Doxygen이 없으면 같은 진입점에 대체 문서를 생성한다. Graphviz가 없으면 HAVE_DOT=NO와 SVG 대체를 사용한다.

Doxygen만 다시 실행하려면 `doxygen Doxyfile`. 민감정보 필터 때문에 Node.js가 필요하다. `FILTER_SOURCE_FILES=YES`로 소스 보기에도 필터를 적용한다. 테스트/설정 파일의 원문은 문서에 직접 복사하지 않는다.

## 문서

- [구조](architecture.md)
- [클래스](class-reference.md)
- [메서드](function-reference.md)
- [DB 매핑](database-mapping.md)
- [결과 보고서](documentation-report.md)
- [실제 집계](documentation-metrics.json)
- [기능 분석](features.md)

분석 스크립트의 임시 AST에는 원본 코드가 포함되므로 배포하지 않는다. 완료 후 자동 삭제한다. 기존 html/latex 디렉터리는 이번 생성 결과가 아니며 변경하지 않는다.
