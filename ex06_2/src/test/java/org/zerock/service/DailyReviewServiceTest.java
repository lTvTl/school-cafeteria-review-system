package org.zerock.service;

import static org.junit.Assert.*;
import java.lang.reflect.Proxy;
import java.util.*;
import org.junit.*;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.server.ResponseStatusException;
import org.zerock.domain.*;
import org.zerock.mapper.DailyReviewMapper;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief DailyReviewService 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.
 * @see org.zerock.service.DailyReviewService
 * @see org.zerock.domain.DailyReviewVO
 */
public class DailyReviewServiceTest {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief service: DailyReviewService 처리 의존 객체.
     */
    private DailyReviewService service;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief own 테스트 상태 또는 검증 입력(DailyReviewVO).
     */
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief inserted 테스트 상태 또는 검증 입력(DailyReviewVO).
     */
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief existing: existing 테스트 상태 또는 검증 입력(DailyReviewVO); inserted: inserted 테스트 상태 또는 검증 입력(DailyReviewVO); own: own 테스트 상태 또는 검증 입력(DailyReviewVO).
     */
    private DailyReviewVO existing, inserted, own;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief calls: calls 테스트 상태 또는 검증 입력(List<String>).
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final List<String> calls = new ArrayList<>();
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief today: 주간 식단 계산 기준 날짜.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final Date today = new Date(1795392000000L);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 조회 대상 전체 행 수.
     */
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief writeCount: writeCount 테스트 상태 또는 검증 입력(int); total: 조회 대상 전체 행 수.
     */
    private int writeCount = 1, total;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief duplicate: duplicate 테스트 상태 또는 검증 입력(boolean).
     */
    private boolean duplicate;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 조회 마지막 행 번호.
     */
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief start: 조회 시작 행 번호; end: 조회 마지막 행 번호.
     */
    private long start, end;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief DailyReviewServiceTest: setup에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.
     * @details 본문에서 호출하는 주요 처리: login, existing.setDailyReviewId, existing.setUserid, existing.setServeDate, existing.setEditable, Proxy.newProxyInstance, getClass().getClassLoader, getClass 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws DuplicateKeyException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     * @throws AssertionError 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Before public void setup() {
        login("alice"); existing = new DailyReviewVO(); existing.setDailyReviewId(1L);
        existing.setUserid("alice"); existing.setServeDate(today); existing.setEditable(true);
        DailyReviewMapper mapper = (DailyReviewMapper) Proxy.newProxyInstance(getClass().getClassLoader(),
            new Class<?>[]{DailyReviewMapper.class}, (p, m, a) -> {
                calls.add(m.getName());
                switch (m.getName()) {
                    case "today": return today;
                    case "lockUser": return a[0];
                    case "read": return existing;
                    case "findOwn": assertEquals(today, a[0]); return own;
                    case "insert": if (duplicate) throw new DuplicateKeyException("race"); inserted = (DailyReviewVO)a[0]; return writeCount;
                    case "update": return writeCount;
                    case "delete": assertEquals(existing.getUserid(), a[1]); return writeCount;
                    case "getSummary": assertEquals(today, a[0]); DailyReviewSummary summary = new DailyReviewSummary(); summary.setReviewCount(total); return summary;
                    case "getList": assertEquals(today, a[0]); start = (Long)a[1]; end = (Long)a[2]; return Collections.emptyList();
                    default: throw new AssertionError(m.getName());
                }
            });
        service = new DailyReviewServiceImpl(mapper);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief administratorCanRemoveAnotherUsersReviewButCannotEditIt 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().setAuthentication, SecurityContextHolder.getContext, org.springframework.security.core.authority.AuthorityUtils.createAuthorityList, expect, service.modify, existing.setEditable, service.remove, assertTrue 등. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void administratorCanRemoveAnotherUsersReviewButCannotEditIt() {
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(
                "admin", "unused", org.springframework.security.core.authority.AuthorityUtils.createAuthorityList("ROLE_ADMIN")));
        expect(HttpStatus.FORBIDDEN, () -> service.modify(1L, 4, "change"));
        existing.setEditable(false);
        service.remove(1L);
        assertTrue(calls.contains("delete"));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief DailyReviewServiceTest: clear에서 테스트 실행 후 상태 또는 자원을 정리한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @After public void clear() { SecurityContextHolder.clearContext(); }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief DailyReviewServiceTest: login에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().setAuthentication, SecurityContextHolder.getContext, Collections.emptyList. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param user user 테스트 상태 또는 검증 입력(String).
     */
    private void login(String user) { SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(user,"unused",Collections.emptyList())); }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief DailyReviewServiceTest: expect에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: action.run, fail, assertEquals, e.getStatus. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param status 응답 HTTP 상태.
     * @param action action 테스트 상태 또는 검증 입력(Runnable).
     */
    private void expect(HttpStatus status, Runnable action) {
        try { action.run(); fail("Expected " + status); } catch (ResponseStatusException e) { assertEquals(status,e.getStatus()); }
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief recordsSelectedMealAndRejectsUnknownMeal 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: service.register, assertEquals, inserted.getMealTime, expect. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void recordsSelectedMealAndRejectsUnknownMeal() {
        service.register(5, "breakfast", "BREAKFAST");
        assertEquals("BREAKFAST", inserted.getMealTime());
        service.register(3, "lunch", "LUNCH");
        assertEquals("LUNCH", inserted.getMealTime());
        expect(HttpStatus.BAD_REQUEST, () -> service.register(4, "dinner", "DINNER"));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief anonymousCanReadButCannotWrite 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext, expect, service.register, service.modify, service.remove, assertTrue, calls.isEmpty, service.getPage 등. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void anonymousCanReadButCannotWrite() {
        SecurityContextHolder.clearContext();
        expect(HttpStatus.UNAUTHORIZED, () -> service.register(5,"text", "LUNCH"));
        expect(HttpStatus.UNAUTHORIZED, () -> service.modify(1L,5,"text"));
        expect(HttpStatus.UNAUTHORIZED, () -> service.remove(1L));
        assertTrue(calls.isEmpty()); service.getPage(1, "LUNCH"); assertFalse(calls.contains("findOwn"));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief validatesScoreAndUnicodeTextBeforeDatabaseAccess 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: expect, service.register, String.join, Collections.nCopies, assertTrue, calls.isEmpty. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void validatesScoreAndUnicodeTextBeforeDatabaseAccess() {
        for (Integer score : new Integer[]{null,0,6}) expect(HttpStatus.BAD_REQUEST, () -> service.register(score,"text", "LUNCH"));
        for (String text : new String[]{null,""," \t\n","\u00a0\u3000",String.join("",Collections.nCopies(1001,"가"))})
            expect(HttpStatus.BAD_REQUEST, () -> service.register(4,text, "LUNCH"));
        assertTrue(calls.isEmpty());
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief identityAndDateComeFromServerAndThousandKoreanCharactersAreAllowed 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: String.join, Collections.nCopies, service.register, assertEquals, inserted.getUserid, inserted.getServeDate, inserted.getReviewText, Arrays.asList. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void identityAndDateComeFromServerAndThousandKoreanCharactersAreAllowed() {
        String text = String.join("",Collections.nCopies(1000,"가")); service.register(4,text, "LUNCH");
        assertEquals("alice",inserted.getUserid()); assertEquals(today,inserted.getServeDate()); assertEquals(text,inserted.getReviewText());
        assertEquals(Arrays.asList("lockUser","today","findOwn","insert"),calls);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief serviceAndDatabaseBothRejectDuplicate 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: expect, service.register, assertFalse, calls.contains. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void serviceAndDatabaseBothRejectDuplicate() {
        own = existing; expect(HttpStatus.CONFLICT, () -> service.register(4,"duplicate", "LUNCH")); assertFalse(calls.contains("insert"));
        own = null; duplicate = true; expect(HttpStatus.CONFLICT, () -> service.register(4,"race", "LUNCH"));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief foreignAndMissingReviewsAreProtected 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: login, expect, service.modify, service.remove, assertFalse, calls.contains. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void foreignAndMissingReviewsAreProtected() {
        login("bob"); expect(HttpStatus.FORBIDDEN, () -> service.modify(1L,4,"attack")); expect(HttpStatus.FORBIDDEN, () -> service.remove(1L));
        expect(HttpStatus.NOT_FOUND, () -> service.remove(-1L)); existing = null; expect(HttpStatus.NOT_FOUND, () -> service.modify(99L,4,"missing"));
        assertFalse(calls.contains("update")); assertFalse(calls.contains("delete"));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief oldReviewCanOnlyBeDeletedAndDayIsRecheckedDuringWrite 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: existing.setEditable, expect, service.modify, service.remove, assertTrue, calls.contains, service.register. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void oldReviewCanOnlyBeDeletedAndDayIsRecheckedDuringWrite() {
        existing.setEditable(false); expect(HttpStatus.FORBIDDEN, () -> service.modify(1L,4,"old"));
        service.remove(1L); assertTrue(calls.contains("delete"));
        existing.setEditable(true); writeCount = 0;
        expect(HttpStatus.FORBIDDEN, () -> service.modify(1L,4,"midnight"));
        expect(HttpStatus.CONFLICT, () -> service.register(4,"midnight", "LUNCH"));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief pagingUsesOneCapturedDayAndOwnReviewIsFetchedOnEveryPage 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: service.getPage, assertEquals, page.getPage, assertSame, page.getOwnReview, Collections.frequency, assertTrue, service.getPage(-1, "[비공개 테스트 값]").getPage. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void pagingUsesOneCapturedDayAndOwnReviewIsFetchedOnEveryPage() {
        own = existing; total = 21; DailyReviewPage page = service.getPage(Integer.MAX_VALUE, "LUNCH");
        assertEquals(3,page.getPage()); assertEquals(21,start); assertEquals(30,end); assertSame(own,page.getOwnReview());
        assertEquals(1,Collections.frequency(calls,"today"));
        total = Integer.MAX_VALUE; service.getPage(Integer.MAX_VALUE, "LUNCH"); assertTrue(end > Integer.MAX_VALUE);
        assertEquals(1,service.getPage(-1, "LUNCH").getPage());
    }
}
