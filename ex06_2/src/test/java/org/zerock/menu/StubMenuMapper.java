package org.zerock.menu;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.zerock.domain.MenuVO;
import org.zerock.mapper.MenuMapper;

/** Test fixture only: production always uses MyBatis and Oracle.
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief StubMenu 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.menu. 테스트 소스에 선언되어 있다. 구현 인터페이스: MenuMapper.
 */
public class StubMenuMapper implements MenuMapper {
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief rows: rows 테스트 상태 또는 검증 입력(List<MenuVO>).
	 * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
	 */
	public final List<MenuVO> rows = new ArrayList<>();
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief calls: calls 테스트 상태 또는 검증 입력(int).
	 */
	public int calls;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief lastCategory: lastCategory 테스트 상태 또는 검증 입력(String).
	 */
	public String lastCategory;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief lastUserid: lastUserid 테스트 상태 또는 검증 입력(String).
	 */
	public String lastUserid;
	public String lastKeyword;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief failure: failure 테스트 상태 또는 검증 입력(RuntimeException).
	 */
	public RuntimeException failure;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief StubMenu: 목록을 조회한다.
	 * @details 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 * @return List<MenuVO> 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
	 */
	@Override
	public List<MenuVO> getList() {
		calls++;
		return rows;
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief StubMenu: getListByCategory에서 지정 조건에 맞는 목록을 조회한다.
	 * @details 본문에서 호출하는 주요 처리: rows.stream().filter((row)->category.equals(row.getCategory())).collect, rows.stream().filter, rows.stream, category.equals, row.getCategory, Collectors.toList. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 * @param category 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC).
	 * @param userid 회원 식별 아이디.
	 * @return List<MenuVO> 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
	 */
	@Override
	public List<MenuVO> getListByCategory(String category, String userid, String keyword) {
		calls++;
		lastCategory = category;
		lastUserid = userid;
		lastKeyword = keyword;
		if (failure != null) {
			throw failure;
		}
		// Mirrors the XML: escaped LIKE pattern is matched case-insensitively as a substring.
		String needle = keyword == null ? null : keyword.replaceAll("\\\\(.)", "$1").toUpperCase();
		return rows.stream().filter(row -> category.equals(row.getCategory()))
				.filter(row -> needle == null || (row.getMenuName() != null && row.getMenuName().toUpperCase().contains(needle)))
				.collect(Collectors.toList());
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief StubMenu: 식별 조건으로 단건 정보를 조회한다.
	 * @details 본문에서 호출하는 주요 처리: rows.stream().filter((row)->menuId.equals(row.getMenuId())).findFirst().orElse, rows.stream().filter((row)->menuId.equals(row.getMenuId())).findFirst, rows.stream().filter, rows.stream, menuId.equals, row.getMenuId. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 * @param menuId 음식 메뉴 식별번호.
	 * @return MenuVO 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
	 */
	@Override
	public MenuVO read(Long menuId) {
		calls++;
		return rows.stream().filter(row -> menuId.equals(row.getMenuId())).findFirst().orElse(null);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief StubMenu: getCountByCategory에서 조건에 맞는 건수 또는 존재 여부를 조회한다.
	 * @details 본문에서 호출하는 주요 처리: getListByCategory(category, null).size, getListByCategory. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 * @param category 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC).
	 * @return int 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
	 */
	@Override
	public int getCountByCategory(String category) {
		return getListByCategory(category, null, null).size();
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief StubMenu: getBookmarkedListByUserid에서 대상 정보를 조회한다.
	 * @details 본문에서 호출하는 주요 처리: rows.stream().filter(MenuVO::isBookmarked).collect, rows.stream().filter, rows.stream, Collectors.toList. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 * @param userid 회원 식별 아이디.
	 * @return List<MenuVO> 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
	 */
	@Override
	public List<MenuVO> getBookmarkedListByUserid(String userid) {
		calls++;
		lastUserid = userid;
		if (failure != null) {
			throw failure;
		}
		return rows.stream().filter(MenuVO::isBookmarked).collect(Collectors.toList());
	}
}
