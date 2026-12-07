package org.zerock.domain;

import java.util.Date;
import lombok.Data;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 음식별 별점과 리뷰 데이터를 전달하는 객체
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 */
@Data
public class MenuReviewVO {
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief reviewId: 음식별 리뷰 식별번호.
	 */
	private Long reviewId;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief menuId: 음식 메뉴 식별번호.
	 */
	private Long menuId;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief menuName: 음식 메뉴 이름.
	 */
	private String menuName;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief dietId: 식단 행 식별번호.
	 */
	private Long dietId;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief userid: 회원 식별 아이디.
	 */
	private String userid;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief userName: 회원 표시 이름.
	 */
	private String userName;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief starScore: 별점(1~5).
	 */
	private Integer starScore;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief reviewText: 저장할 리뷰 본문.
	 */
	private String reviewText;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief regDate: 등록 시각.
	 */
	private Date regDate;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief updateDate: 수정 시각.
	 */
	private Date updateDate;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief editable: 작성 당일 여부를 SQL로 계산한 수정 가능 표시.
	 */
	private boolean editable;
}
