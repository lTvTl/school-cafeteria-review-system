package org.zerock.domain;

import java.util.Date;
import lombok.Data;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief DailyDiet 데이터를 전달하는 객체
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 */
@Data
public class DailyDietVO {
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief dietId: 식단 행 식별번호.
	 */
	private Long dietId;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief serveDate: 식단 제공 날짜.
	 */
	private Date serveDate;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief mealTime: 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조).
	 */
	private String mealTime;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief plannedMenuId: 공지된 메뉴의 식별번호.
	 */
	private Long plannedMenuId;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief actualMenuId: 실제로 제공된 메뉴 식별번호(null이면 공지 메뉴 사용).
	 */
	private Long actualMenuId;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief isMatched: 공지 메뉴와 실제 메뉴 일치 표시(Y/N).
	 */
	private String isMatched;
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
	 * @brief plannedMenuName: 공지 메뉴 이름.
	 */
	private String plannedMenuName;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief bookmarked: 현재 사용자 북마크 여부.
	 */
	private boolean bookmarked;
}
