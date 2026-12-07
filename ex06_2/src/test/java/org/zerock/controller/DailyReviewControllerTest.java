package org.zerock.controller;

import static org.junit.Assert.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import java.lang.reflect.Proxy;
import java.util.*;
import org.junit.*;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.server.ResponseStatusException;
import org.zerock.service.DailyReviewService;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief DailyReviewController 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.controller. 테스트 소스에 선언되어 있다.
 */
public class DailyReviewControllerTest {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief mvc: mvc 테스트 상태 또는 검증 입력(MockMvc).
     */
    private MockMvc mvc;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief arguments: arguments 테스트 상태 또는 검증 입력(Object[]).
     */
    private Object[] arguments;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief failure: failure 테스트 상태 또는 검증 입력(HttpStatus).
     */
    private HttpStatus failure;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief DailyReviewControllerTest: setup에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.
     * @details 본문에서 호출하는 주요 처리: Proxy.newProxyInstance, getClass().getClassLoader, getClass, MockMvcBuilders.standaloneSetup(new DailyReviewController(service)).build, MockMvcBuilders.standaloneSetup. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Before public void setup() {
        DailyReviewService service = (DailyReviewService) Proxy.newProxyInstance(getClass().getClassLoader(),new Class<?>[]{DailyReviewService.class},(p,m,a)-> {
            if (failure != null) throw new ResponseStatusException(failure,"rejected");
            arguments = a; return null;
        });
        mvc = MockMvcBuilders.standaloneSetup(new DailyReviewController(service)).build();
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief registrationUsesPrgAndIgnoresForgedUserDateAndMenu 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("[비공개 테스트 값]")).andExpect, mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().is3xxRedirection()).andExpect, mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform, post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param, post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param, post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param, post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void registrationUsesPrgAndIgnoresForgedUserDateAndMenu() throws Exception {
        mvc.perform(post("/daily-reviews").param("mealTime","LUNCH").param("starScore","4").param("reviewText","whole meal")
            .param("userid","attacker").param("serveDate","2000-01-01").param("menuId","1"))
            .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/main?reviewMeal=LUNCH#daily-reviews"))
            .andExpect(flash().attributeExists("dailySuccessMessage"));
        assertArrayEquals(new Object[]{4,"whole meal","LUNCH"},arguments);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief invalidScoreAndDuplicateReturnErrorFlash 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform, post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param, post("[비공개 테스트 값]").param, post, flash().attributeExists, flash, assertNull 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void invalidScoreAndDuplicateReturnErrorFlash() throws Exception {
        mvc.perform(post("/daily-reviews").param("mealTime","LUNCH").param("starScore","4.5")).andExpect(flash().attributeExists("dailyErrorMessage")); assertNull(arguments);
        failure = HttpStatus.CONFLICT;
        mvc.perform(post("/daily-reviews").param("mealTime","LUNCH").param("starScore","4")).andExpect(redirectedUrl("/main?reviewMeal=LUNCH#daily-reviews")).andExpect(flash().attributeExists("dailyErrorMessage"));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief ownershipFailuresAreNotReportedAsSuccess 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform, post("[비공개 테스트 값]").param, post, status().isForbidden, status, mvc.perform(post("[비공개 테스트 값]")).andExpect. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void ownershipFailuresAreNotReportedAsSuccess() throws Exception {
        failure = HttpStatus.FORBIDDEN;
        mvc.perform(post("/daily-reviews/1/modify").param("starScore","4")).andExpect(status().isForbidden());
        mvc.perform(post("/daily-reviews/1/remove")).andExpect(status().isForbidden());
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief writesRedirectAndListingIsPublicGet 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform, post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param, post("[비공개 테스트 값]").param, post, redirectedUrl, assertArrayEquals, mvc.perform(post("[비공개 테스트 값]")).andExpect 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void writesRedirectAndListingIsPublicGet() throws Exception {
        mvc.perform(post("/daily-reviews/7/modify").param("starScore","2").param("reviewText","updated")).andExpect(redirectedUrl("/main#daily-reviews"));
        assertArrayEquals(new Object[]{7L,2,"updated"},arguments);
        mvc.perform(post("/daily-reviews/7/remove")).andExpect(redirectedUrl("/main#daily-reviews")); assertArrayEquals(new Object[]{7L},arguments);
        mvc.perform(get("/daily-reviews").param("page","2")).andExpect(redirectedUrl("/main?reviewPage=2#daily-reviews"));
    }
}
