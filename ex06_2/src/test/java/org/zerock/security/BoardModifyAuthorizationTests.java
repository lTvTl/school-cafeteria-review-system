package org.zerock.security;

import static org.junit.Assert.*;

import java.lang.reflect.Proxy;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.servlet.mvc.support.RedirectAttributesModelMap;
import org.zerock.controller.BoardController;
import org.zerock.domain.BoardVO;
import org.zerock.domain.Criteria;
import org.zerock.service.BoardService;

/**
 * 게시글 수정 인가가 요청 writer가 아니라 DB에 저장된 작성자를 기준으로 하는지 검증한다.
 * 실제 @PreAuthorize 식을 메서드 보안 프록시로 평가하며 DB는 사용하지 않는다.
 */
public class BoardModifyAuthorizationTests {
    private AnnotationConfigApplicationContext context;
    private final AtomicInteger modifyCalls = new AtomicInteger();

    @Configuration
    @EnableGlobalMethodSecurity(prePostEnabled = true, proxyTargetClass = true)
    static class Config { }

    @Before public void setUp() {
        context = new AnnotationConfigApplicationContext();
        context.register(Config.class);
        // Bean name must match the SpEL reference @boardServiceImpl used by the real expression.
        BoardService stub = (BoardService) Proxy.newProxyInstance(BoardService.class.getClassLoader(),
            new Class<?>[]{BoardService.class}, (proxy, method, args) -> {
                if (method.getName().equals("get")) {
                    if (((Long) args[0]) != 1L) return null;
                    BoardVO stored = new BoardVO();
                    stored.setBno(1L);
                    stored.setWriter("owner");
                    return stored;
                }
                if (method.getName().equals("modify")) { modifyCalls.incrementAndGet(); return true; }
                throw new UnsupportedOperationException(method.getName());
            });
        context.getBeanFactory().registerSingleton("boardServiceImpl", stub);
        context.registerBean("boardController", BoardController.class, () -> new BoardController(stub));
        context.refresh();
    }
    @After public void tearDown() {
        SecurityContextHolder.clearContext();
        if (context != null) context.close();
    }

    private void login(String user, String role) {
        SecurityContextHolder.getContext().setAuthentication(
            new UsernamePasswordAuthenticationToken(user, "unused", AuthorityUtils.createAuthorityList(role)));
    }
    private String modify(long bno, String requestWriter) {
        BoardVO board = new BoardVO();
        board.setBno(bno);
        board.setWriter(requestWriter);
        return context.getBean(BoardController.class).modify(board, new Criteria(), new RedirectAttributesModelMap());
    }

    @Test public void ownerCanModifyOwnPost() {
        login("owner", "ROLE_MEMBER");
        assertEquals("redirect:/board/list" + new Criteria().getListLink(), modify(1L, "owner"));
        assertEquals(1, modifyCalls.get());
    }

    @Test public void otherUserIsDeniedEvenWhenRequestWriterIsTheirOwnId() {
        login("mallory", "ROLE_MEMBER");
        assertThrows(AccessDeniedException.class, () -> modify(1L, "mallory"));
        assertEquals(0, modifyCalls.get());
    }

    @Test public void otherUserIsDeniedWhenSpoofingTheOwnerAsWriter() {
        login("mallory", "ROLE_MEMBER");
        assertThrows(AccessDeniedException.class, () -> modify(1L, "owner"));
        assertEquals(0, modifyCalls.get());
    }

    @Test public void adminIsAllowedLikeRemove() {
        login("admin0", "ROLE_ADMIN");
        modify(1L, "anything");
        assertEquals(1, modifyCalls.get());
    }

    @Test public void unknownPostIsDeniedForRegularUsers() {
        login("owner", "ROLE_MEMBER");
        assertThrows(AccessDeniedException.class, () -> modify(999L, "owner"));
        assertEquals(0, modifyCalls.get());
    }
}
