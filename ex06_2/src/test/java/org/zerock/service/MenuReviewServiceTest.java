package org.zerock.service;

import static org.junit.Assert.*;
import java.lang.reflect.Proxy;
import java.util.*;
import org.junit.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.server.ResponseStatusException;
import org.zerock.domain.*;
import org.zerock.mapper.*;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief MenuReviewService 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.
 * @see org.zerock.service.MenuReviewService
 * @see org.zerock.domain.MenuReviewVO
 */
public class MenuReviewServiceTest {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief service: MenuReviewService 처리 의존 객체.
     */
    private MenuReviewService service;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief existing: existing 테스트 상태 또는 검증 입력(MenuReviewVO).
     */
    private MenuReviewVO existing;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief calls: calls 테스트 상태 또는 검증 입력(List<String>).
     */
    private List<String> calls;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief duplicates: duplicates 테스트 상태 또는 검증 입력(int).
     */
    private int duplicates;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief menuExists: menuExists 테스트 상태 또는 검증 입력(boolean).
     */
    private boolean menuExists;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief updateCount: updateCount 테스트 상태 또는 검증 입력(int).
     */
    private int updateCount;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief total: 조회 대상 전체 행 수.
     */
    private int total;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief start: 조회 시작 행 번호.
     */
    private long start;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief end: 조회 마지막 행 번호.
     */
    private long end;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief inserted: inserted 테스트 상태 또는 검증 입력(MenuReviewVO).
     */
    private MenuReviewVO inserted;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewServiceTest: setUp에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.
     * @details 본문에서 호출하는 주요 처리: existing.setMenuId, existing.setReviewId, existing.setUserid, existing.setEditable, login, Proxy.newProxyInstance, MenuMapper.class.getClassLoader, m.getName().equals 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws UnsupportedOperationException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Before public void setUp() {
        calls = new ArrayList<>(); duplicates = 0; menuExists = true; updateCount = 1; total = 0;
        existing = new MenuReviewVO(); existing.setMenuId(1L); existing.setReviewId(10L);
        existing.setUserid("alice"); existing.setEditable(true);
        login("alice");
        MenuMapper menus = (MenuMapper) Proxy.newProxyInstance(MenuMapper.class.getClassLoader(), new Class<?>[]{MenuMapper.class}, (p,m,a) -> {
            if (m.getName().equals("read")) {
                if (!menuExists) return null;
                MenuVO menu = new MenuVO(); menu.setMenuId((Long)a[0]); menu.setCategory("MAIN"); return menu;
            }
            throw new UnsupportedOperationException(m.getName());
        });
        MenuReviewMapper reviews = (MenuReviewMapper) Proxy.newProxyInstance(MenuReviewMapper.class.getClassLoader(), new Class<?>[]{MenuReviewMapper.class}, (p,m,a) -> {
            calls.add(m.getName());
            switch(m.getName()) {
                case "lockMenu": return menuExists ? a[0] : null;
                case "read": return existing;
                case "countToday": return duplicates;
                case "insert": inserted = (MenuReviewVO)a[0]; return 1;
                case "update": return updateCount;
                case "delete": assertEquals(existing.getUserid(), a[2]); return 1;
                case "refreshAverage": return 1;
                case "getSummary": MenuReviewSummary s = new MenuReviewSummary(); s.setReviewCount(total); return s;
                case "getList": start=(Long)a[1]; end=(Long)a[2]; return Collections.emptyList();
                default: throw new UnsupportedOperationException(m.getName());
            }
        });
        service = new MenuReviewServiceImpl(menus, reviews);
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief administratorCanRemoveAnotherUsersReviewButCannotEditIt 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().setAuthentication, SecurityContextHolder.getContext, org.springframework.security.core.authority.AuthorityUtils.createAuthorityList, expect, service.modify, existing.setEditable, service.remove, assertTrue 등. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void administratorCanRemoveAnotherUsersReviewButCannotEditIt() {
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(
                "admin", "unused", org.springframework.security.core.authority.AuthorityUtils.createAuthorityList("ROLE_ADMIN")));
        expect(HttpStatus.FORBIDDEN, () -> service.modify(1L, 10L, 4, "change"));
        existing.setEditable(false);
        service.remove(1L, 10L);
        assertTrue(calls.contains("delete"));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewServiceTest: clearSecurity에서 테스트 실행 후 상태 또는 자원을 정리한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @After public void clearSecurity() { SecurityContextHolder.clearContext(); }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewServiceTest: login에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().setAuthentication, SecurityContextHolder.getContext, Collections.emptyList. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param id 대상 식별번호.
     */
    private void login(String id) { SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(id,"unused",Collections.emptyList())); }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewServiceTest: expect에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: action.run, fail, assertEquals, e.getStatus. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param status 응답 HTTP 상태.
     * @param action action 테스트 상태 또는 검증 입력(Runnable).
     */
    private void expect(HttpStatus status, Runnable action) {
        try { action.run(); fail("Expected " + status); }
        catch (ResponseStatusException e) { assertEquals(status, e.getStatus()); }
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief unauthenticatedMutationIsRejected 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext, expect, service.register, service.modify, service.remove, assertTrue, calls.isEmpty. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void unauthenticatedMutationIsRejected() {
        SecurityContextHolder.clearContext();
        expect(HttpStatus.UNAUTHORIZED, () -> service.register(1L, 5, "good"));
        expect(HttpStatus.UNAUTHORIZED, () -> service.modify(1L, 10L, 5, "good"));
        expect(HttpStatus.UNAUTHORIZED, () -> service.remove(1L, 10L));
        assertTrue(calls.isEmpty());
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief validatesStarsAndUnicodeWhitespaceBeforeWriting 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: expect, service.register, String.join, Collections.nCopies, assertTrue, calls.isEmpty. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void validatesStarsAndUnicodeWhitespaceBeforeWriting() {
        for (Integer score : new Integer[]{null, 0, 6}) expect(HttpStatus.BAD_REQUEST, () -> service.register(1L,score,"text"));
        for (String text : new String[]{null,"", " \n\t", "\u00a0\u3000", String.join("",Collections.nCopies(1001,"가"))})
            expect(HttpStatus.BAD_REQUEST, () -> service.register(1L,5,text));
        assertTrue(calls.isEmpty());
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief acceptsThousandKoreanCharactersAndUsesAuthenticatedIdentity 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: String.join, Collections.nCopies, service.register, assertEquals, inserted.getUserid, inserted.getReviewText, Arrays.asList. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void acceptsThousandKoreanCharactersAndUsesAuthenticatedIdentity() {
        String text = String.join("",Collections.nCopies(1000,"가"));
        service.register(1L,5,text);
        assertEquals("alice",inserted.getUserid()); assertEquals(text,inserted.getReviewText());
        assertEquals(Arrays.asList("lockMenu","countToday","insert","refreshAverage"),calls);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief duplicatesDoNotWriteOrRefresh 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: expect, service.register, assertEquals, Arrays.asList. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void duplicatesDoNotWriteOrRefresh() {
        duplicates=1; expect(HttpStatus.CONFLICT, () -> service.register(1L,5,"text"));
        assertEquals(Arrays.asList("lockMenu","countToday"),calls);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief missingMenuAndInvalidIdAreNotFound 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: expect, service.register, service.getPage, service.getSummary. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void missingMenuAndInvalidIdAreNotFound() {
        menuExists=false; expect(HttpStatus.NOT_FOUND, () -> service.register(99L,5,"text"));
        expect(HttpStatus.NOT_FOUND, () -> service.getPage(-1L,1));
        expect(HttpStatus.NOT_FOUND, () -> service.getSummary(99L));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief otherUsersCannotModifyOrDelete 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: login, expect, service.modify, service.remove, assertFalse, calls.contains. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void otherUsersCannotModifyOrDelete() {
        login("bob"); expect(HttpStatus.FORBIDDEN, () -> service.modify(1L,10L,5,"text"));
        expect(HttpStatus.FORBIDDEN, () -> service.remove(1L,10L));
        assertFalse(calls.contains("update")); assertFalse(calls.contains("delete"));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief reviewMustBelongToRequestedMenu 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: expect, service.modify, service.remove. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void reviewMustBelongToRequestedMenu() {
        expect(HttpStatus.NOT_FOUND, () -> service.modify(2L,10L,5,"text"));
        expect(HttpStatus.NOT_FOUND, () -> service.remove(2L,10L));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief oldReviewCannotBeModifiedButCanBeDeleted 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: existing.setEditable, expect, service.modify, service.remove, assertTrue, calls.contains, assertFalse. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void oldReviewCannotBeModifiedButCanBeDeleted() {
        existing.setEditable(false);
        expect(HttpStatus.FORBIDDEN, () -> service.modify(1L,10L,4,"text"));
        service.remove(1L,10L);
        assertTrue(calls.contains("delete")); assertTrue(calls.contains("refreshAverage"));
        assertFalse(calls.contains("update"));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief midnightBoundaryBlocksUpdateAndAverageRefresh 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: expect, service.modify, assertFalse, calls.contains. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void midnightBoundaryBlocksUpdateAndAverageRefresh() {
        updateCount=0; expect(HttpStatus.FORBIDDEN, () -> service.modify(1L,10L,3,"text"));
        assertFalse(calls.contains("refreshAverage"));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief modificationsLockBeforeReadingAndRefreshAfterWriting 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: service.modify, assertEquals, Arrays.asList. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void modificationsLockBeforeReadingAndRefreshAfterWriting() {
        service.modify(1L,10L,3,"updated");
        assertEquals(Arrays.asList("lockMenu","read","update","refreshAverage"),calls);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief pagingClampsBoundsWithoutIntegerOverflow 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: assertEquals, service.getPage(1L, Integer.MAX_VALUE).getPage, service.getPage, service.getPage(1L, -10).getPage, assertTrue. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void pagingClampsBoundsWithoutIntegerOverflow() {
        total=21; assertEquals(3,service.getPage(1L,Integer.MAX_VALUE).getPage()); assertEquals(21,start); assertEquals(30,end);
        assertEquals(1,service.getPage(1L,-10).getPage()); assertEquals(1,start);
        total=Integer.MAX_VALUE; service.getPage(1L,Integer.MAX_VALUE); assertTrue(end > Integer.MAX_VALUE);
    }
}
