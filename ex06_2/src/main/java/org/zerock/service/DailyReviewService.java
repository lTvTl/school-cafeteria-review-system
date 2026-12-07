package org.zerock.service;

import org.zerock.domain.DailyReviewPage;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 당일 끼니별 학식 리뷰 계약을 선언하는 인터페이스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다.
 */
public interface DailyReviewService {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 리뷰 목록과 통계를 페이지 단위로 조회한다.
     * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
     * @param requestedPage 사용자가 요청한 페이지 번호(서비스에서 유효 범위로 보정).
     * @param mealTime 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조).
     * @return 조회 대상, 별점 집계, 보정한 페이지 번호 및 해당 페이지 리뷰 목록.
     */
    DailyReviewPage getPage(int requestedPage, String mealTime);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 데이터를 등록한다.
     * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
     * @param score 요청 별점(리뷰 서비스에서 1~5 검증).
     * @param text 입력 리뷰 본문.
     * @param mealTime 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조).
     */
    void register(Integer score, String text, String mealTime);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 데이터를 수정한다.
     * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
     * @param reviewId 당일 끼니별 학식 리뷰 식별번호.
     * @param score 요청 별점(리뷰 서비스에서 1~5 검증).
     * @param text 입력 리뷰 본문.
     */
    void modify(Long reviewId, Integer score, String text);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 대상 데이터를 삭제한다.
     * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
     * @param reviewId 당일 끼니별 학식 리뷰 식별번호.
     */
    void remove(Long reviewId);
}
