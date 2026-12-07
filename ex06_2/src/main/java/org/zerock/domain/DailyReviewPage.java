package org.zerock.domain;

import java.util.Date;
import java.util.List;
import lombok.Data;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 당일 리뷰 페이지 데이터를 전달하는 객체
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 * @see org.zerock.domain.DailyReviewSummary
 * @see org.zerock.domain.DailyReviewVO
 */
@Data
public class DailyReviewPage {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief serveDate: 식단 제공 날짜.
     */
    private Date serveDate;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief summary: 별점 집계 결과.
     */
    private DailyReviewSummary summary;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief reviews: 리뷰 목록 또는 리뷰 데이터 접근 객체.
     */
    private List<DailyReviewVO> reviews;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief ownReview: 현재 사용자가 해당 끼니에 작성한 리뷰.
     */
    private DailyReviewVO ownReview;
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
