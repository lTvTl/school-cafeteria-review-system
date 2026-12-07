package org.zerock.domain;

import lombok.Getter;
import lombok.ToString;

/**
 * 소스 파일: PageDTO.java
 * @brief 게시글 목록 화면의 페이지네이션 계산 정보를 담는 DTO 클래스
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 * @see org.zerock.domain.Criteria
 */
@Getter
@ToString
public class PageDTO {

  /** @brief 화면에 표시할 시작 페이지 번호
   * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
   */
  private int startPage;

  /** @brief 화면에 표시할 끝 페이지 번호
   * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
   */
  private int endPage;

  /** @brief 이전/다음 페이지 블록 존재 여부
   * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
   */
  private boolean prev, next;

  /** @brief 전체 데이터 개수
   * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
   */
  private int total;

  /** @brief 현재 페이지 및 검색 조건 정보
   * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
   */
  private Criteria cri;

  /**
   * @brief 검색 조건과 전체 개수를 기반으로 페이지네이션 정보를 계산하는 생성자
   * @param cri 현재 페이징 및 검색 조건
   * @param total 전체 게시글 수
   * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
   * @details 본문에서 호출하는 주요 처리: Math.ceil, cri.getPageNum, cri.getAmount. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
   */
  public PageDTO(Criteria cri, int total) {

    this.cri = cri;
    this.total = total;

    this.endPage = (int) (Math.ceil(cri.getPageNum() / 10.0)) * 10;

    this.startPage = this.endPage - 9;

    int realEnd = (int) (Math.ceil((total * 1.0) / cri.getAmount()));

    if (realEnd < this.endPage) {
      this.endPage = realEnd;
    }

    this.prev = this.startPage > 1;

    this.next = this.endPage < realEnd;
  }
  
}

