package org.zerock.domain;

import lombok.Data;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 메뉴 리뷰 별점 집계 데이터를 전달하는 객체
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 */
@Data
public class MenuReviewSummary {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief menuId: 음식 메뉴 식별번호.
     */
    private Long menuId;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief avgRating: 리뷰에서 계산한 평균 별점.
     */
    private double avgRating;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief reviewCount: 리뷰 전체 개수.
     */
    private int reviewCount;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief star1: 1점 리뷰 개수.
     */
    private int star1;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief star2: 2점 리뷰 개수.
     */
    private int star2;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief star3: 3점 리뷰 개수.
     */
    private int star3;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief star4: 4점 리뷰 개수.
     */
    private int star4;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief star5: 5점 리뷰 개수.
     */
    private int star5;
}
