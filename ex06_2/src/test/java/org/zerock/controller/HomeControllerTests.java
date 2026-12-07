package org.zerock.controller;

import static org.junit.Assert.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.zerock.service.DailyDietService;
import org.zerock.service.DailyReviewService;
import org.zerock.domain.DailyReviewPage;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief HomeController 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.controller. 테스트 소스에 선언되어 있다.
 */
public class HomeControllerTests {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief HomeControllerTests: mvc에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: Proxy.newProxyInstance, getClass().getClassLoader, getClass, method.getName().equals, method.getName, calls.add, Collections.emptyList, ReflectionTestUtils.setField 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param calls calls 테스트 상태 또는 검증 입력(List<String>).
     * @return MockMvc 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
     * @throws AssertionError 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private MockMvc mvc(List<String> calls) {
        DailyDietService service = (DailyDietService) Proxy.newProxyInstance(
            getClass().getClassLoader(), new Class<?>[]{DailyDietService.class}, (proxy, method, args) -> {
                if (!method.getName().equals("getDietList")) throw new AssertionError("Unexpected review call: " + method.getName());
                calls.add(args[0] + ":" + args[1]);
                return Collections.emptyList();
            });
        HomeController controller = new HomeController();
        ReflectionTestUtils.setField(controller, "schoolMenuWeek", new org.zerock.service.SchoolMenuWeek() {
            /**
             * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
             * @brief anonymous_41: 관련 상태를 갱신한다.
             * @details 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
             * @param today 주간 식단 계산 기준 날짜.
             */
            @Override public void refresh(java.time.LocalDate today) {}
        });
        ReflectionTestUtils.setField(controller, "dailyDietService", service);
        DailyReviewService reviews = (DailyReviewService) Proxy.newProxyInstance(
            getClass().getClassLoader(), new Class<?>[]{DailyReviewService.class}, (proxy, method, args) -> {
                assertEquals("getPage", method.getName());
                DailyReviewPage page = new DailyReviewPage(); page.setPage((Integer) args[0]); return page;
            });
        ReflectionTestUtils.setField(controller, "dailyReviewService", reviews);
        return MockMvcBuilders.standaloneSetup(controller)
            .setViewResolvers(new InternalResourceViewResolver("/WEB-INF/views/", ".jsp")).build();
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief homeOnlyLoadsTodayAndTomorrowForCurrentUser 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: mvc(calls).perform(get("[비공개 테스트 값]").principal(()->"[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andExpect(view().name("[비공개 테스트 값]")).andExpect(model().attributeExists("[비공개 테스트 값]", "[비공개 테스트 값]", "[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc(calls).perform(get("[비공개 테스트 값]").principal(()->"[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andExpect(view().name("[비공개 테스트 값]")).andExpect, mvc(calls).perform(get("[비공개 테스트 값]").principal(()->"[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andExpect, mvc(calls).perform(get("[비공개 테스트 값]").principal(()->"[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc(calls).perform, mvc, get("[비공개 테스트 값]").principal(()->"[비공개 테스트 값]").param, get("[비공개 테스트 값]").principal 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     * @throws AssertionError 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void homeOnlyLoadsTodayAndTomorrowForCurrentUser() throws Exception {
        List<String> calls = new ArrayList<>();
        mvc(calls).perform(get("/main").principal(() -> "user0").param("reviewPage", "2"))
            .andExpect(status().isOk()).andExpect(view().name("main"))
            .andExpect(model().attributeExists("todayDietList", "tomorrowDietList", "BREAKFASTReviews", "LUNCHReviews"))
            .andExpect(model().attributeDoesNotExist("menuReviewList", "reviewPage", "reviewPages"));
        assertEquals("[0:user0, 1:user0]", calls.toString());
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief anonymousHomeKeepsMenuAccess 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: mvc(calls).perform(get("[비공개 테스트 값]")).andExpect, mvc(calls).perform, mvc, get, status().isOk, status, assertEquals, calls.toString. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     * @throws AssertionError 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void anonymousHomeKeepsMenuAccess() throws Exception {
        List<String> calls = new ArrayList<>();
        mvc(calls).perform(get("/main")).andExpect(status().isOk());
        assertEquals("[0:null, 1:null]", calls.toString());
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief removedDietReviewRoutesHaveNoHandler 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: mvc, mvc.perform(post(path).principal(()->"[비공개 테스트 값]")).andExpect, mvc.perform, post(path).principal, post, status().isNotFound, status. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     * @throws AssertionError 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void removedDietReviewRoutesHaveNoHandler() throws Exception {
        MockMvc mvc = mvc(new ArrayList<>());
        for (String path : new String[]{"/menu-reviews", "/menu-reviews/1/update", "/menu-reviews/1/delete"}) {
            mvc.perform(post(path).principal(() -> "user0")).andExpect(status().isNotFound());
        }
    }
}
