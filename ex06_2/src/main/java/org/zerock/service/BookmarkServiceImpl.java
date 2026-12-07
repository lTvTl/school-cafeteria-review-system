package org.zerock.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.zerock.domain.BookmarkStatus;
import org.zerock.domain.BookmarkVO;
import org.zerock.mapper.BookmarkMapper;
import org.zerock.mapper.MenuMapper;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 메뉴 북마크 처리를 담당하는 서비스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다. 구현 인터페이스: BookmarkService.
 * @see org.zerock.mapper.MenuMapper
 * @see org.zerock.mapper.BookmarkMapper
 */
@Service
public class BookmarkServiceImpl implements BookmarkService {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief menus: 메뉴 데이터 접근 또는 처리 의존 객체.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final MenuMapper menus;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief bookmarks: 북마크 데이터 접근 객체.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final BookmarkMapper bookmarks;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크 객체의 초기 상태와 의존 객체를 설정한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param menus 메뉴 데이터 접근 또는 처리 의존 객체.
     * @param bookmarks 북마크 데이터 접근 객체.
     */
    @Autowired
    public BookmarkServiceImpl(MenuMapper menus, BookmarkMapper bookmarks) {
        this.menus = menus;
        this.bookmarks = bookmarks;
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: 로그인 사용자 아이디 또는 null을 반환한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().getAuthentication, SecurityContextHolder.getContext, auth.isAuthenticated, auth.getName. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다.
     * @return 인증된 회원 아이디. 인증이 없거나 익명 사용자이면 null.
     */
    private String currentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken ? null : auth.getName();
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: 로그인 여부를 확인하고 사용자 아이디를 반환한다.
     * @details 본문에서 호출하는 주요 처리: currentUser. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @return 인증된 회원 아이디. 미인증 요청은 예외로 거부한다.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private String authenticatedUser() {
        String user = currentUser();
        if (user == null) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인 후 북마크해 주세요.");
        return user;
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: validateId에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private void validateId(Long menuId) {
        if (menuId == null || menuId <= 0) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "음식을 찾을 수 없습니다.");
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: add에서 데이터를 추가한다.
     * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: change.
     * @param menuId 음식 메뉴 식별번호.
     * @return 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     * @throws IllegalStateException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Override
    @Transactional
    public BookmarkStatus add(Long menuId) { return change(menuId, true); }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: 대상 데이터를 삭제한다.
     * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: change.
     * @param menuId 음식 메뉴 식별번호.
     * @return 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     * @throws IllegalStateException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Override
    @Transactional
    public BookmarkStatus remove(Long menuId) { return change(menuId, false); }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 행을 잠그고 북마크를 멱등 변경한 후 실제 개수로 캐시를 갱신한다.
     * @details 본문에서 호출하는 주요 처리: authenticatedUser, validateId, bookmarks.lockMenu, bookmarks.exists, row.setUserid, row.setMenuId, bookmarks.insert, bookmarks.delete 등. 조건 분기 6개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @param add 북마크 추가 여부(false이면 삭제).
     * @return 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     * @throws IllegalStateException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private BookmarkStatus change(Long menuId, boolean add) {
        String userid = authenticatedUser();
        validateId(menuId);
        // All bookmark mutations lock the same parent row, including repeated requests.
        // This lock order also agrees with the existing menu review service.
        if (bookmarks.lockMenu(menuId) == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "음식을 찾을 수 없습니다.");
        if (add) {
            if (bookmarks.exists(menuId, userid) == 0) {
                BookmarkVO row = new BookmarkVO(); row.setUserid(userid); row.setMenuId(menuId);
                try {
                    if (bookmarks.insert(row) != 1) throw new IllegalStateException("Bookmark insert failed");
                } catch (DuplicateKeyException e) {
                    // The UNIQUE key also protects against inserts outside this service.
                    if (bookmarks.exists(menuId, userid) == 0) throw e;
                }
            }
        } else {
            bookmarks.delete(menuId, userid); // Idempotent: deleting a missing bookmark is successful.
        }
        if (bookmarks.refreshCount(menuId) != 1) throw new IllegalStateException("Bookmark count update failed");
        return status(menuId, userid);
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: 현재 상태를 조회한다.
     * @details 본문에서 호출하는 주요 처리: bookmarks.exists, bookmarks.countByMenu.
     * @param menuId 음식 메뉴 식별번호.
     * @param userid 회원 식별 아이디.
     * @return 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
     */
    private BookmarkStatus status(Long menuId, String userid) {
        return new BookmarkStatus(menuId, userid != null && bookmarks.exists(menuId, userid) > 0, bookmarks.countByMenu(menuId));
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: 메뉴의 현재 북마크 상태를 조회한다.
     * @details 읽기 전용 트랜잭션에서 실행한다. 본문에서 호출하는 주요 처리: validateId, menus.read, status, currentUser. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @return 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Override
    @Transactional(readOnly = true)
    public BookmarkStatus getStatus(Long menuId) {
        validateId(menuId);
        if (menus.read(menuId) == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "음식을 찾을 수 없습니다.");
        return status(menuId, currentUser());
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: 현재 로그인 사용자의 북마크 목록을 조회한다.
     * @details 읽기 전용 트랜잭션에서 실행한다. 본문에서 호출하는 주요 처리: bookmarks.getListByUser, authenticatedUser.
     * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Override
    @Transactional(readOnly = true)
    public List<BookmarkVO> getMyBookmarks() { return bookmarks.getListByUser(authenticatedUser()); }
}
