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
import org.zerock.domain.*;
import org.zerock.mapper.MenuMapper;
import org.zerock.mapper.MenuReviewMapper;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 음식별 별점과 리뷰 처리를 담당하는 서비스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다. 구현 인터페이스: MenuReviewService.
 * @see org.zerock.mapper.MenuMapper
 * @see org.zerock.mapper.MenuReviewMapper
 */
@Service
public class MenuReviewServiceImpl implements MenuReviewService {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief menus: 메뉴 데이터 접근 또는 처리 의존 객체.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final MenuMapper menus;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief reviews: 리뷰 목록 또는 리뷰 데이터 접근 객체.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final MenuReviewMapper reviews;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰 객체의 초기 상태와 의존 객체를 설정한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param menus 메뉴 데이터 접근 또는 처리 의존 객체.
     * @param reviews 리뷰 목록 또는 리뷰 데이터 접근 객체.
     */
    @Autowired
    public MenuReviewServiceImpl(MenuMapper menus, MenuReviewMapper reviews) {
        this.menus = menus;
        this.reviews = reviews;
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 메뉴의 존재를 확인한다.
     * @details 본문에서 호출하는 주요 처리: failure, menus.read. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @return 존재가 확인된 메뉴 객체. 메뉴가 없거나 식별번호가 유효하지 않으면 404 예외를 발생시킨다.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private MenuVO requireMenu(Long menuId) {
        if (menuId == null || menuId <= 0) throw failure(HttpStatus.NOT_FOUND, "음식을 찾을 수 없습니다.");
        MenuVO menu = menus.read(menuId);
        if (menu == null) throw failure(HttpStatus.NOT_FOUND, "음식을 찾을 수 없습니다.");
        return menu;
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 변경 경합을 막기 위해 부모 행을 잠근다.
     * @details 본문에서 호출하는 주요 처리: reviews.lockMenu, failure. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private void lock(Long menuId) {
        if (menuId == null || menuId <= 0 || reviews.lockMenu(menuId) == null)
            throw failure(HttpStatus.NOT_FOUND, "음식을 찾을 수 없습니다.");
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 로그인 여부를 확인하고 사용자 아이디를 반환한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().getAuthentication, SecurityContextHolder.getContext, auth.isAuthenticated, failure, auth.getName. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다.
     * @return 인증된 회원 아이디. 미인증 요청은 예외로 거부한다.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private String authenticatedUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken)
            throw failure(HttpStatus.UNAUTHORIZED, "로그인 후 리뷰를 작성해 주세요.");
        return auth.getName();
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 별점과 리뷰 본문을 검증하고 앞뒤 공백을 제거한다.
     * @details 본문에서 호출하는 주요 처리: failure, text.codePoints().allMatch, text.codePoints, Character.isWhitespace, Character.isSpaceChar, text.codePointCount, text.length, text.trim. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param score 요청 별점(리뷰 서비스에서 1~5 검증).
     * @param text 입력 리뷰 본문.
     * @return 앞뒤 공백을 제거한 리뷰 본문. 유효하지 않은 입력은 정상 반환하지 않고 예외를 발생시킨다.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private String validate(Integer score, String text) {
        if (score == null || score < 1 || score > 5)
            throw failure(HttpStatus.BAD_REQUEST, "별점은 1~5점 중 선택해 주세요.");
        if (text == null || text.codePoints().allMatch(c -> Character.isWhitespace(c) || Character.isSpaceChar(c)))
            throw failure(HttpStatus.BAD_REQUEST, "리뷰 내용을 입력해 주세요.");
        if (text.codePointCount(0, text.length()) > 1000)
            throw failure(HttpStatus.BAD_REQUEST, "리뷰는 1,000자 이내로 입력해 주세요.");
        return text.trim();
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 대상 리뷰의 소유권과 관리자 허용 조건을 확인한다.
     * @details 본문에서 호출하는 주요 처리: reviews.read, menuId.equals, review.getMenuId, failure, userid.equals, review.getUserid, SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().anyMatch, SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다.
     * @param menuId 음식 메뉴 식별번호.
     * @param reviewId 음식별 리뷰 식별번호.
     * @param userid 회원 식별 아이디.
     * @param allowAdmin 관리자에게 다른 작성자의 데이터 접근을 허용할지 여부.
     * @return 존재와 소유권 검사를 통과한 리뷰. 대상이 없으면 404, 허용되지 않은 작성자이면 403 예외를 발생시킨다.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private MenuReviewVO owned(Long menuId, Long reviewId, String userid, boolean allowAdmin) {
        MenuReviewVO review = reviewId == null || reviewId <= 0 ? null : reviews.read(reviewId);
        if (review == null || !menuId.equals(review.getMenuId()))
            throw failure(HttpStatus.NOT_FOUND, "이 음식의 리뷰를 찾을 수 없습니다.");
        if (!userid.equals(review.getUserid()) && !(allowAdmin && SecurityContextHolder.getContext().getAuthentication().getAuthorities()
                .stream().anyMatch(role -> "ROLE_ADMIN".equals(role.getAuthority()))))
            throw failure(HttpStatus.FORBIDDEN, "본인이 작성한 리뷰만 변경할 수 있습니다.");
        return review;
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 리뷰 목록과 통계를 페이지 단위로 조회한다.
     * @details 읽기 전용 트랜잭션에서 실행한다. 본문에서 호출하는 주요 처리: result.setMenu, requireMenu, reviews.getSummary, result.setSummary, Math.max, summary.getReviewCount, Math.min, result.setPage 등.
     * @param menuId 음식 메뉴 식별번호.
     * @param requestedPage 사용자가 요청한 페이지 번호(서비스에서 유효 범위로 보정).
     * @return 조회 대상, 별점 집계, 보정한 페이지 번호 및 해당 페이지 리뷰 목록.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Override
    @Transactional(readOnly = true)
    public MenuReviewPage getPage(Long menuId, int requestedPage) {
        MenuReviewPage result = new MenuReviewPage();
        result.setMenu(requireMenu(menuId));
        MenuReviewSummary summary = reviews.getSummary(menuId);
        result.setSummary(summary);
        int totalPages = (int) Math.max(1L, (summary.getReviewCount() + 9L) / 10L);
        int page = Math.max(1, Math.min(requestedPage, totalPages));
        result.setPage(page);
        result.setTotalPages(totalPages);
        result.setReviews(reviews.getList(menuId, (page - 1L) * 10L + 1, page * 10L));
        return result;
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 리뷰 별점 통계를 조회한다.
     * @details 읽기 전용 트랜잭션에서 실행한다. 본문에서 호출하는 주요 처리: requireMenu, reviews.getSummary.
     * @param menuId 음식 메뉴 식별번호.
     * @return 평균 별점, 리뷰 개수와 별점별 개수를 포함하는 집계 결과.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Override
    @Transactional(readOnly = true)
    public MenuReviewSummary getSummary(Long menuId) {
        requireMenu(menuId);
        return reviews.getSummary(menuId);
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: getListByUserid에서 지정 조건에 맞는 목록을 조회한다.
     * @details 읽기 전용 트랜잭션에서 실행한다. 본문에서 호출하는 주요 처리: reviews.getListByUserid.
     * @param userid 회원 식별 아이디.
     * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
     */
    @Override
    @Transactional(readOnly = true)
    public List<MenuReviewVO> getListByUserid(String userid) {
        return reviews.getListByUserid(userid);
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 로그인 사용자 기준 하루 한 건을 확인하고 리뷰와 메뉴 평균을 트랜잭션으로 저장한다.
     * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: authenticatedUser, validate, lock, reviews.countToday, failure, review.setMenuId, review.setUserid, review.setStarScore 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @param score 요청 별점(리뷰 서비스에서 1~5 검증).
     * @param text 입력 리뷰 본문.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     * @throws IllegalStateException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Override
    @Transactional
    public void register(Long menuId, Integer score, String text) {
        String userid = authenticatedUser();
        String content = validate(score, text);
        lock(menuId); // Serialize all mutations before checking daily duplicates or recalculating AVG.
        if (reviews.countToday(menuId, userid) > 0)
            throw failure(HttpStatus.CONFLICT, "같은 음식의 리뷰는 하루에 한 번만 작성할 수 있습니다.");
        MenuReviewVO review = new MenuReviewVO();
        review.setMenuId(menuId);
        review.setUserid(userid);
        review.setStarScore(score);
        review.setReviewText(content);
        try {
            if (reviews.insert(review) != 1) throw new IllegalStateException("Review insert failed");
        } catch (DuplicateKeyException e) {
            throw failure(HttpStatus.CONFLICT, "같은 음식의 리뷰는 하루에 한 번만 작성할 수 있습니다.");
        }
        refresh(menuId);
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 작성자와 당일 수정 가능 여부를 확인하고 리뷰 및 메뉴 평균을 갱신한다.
     * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: authenticatedUser, validate, lock, owned, review.isEditable, failure, review.setStarScore, review.setReviewText 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @param reviewId 음식별 리뷰 식별번호.
     * @param score 요청 별점(리뷰 서비스에서 1~5 검증).
     * @param text 입력 리뷰 본문.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     * @throws IllegalStateException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Override
    @Transactional
    public void modify(Long menuId, Long reviewId, Integer score, String text) {
        String userid = authenticatedUser();
        String content = validate(score, text);
        lock(menuId);
        MenuReviewVO review = owned(menuId, reviewId, userid, false);
        if (!review.isEditable()) throw failure(HttpStatus.FORBIDDEN, "리뷰는 작성한 당일에만 수정할 수 있습니다.");
        review.setStarScore(score);
        review.setReviewText(content);
        // Repeat date/owner/menu predicates in SQL, including a midnight boundary during the request.
        if (reviews.update(review) != 1) throw failure(HttpStatus.FORBIDDEN, "리뷰 수정 가능 시간이 지났습니다.");
        refresh(menuId);
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 작성자 또는 관리자 권한으로 리뷰를 논리 삭제하고 메뉴 평균을 갱신한다.
     * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: authenticatedUser, lock, owned, reviews.delete, review.getUserid, failure, refresh. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @param reviewId 음식별 리뷰 식별번호.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     * @throws IllegalStateException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Override
    @Transactional
    public void remove(Long menuId, Long reviewId) {
        String userid = authenticatedUser();
        lock(menuId);
        MenuReviewVO review = owned(menuId, reviewId, userid, true);
        if (reviews.delete(menuId, reviewId, review.getUserid()) != 1) throw failure(HttpStatus.CONFLICT, "리뷰가 이미 변경되었습니다.");
        refresh(menuId);
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 삭제되지 않은 리뷰를 기준으로 메뉴 평균 별점을 다시 저장한다.
     * @details 본문에서 호출하는 주요 처리: reviews.refreshAverage. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @throws IllegalStateException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private void refresh(Long menuId) {
        if (reviews.refreshAverage(menuId) != 1) throw new IllegalStateException("Menu average update failed");
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: HTTP 상태를 포함하는 예외 객체를 생성한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param status 응답 HTTP 상태.
     * @param message 오류 설명.
     * @return 전달받은 HTTP 상태와 메시지를 보관하는 ResponseStatusException 객체. 이 메서드 자체는 객체를 반환한다.
     */
    private static ResponseStatusException failure(HttpStatus status, String message) {
        return new ResponseStatusException(status, message);
    }


}
