package org.zerock.domain;

import java.util.Date;

import lombok.Data;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 음식 메뉴 조회 데이터를 전달하는 객체
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 */
@Data
public class MenuVO {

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
	 * @brief category: 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC).
	 */
	private String category;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief avgRating: 리뷰에서 계산한 평균 별점.
	 */
	private Double avgRating;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief bookmarkCnt: 메뉴의 북마크 개수.
	 */
	private int bookmarkCnt;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief bookmarked: 현재 사용자 북마크 여부.
	 */
	private boolean bookmarked;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief regDate: 등록 시각.
	 */
	private Date regDate;
}
