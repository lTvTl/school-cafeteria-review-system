package org.zerock.service;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import org.zerock.domain.MenuVO;
import org.zerock.menu.StubMenuMapper;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief MenuService 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.
 * @see org.zerock.service.MenuServiceImpl
 */
public class MenuServiceTest {
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief MenuServiceTest: clearSecurity에서 테스트 실행 후 상태 또는 자원을 정리한다.
	 * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 */
	@After public void clearSecurity() { SecurityContextHolder.clearContext(); }
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief mapper: StubMenuMapper 처리 의존 객체.
	 */
	private StubMenuMapper mapper;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief service: service 테스트 상태 또는 검증 입력(MenuServiceImpl).
	 */
	private MenuServiceImpl service;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief MenuServiceTest: setUp에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.
	 * @details 본문에서 호출하는 주요 처리: service.setMapper. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 */
	@Before
	public void setUp() {
		mapper = new StubMenuMapper();
		service = new MenuServiceImpl();
		service.setMapper(mapper);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief rejectsInvalidCodesBeforeBothQueries 시나리오의 결과와 예외를 검증한다.
	 * @details 본문에서 호출하는 주요 처리: assertThrows, service.getListByCategory, service.getCountByCategory, assertEquals. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 */
	@Test
	public void rejectsInvalidCodesBeforeBothQueries() {
		for (String invalid : new String[] { null, "", "main", "OTHER", "MAIN' OR 1=1--" }) {
			assertThrows(IllegalArgumentException.class, () -> service.getListByCategory(invalid));
			assertThrows(IllegalArgumentException.class, () -> service.getCountByCategory(invalid));
		}
		assertEquals(0, mapper.calls);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief listDetailAndCountUseSameMenuIdentifier 시나리오의 결과와 예외를 검증한다.
	 * @details 본문에서 호출하는 주요 처리: row.setMenuId, row.setCategory, mapper.rows.add, assertEquals, service.getList().size, service.getList, assertSame, service.get 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 */
	@Test
	public void listDetailAndCountUseSameMenuIdentifier() {
		MenuVO row = new MenuVO();
		row.setMenuId(42L);
		row.setCategory("SIDE");
		mapper.rows.add(row);
		assertEquals(1, service.getList().size());
		assertSame(row, service.get(42L));
		assertEquals(1, service.getCountByCategory("SIDE"));
		assertEquals(0, service.getCountByCategory("MAIN"));
		assertNull(service.get(43L));
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief rejectsInvalidMenuIdsWithoutQuery 시나리오의 결과와 예외를 검증한다.
	 * @details 본문에서 호출하는 주요 처리: assertThrows, service.get, assertEquals. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 */
	@Test
	public void rejectsInvalidMenuIdsWithoutQuery() {
		for (Long id : new Long[] { null, 0L, -1L }) {
			assertThrows(IllegalArgumentException.class, () -> service.get(id));
		}
		assertEquals(0, mapper.calls);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief categoryReadsAuthenticatedBookmarkStateInOneQuery 시나리오의 결과와 예외를 검증한다.
	 * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext, service.getListByCategory, assertNull, assertEquals, SecurityContextHolder.getContext().setAuthentication, SecurityContextHolder.getContext, java.util.Collections.emptyList. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 */
	@Test public void categoryReadsAuthenticatedBookmarkStateInOneQuery() {
		SecurityContextHolder.clearContext(); service.getListByCategory("MAIN");
		assertNull(mapper.lastUserid); assertEquals(1,mapper.calls);
		SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("alice","unused",java.util.Collections.emptyList()));
		service.getListByCategory("SIDE"); assertEquals("alice",mapper.lastUserid); assertEquals(2,mapper.calls);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief bookmarkedListReturnsEmptyForBlankUseridAndQueriesTrimmedUserid 시나리오의 결과와 예외를 검증한다.
	 * @details 본문에서 호출하는 주요 처리: assertTrue, service.getBookmarkedListByUserid(null).isEmpty, service.getBookmarkedListByUserid, service.getBookmarkedListByUserid("[비공개 테스트 값]").isEmpty, assertEquals, bookmarked.setMenuId, bookmarked.setMenuName, bookmarked.setBookmarked 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 */
	@Test
	public void bookmarkedListReturnsEmptyForBlankUseridAndQueriesTrimmedUserid() {
		assertTrue(service.getBookmarkedListByUserid(null).isEmpty());
		assertTrue(service.getBookmarkedListByUserid("   ").isEmpty());
		assertEquals(0, mapper.calls);

		MenuVO bookmarked = new MenuVO();
		bookmarked.setMenuId(10L);
		bookmarked.setMenuName("돈까스");
		bookmarked.setBookmarked(true);
		MenuVO unbookmarked = new MenuVO();
		unbookmarked.setMenuId(11L);
		unbookmarked.setMenuName("김치찌개");
		unbookmarked.setBookmarked(false);
		mapper.rows.add(bookmarked);
		mapper.rows.add(unbookmarked);

		java.util.List<MenuVO> result = service.getBookmarkedListByUserid(" alice ");
		assertEquals(1, result.size());
		assertEquals(Long.valueOf(10L), result.get(0).getMenuId());
		assertEquals("alice", mapper.lastUserid);
		assertEquals(1, mapper.calls);
	}

	/** 검색어는 공백 제거 후 LIKE 특수문자(역슬래시, %, _)를 이스케이프해 매퍼에 전달한다. */
	@Test
	public void searchKeywordIsTrimmedAndLikeEscaped() {
		service.getListByCategory("MAIN", "  a%b_c\\d  ");
		assertEquals("a\\%b\\_c\\\\d", mapper.lastKeyword);
	}

	/** 검색어가 null/공백이면 조건 없이 조회하고, 긴 검색어는 50자로 제한한다. */
	@Test
	public void blankKeywordMeansNoFilterAndLongKeywordIsCapped() {
		service.getListByCategory("MAIN", null);
		assertNull(mapper.lastKeyword);
		service.getListByCategory("MAIN", "   ");
		assertNull(mapper.lastKeyword);
		service.getListByCategory("MAIN");
		assertNull(mapper.lastKeyword);
		StringBuilder longKeyword = new StringBuilder();
		for (int i = 0; i < 80; i++) longKeyword.append('가');
		service.getListByCategory("MAIN", longKeyword.toString());
		assertEquals(50, mapper.lastKeyword.length());
	}

	/** 카테고리 검증은 검색어와 무관하게 먼저 수행된다. */
	@Test
	public void searchStillRejectsInvalidCategory() {
		assertThrows(IllegalArgumentException.class, () -> service.getListByCategory("main", "x"));
		assertEquals(0, mapper.calls);
	}

	/** 검색은 대소문자를 무시하고 해당 카테고리 안에서만 일치한다. */
	@Test
	public void searchMatchesCaseInsensitivelyInsideCategory() {
		MenuVO a = new MenuVO(); a.setMenuId(1L); a.setCategory("SIDE"); a.setMenuName("Kimchi");
		MenuVO b = new MenuVO(); b.setMenuId(2L); b.setCategory("MAIN"); b.setMenuName("Kimchi Stew");
		mapper.rows.add(a); mapper.rows.add(b);
		assertEquals(1, service.getListByCategory("SIDE", "KIM").size());
		assertEquals(0, service.getListByCategory("SIDE", "stew").size());
	}
}
