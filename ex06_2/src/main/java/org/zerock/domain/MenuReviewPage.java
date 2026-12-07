package org.zerock.domain;

import java.util.List;
import lombok.Data;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 메뉴 리뷰 페이지 데이터를 전달하는 객체
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 * @see org.zerock.domain.MenuVO
 * @see org.zerock.domain.MenuReviewSummary
 */
@Data
public class MenuReviewPage {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief menu: menu 처리 데이터(MenuVO).
     */
    private MenuVO menu;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief summary: 별점 집계 결과.
     */
    private MenuReviewSummary summary;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief reviews: 리뷰 목록 또는 리뷰 데이터 접근 객체.
     */
    private List<MenuReviewVO> reviews;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief page: 요청 또는 응답 페이지 번호.
     */
    private int page;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief totalPages: 전체 페이지 수.
     */
    private int totalPages;
}
