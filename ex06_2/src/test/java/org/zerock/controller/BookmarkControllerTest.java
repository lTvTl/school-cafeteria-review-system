package org.zerock.controller;

import static org.junit.Assert.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import java.lang.reflect.Proxy;
import org.junit.*;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.server.ResponseStatusException;
import org.zerock.domain.BookmarkStatus;
import org.zerock.service.BookmarkService;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief BookmarkController 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.controller. 테스트 소스에 선언되어 있다.
 */
public class BookmarkControllerTest {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief mvc: mvc 테스트 상태 또는 검증 입력(MockMvc).
     */
    private MockMvc mvc;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief rejected: rejected 테스트 상태 또는 검증 입력(HttpStatus).
     */
    private HttpStatus rejected;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief passed: passed 테스트 상태 또는 검증 입력(Object[]).
     */
    private Object[] passed;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief BookmarkControllerTest: setup에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.
     * @details 본문에서 호출하는 주요 처리: Proxy.newProxyInstance, getClass().getClassLoader, getClass, m.getName().equals, m.getName, MockMvcBuilders.standaloneSetup(new BookmarkController(service)).build, MockMvcBuilders.standaloneSetup. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Before public void setup() {
        BookmarkService service=(BookmarkService)Proxy.newProxyInstance(getClass().getClassLoader(),new Class<?>[]{BookmarkService.class},(p,m,a)->{
            if(rejected!=null)throw new ResponseStatusException(rejected,"rejected");passed=a;return new BookmarkStatus((Long)a[0],m.getName().equals("add"),m.getName().equals("add")?3:2);
        });mvc=MockMvcBuilders.standaloneSetup(new BookmarkController(service)).build();
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief writesReturnCommittedJsonAndIgnoreSuppliedUserid 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andReturn().getResponse().getContentAsString, mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andReturn().getResponse, mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andReturn, mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform, post("[비공개 테스트 값]").param, post, status().isOk 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void writesReturnCommittedJsonAndIgnoreSuppliedUserid() throws Exception {
        com.fasterxml.jackson.databind.ObjectMapper json=new com.fasterxml.jackson.databind.ObjectMapper();
        String added=mvc.perform(post("/menu/7/bookmark/add").param("userid","attacker")).andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
        assertEquals(json.readTree("{\"menuId\":7,\"bookmarked\":true,\"bookmarkCnt\":3}"),json.readTree(added));assertArrayEquals(new Object[]{7L},passed);
        String removed=mvc.perform(post("/menu/7/bookmark/remove")).andReturn().getResponse().getContentAsString();
        assertEquals(json.readTree("{\"menuId\":7,\"bookmarked\":false,\"bookmarkCnt\":2}"),json.readTree(removed));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief getNeverChangesBookmarks 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: mvc.perform(get("[비공개 테스트 값]")).andExpect, mvc.perform, get, status().isMethodNotAllowed, status, mvc.perform(get("[비공개 테스트 값]")).andExpect, assertNull. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void getNeverChangesBookmarks() throws Exception {
        mvc.perform(get("/menu/7/bookmark/add")).andExpect(status().isMethodNotAllowed());mvc.perform(get("/menu/7/bookmark/remove")).andExpect(status().isMethodNotAllowed());assertNull(passed);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief missingMenuReturns404AndUnauthenticatedServiceReturns401 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: mvc.perform(post("[비공개 테스트 값]")).andExpect, mvc.perform, post, status().isNotFound, status, mvc.perform(post("[비공개 테스트 값]")).andExpect, status().isUnauthorized. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void missingMenuReturns404AndUnauthenticatedServiceReturns401() throws Exception {
        rejected=HttpStatus.NOT_FOUND;mvc.perform(post("/menu/999/bookmark/add")).andExpect(status().isNotFound());
        rejected=HttpStatus.UNAUTHORIZED;mvc.perform(post("/menu/7/bookmark/remove")).andExpect(status().isUnauthorized());
    }
}
