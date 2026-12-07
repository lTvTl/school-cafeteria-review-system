package org.zerock.service;

import java.util.List;
import org.zerock.domain.MenuReviewPage;
import org.zerock.domain.MenuReviewSummary;
import org.zerock.domain.MenuReviewVO;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 음식별 별점과 리뷰 계약을 선언하는 인터페이스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다.
 */
public interface MenuReviewService {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 리뷰 목록과 통계를 페이지 단위로 조회한다.
     * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @param page 요청 또는 응답 페이지 번호.
     * @return 조회 대상, 별점 집계, 보정한 페이지 번호 및 해당 페이지 리뷰 목록.
     */
    MenuReviewPage getPage(Long menuId, int page);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 리뷰 별점 통계를 조회한다.
     * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @return 평균 별점, 리뷰 개수와 별점별 개수를 포함하는 집계 결과.
     */
    MenuReviewSummary getSummary(Long menuId);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: getListByUserid에서 지정 조건에 맞는 목록을 조회한다.
     * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
     * @param userid 회원 식별 아이디.
     * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
     */
    List<MenuReviewVO> getListByUserid(String userid);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 데이터를 등록한다.
     * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @param score 요청 별점(리뷰 서비스에서 1~5 검증).
     * @param text 입력 리뷰 본문.
     */
    void register(Long menuId, Integer score, String text);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 데이터를 수정한다.
     * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @param reviewId 음식별 리뷰 식별번호.
     * @param score 요청 별점(리뷰 서비스에서 1~5 검증).
     * @param text 입력 리뷰 본문.
     */
    void modify(Long menuId, Long reviewId, Integer score, String text);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 대상 데이터를 삭제한다.
     * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @param reviewId 음식별 리뷰 식별번호.
     */
    void remove(Long menuId, Long reviewId);


}