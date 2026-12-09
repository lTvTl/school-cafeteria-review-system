package org.zerock.controller;

import static org.junit.Assert.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.zerock.domain.MenuCategory;
import org.zerock.domain.MenuVO;
import org.zerock.menu.StubMenuMapper;
import org.zerock.service.MenuServiceImpl;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief CategoryController 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.controller. 테스트 소스에 선언되어 있다.
 */
public class CategoryControllerTest {
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief mapper: StubMenuMapper 처리 의존 객체.
	 */
	private StubMenuMapper mapper;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief mvc: mvc 테스트 상태 또는 검증 입력(MockMvc).
	 */
	private MockMvc mvc;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief CategoryControllerTest: setUp에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.
	 * @details 본문에서 호출하는 주요 처리: MenuCategory.values, row.setMenuId, category.ordinal, row.setCategory, category.name, row.setMenuName, category.getLabel, row.setAvgRating 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 */
	@Before
	public void setUp() {
		mapper = new StubMenuMapper();
		for (MenuCategory category : MenuCategory.values()) {
			MenuVO row = new MenuVO();
			row.setMenuId((long) category.ordinal() + 1);
			row.setCategory(category.name());
			row.setMenuName("음식 " + category.getLabel());
			row.setAvgRating(4.25);
			row.setBookmarkCnt(12);
			mapper.rows.add(row);
		}
		MenuServiceImpl service = new MenuServiceImpl();
		service.setMapper(mapper);
		// Register both controllers: duplicate /category mappings fail setup.
		mvc = MockMvcBuilders.standaloneSetup(homeWithDietService(), new CategoryController(service), new AdminController())
				.setViewResolvers(new InternalResourceViewResolver("/WEB-INF/views/", ".jsp"))
				.build();
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief defaultCategoryIsMain 시나리오의 결과와 예외를 검증한다.
	 * @details 본문에서 호출하는 주요 처리: mvc.perform(get("[비공개 테스트 값]")).andExpect(status().isOk()).andExpect(view().name("[비공개 테스트 값]")).andExpect(model().attribute("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform(get("[비공개 테스트 값]")).andExpect(status().isOk()).andExpect(view().name("[비공개 테스트 값]")).andExpect, mvc.perform(get("[비공개 테스트 값]")).andExpect(status().isOk()).andExpect, mvc.perform(get("[비공개 테스트 값]")).andExpect, mvc.perform, get, status().isOk, status 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
	 */
	@Test
	public void defaultCategoryIsMain() throws Exception {
		mvc.perform(get("/category")).andExpect(status().isOk()).andExpect(view().name("category"))
				.andExpect(model().attribute("selectedCategory", "main"))
				.andExpect(model().attribute("menuCount", 1));
		assertEquals("MAIN", mapper.lastCategory);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief allFiveCategoriesRetainRatingsAndBookmarks 시나리오의 결과와 예외를 검증한다.
	 * @details 본문에서 호출하는 주요 처리: MenuCategory.values, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", category.getType())).andExpect(status().isOk()).andExpect(model().attribute("[비공개 테스트 값]", category.getType())).andExpect(model().attribute("[비공개 테스트 값]", 1)).andReturn, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", category.getType())).andExpect(status().isOk()).andExpect(model().attribute("[비공개 테스트 값]", category.getType())).andExpect, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", category.getType())).andExpect(status().isOk()).andExpect, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", category.getType())).andExpect, mvc.perform, get("[비공개 테스트 값]").param, get 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
	 */
	@Test
	@SuppressWarnings("unchecked")
	public void allFiveCategoriesRetainRatingsAndBookmarks() throws Exception {
		for (MenuCategory category : MenuCategory.values()) {
			MvcResult result = mvc.perform(get("/category").param("type", category.getType()))
					.andExpect(status().isOk()).andExpect(model().attribute("selectedCategory", category.getType()))
					.andExpect(model().attribute("menuCount", 1)).andReturn();
			List<MenuVO> rows = (List<MenuVO>) result.getModelAndView().getModel().get("menuList");
			assertEquals(1, rows.size());
			assertEquals(category.name(), rows.get(0).getCategory());
			assertEquals(Double.valueOf(4.25), rows.get(0).getAvgRating());
			assertEquals(12, rows.get(0).getBookmarkCnt());
		}
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief emptyCategoryIsSuccessfulEmptyList 시나리오의 결과와 예외를 검증한다.
	 * @details 본문에서 호출하는 주요 처리: mapper.rows.clear, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andExpect(model().attribute("[비공개 테스트 값]", 0)).andReturn, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andExpect, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform, get("[비공개 테스트 값]").param, get, status().isOk 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
	 */
	@Test
	public void emptyCategoryIsSuccessfulEmptyList() throws Exception {
		mapper.rows.clear();
		MvcResult result = mvc.perform(get("/category").param("type", "etc"))
				.andExpect(status().isOk()).andExpect(model().attribute("menuCount", 0)).andReturn();
		assertTrue(((List<?>) result.getModelAndView().getModel().get("menuList")).isEmpty());
		assertFalse(result.getModelAndView().getModel().containsKey("errorMessage"));
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief invalidCategoriesNeverReachMapper 시나리오의 결과와 예외를 검증한다.
	 * @details 본문에서 호출하는 주요 처리: mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", value)).andExpect(status().isBadRequest()).andExpect(view().name("[비공개 테스트 값]")).andExpect, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", value)).andExpect(status().isBadRequest()).andExpect, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", value)).andExpect, mvc.perform, get("[비공개 테스트 값]").param, get, status().isBadRequest, status 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
	 */
	@Test
	public void invalidCategoriesNeverReachMapper() throws Exception {
		for (String value : new String[] { "unknown", "", "MAIN' OR '1'='1", "<script>alert(1)</script>" }) {
			mvc.perform(get("/category").param("type", value)).andExpect(status().isBadRequest())
					.andExpect(view().name("category"))
					.andExpect(model().attribute("errorMessage", "올바른 음식 카테고리를 선택해 주세요."));
		}
		assertEquals(0, mapper.calls);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief databaseFailureReturnsGenericError 시나리오의 결과와 예외를 검증한다.
	 * @details 본문에서 호출하는 주요 처리: mvc.perform(get("[비공개 테스트 값]")).andExpect(status().isInternalServerError()).andExpect(view().name("[비공개 테스트 값]")).andExpect(model().attribute("[비공개 테스트 값]", "[비공개 테스트 값]")).andReturn, mvc.perform(get("[비공개 테스트 값]")).andExpect(status().isInternalServerError()).andExpect(view().name("[비공개 테스트 값]")).andExpect, mvc.perform(get("[비공개 테스트 값]")).andExpect(status().isInternalServerError()).andExpect, mvc.perform(get("[비공개 테스트 값]")).andExpect, mvc.perform, get, status().isInternalServerError, status 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
	 */
	@Test
	public void databaseFailureReturnsGenericError() throws Exception {
		mapper.failure = new DataAccessResourceFailureException("secret SQL connection detail");
		MvcResult result = mvc.perform(get("/category")).andExpect(status().isInternalServerError())
				.andExpect(view().name("category"))
				.andExpect(model().attribute("errorMessage", "음식 목록을 불러오지 못했습니다. 잠시 후 다시 시도해 주세요."))
				.andReturn();
		assertFalse(result.getModelAndView().getModel().toString().contains("secret SQL"));
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief existingHomeMappingsStillResolve 시나리오의 결과와 예외를 검증한다.
	 * @details 본문에서 호출하는 주요 처리: mvc.perform(get("[비공개 테스트 값]")).andExpect, mvc.perform, get, view().name, view, mvc.perform(get("[비공개 테스트 값]" + page)).andExpect(status().isOk()).andExpect, mvc.perform(get("[비공개 테스트 값]" + page)).andExpect, status().isOk 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
	 */
	@Test
	public void existingHomeMappingsStillResolve() throws Exception {
		mvc.perform(get("/")).andExpect(view().name("redirect:/main"));
		// /mypage moved to MemberController in 520fd1d; this fixture tests HomeController mappings.
		for (String page : new String[] { "main", "admin", "customSignup" }) {
			mvc.perform(get("/" + page)).andExpect(status().isOk()).andExpect(view().name(page));
		}
	}

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief CategoryControllerTest: homeWithDietService에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: java.lang.reflect.Proxy.newProxyInstance, getClass().getClassLoader, getClass, java.util.Collections.emptyList, org.springframework.test.util.ReflectionTestUtils.setField. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @return HomeController 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
     */
    private HomeController homeWithDietService() {
        HomeController home = new HomeController();
        org.zerock.service.DailyDietService reviews = (org.zerock.service.DailyDietService) java.lang.reflect.Proxy.newProxyInstance(
            getClass().getClassLoader(), new Class<?>[]{org.zerock.service.DailyDietService.class},
            (proxy, method, args) -> java.util.Collections.emptyList());
        org.springframework.test.util.ReflectionTestUtils.setField(home, "dailyDietService", reviews);
        org.zerock.service.DailyReviewService dailyReviews = (org.zerock.service.DailyReviewService) java.lang.reflect.Proxy.newProxyInstance(
            getClass().getClassLoader(), new Class<?>[]{org.zerock.service.DailyReviewService.class},
            (proxy, method, args) -> new org.zerock.domain.DailyReviewPage());
        org.springframework.test.util.ReflectionTestUtils.setField(home, "dailyReviewService", dailyReviews);
        return home;
    }

	/** 검색어가 있으면 현재 카테고리 안에서 메뉴명 부분일치(대소문자 무시)로 거른다. */
	@Test
	@SuppressWarnings("unchecked")
	public void searchFiltersByNameWithinCategoryOnly() throws Exception {
		MenuVO other = new MenuVO();
		other.setMenuId(100L);
		other.setCategory("MAIN");
		other.setMenuName("Spicy Pork");
		mapper.rows.add(other);
		MvcResult result = mvc.perform(get("/category").param("type", "main").param("q", "  pOrK "))
				.andExpect(status().isOk()).andExpect(model().attribute("keyword", "pOrK"))
				.andExpect(model().attribute("menuCount", 1)).andReturn();
		List<MenuVO> rows = (List<MenuVO>) result.getModelAndView().getModel().get("menuList");
		assertEquals(1, rows.size());
		assertEquals("Spicy Pork", rows.get(0).getMenuName());
		assertEquals("pOrK", mapper.lastKeyword);
		// Same keyword never leaks rows from other categories.
		mvc.perform(get("/category").param("type", "side").param("q", "pork"))
				.andExpect(status().isOk()).andExpect(model().attribute("menuCount", 0));
	}

	/** 검색어가 없거나 공백이면 검색 조건 없이 기존 동작과 같다. */
	@Test
	public void blankSearchBehavesLikeNoSearch() throws Exception {
		mvc.perform(get("/category").param("type", "main")).andExpect(model().attribute("menuCount", 1));
		assertNull(mapper.lastKeyword);
		mvc.perform(get("/category").param("type", "main").param("q", "   "))
				.andExpect(status().isOk()).andExpect(model().attribute("menuCount", 1));
		assertNull(mapper.lastKeyword);
	}

	/** 결과가 없으면 정상 응답과 빈 목록, 입력한 검색어를 모델에 유지한다. */
	@Test
	public void searchWithoutMatchIsSuccessfulEmptyResult() throws Exception {
		MvcResult result = mvc.perform(get("/category").param("type", "main").param("q", "없는메뉴"))
				.andExpect(status().isOk()).andExpect(model().attribute("menuCount", 0))
				.andExpect(model().attribute("keyword", "없는메뉴")).andReturn();
		assertTrue(((List<?>) result.getModelAndView().getModel().get("menuList")).isEmpty());
		assertFalse(result.getModelAndView().getModel().containsKey("errorMessage"));
	}

	/** 잘못된 카테고리는 검색어가 있어도 매퍼에 도달하지 않는다. */
	@Test
	public void invalidCategoryWithSearchNeverReachesMapper() throws Exception {
		mvc.perform(get("/category").param("type", "unknown").param("q", "x")).andExpect(status().isBadRequest());
		assertEquals(0, mapper.calls);
	}
}
