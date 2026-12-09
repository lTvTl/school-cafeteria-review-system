package org.zerock.service;

import java.util.List;

import org.zerock.domain.MenuVO;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 음식 메뉴 조회 계약을 선언하는 인터페이스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다.
 */
public interface MenuService {

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: 목록을 조회한다.
	 * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
	 * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
	 */
	public List<MenuVO> getList();

	/** Accepts only MAIN, SIDE, DESSERT, DRINK or ETC.
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: getListByCategory에서 지정 조건에 맞는 목록을 조회한다.
	 * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
	 * @param category 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC).
	 * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
	 */
	public List<MenuVO> getListByCategory(String category);

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: 지정 카테고리 안에서 메뉴명 부분일치(대소문자 무시)로 목록을 조회한다.
	 * @details 구현 클래스에서 검색어 공백 제거·길이 제한·LIKE 이스케이프를 처리한다. 검색어가 null 또는 공백이면 getListByCategory(String)과 같다.
	 * @param category 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC).
	 * @param keyword 메뉴명 검색어. null 또는 공백이면 전체 목록.
	 * @return 조건에 해당하는 데이터 목록. 없으면 빈 목록.
	 */
	public List<MenuVO> getListByCategory(String category, String keyword);

	/** Returns null if the positive menu ID does not exist.
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: 단건 정보를 조회한다.
	 * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
	 * @param menuId 음식 메뉴 식별번호.
	 * @return 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
	 */
	public MenuVO get(Long menuId);

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: getCountByCategory에서 조건에 맞는 건수 또는 존재 여부를 조회한다.
	 * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
	 * @param category 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC).
	 * @return countByCategory 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
	 */
	public int getCountByCategory(String category);

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: getBookmarkedListByUserid에서 대상 정보를 조회한다.
	 * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
	 * @param userid 회원 식별 아이디.
	 * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
	 */
	public List<MenuVO> getBookmarkedListByUserid(String userid);
}
