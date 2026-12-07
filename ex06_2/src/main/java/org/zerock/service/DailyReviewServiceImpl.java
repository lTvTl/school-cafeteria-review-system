package org.zerock.service;

import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.zerock.domain.DailyReviewPage;
import org.zerock.domain.DailyReviewVO;
import org.zerock.mapper.DailyReviewMapper;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 당일 끼니별 학식 리뷰 처리를 담당하는 서비스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다. 구현 인터페이스: DailyReviewService.
 * @see org.zerock.mapper.DailyReviewMapper
 */
@Service
public class DailyReviewServiceImpl implements DailyReviewService {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief reviews: 리뷰 목록 또는 리뷰 데이터 접근 객체.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final DailyReviewMapper reviews;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰 객체의 초기 상태와 의존 객체를 설정한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param reviews 리뷰 목록 또는 리뷰 데이터 접근 객체.
     */
    @Autowired
    public DailyReviewServiceImpl(DailyReviewMapper reviews) { this.reviews = reviews; }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 로그인 사용자 아이디 또는 null을 반환한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().getAuthentication, SecurityContextHolder.getContext, auth.isAuthenticated, auth.getName. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다.
     * @return 인증된 회원 아이디. 인증이 없거나 익명 사용자이면 null.
     */
    private String currentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken
                ? null : auth.getName();
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 로그인 여부를 확인하고 사용자 아이디를 반환한다.
     * @details 본문에서 호출하는 주요 처리: currentUser, failure. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @return 인증된 회원 아이디. 미인증 요청은 예외로 거부한다.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private String authenticatedUser() {
        String user = currentUser();
        if (user == null) throw failure(HttpStatus.UNAUTHORIZED, "로그인 후 리뷰를 작성해 주세요.");
        return user;
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 별점과 리뷰 본문을 검증하고 앞뒤 공백을 제거한다.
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
     * @brief 당일 끼니별 학식 리뷰: 변경 경합을 막기 위해 부모 행을 잠근다.
     * @details 본문에서 호출하는 주요 처리: reviews.lockUser, failure. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param userid 회원 식별 아이디.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private void lock(String userid) {
        // A stable parent row serializes register/modify/delete even when no review exists yet.
        if (reviews.lockUser(userid) == null)
            throw failure(HttpStatus.UNAUTHORIZED, "회원 정보를 확인할 수 없습니다. 다시 로그인해 주세요.");
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 대상 리뷰의 소유권과 관리자 허용 조건을 확인한다.
     * @details 본문에서 호출하는 주요 처리: reviews.read, failure, userid.equals, review.getUserid, SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().anyMatch, SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream, SecurityContextHolder.getContext().getAuthentication().getAuthorities, SecurityContextHolder.getContext().getAuthentication 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다.
     * @param reviewId 당일 끼니별 학식 리뷰 식별번호.
     * @param userid 회원 식별 아이디.
     * @param allowAdmin 관리자에게 다른 작성자의 데이터 접근을 허용할지 여부.
     * @return 존재와 소유권 검사를 통과한 리뷰. 대상이 없으면 404, 허용되지 않은 작성자이면 403 예외를 발생시킨다.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private DailyReviewVO owned(Long reviewId, String userid, boolean allowAdmin) {
        DailyReviewVO review = reviewId == null || reviewId <= 0 ? null : reviews.read(reviewId);
        if (review == null) throw failure(HttpStatus.NOT_FOUND, "리뷰를 찾을 수 없습니다.");
        if (!userid.equals(review.getUserid()) && !(allowAdmin && SecurityContextHolder.getContext().getAuthentication().getAuthorities()
                .stream().anyMatch(role -> "ROLE_ADMIN".equals(role.getAuthority()))))
            throw failure(HttpStatus.FORBIDDEN, "본인이 작성한 리뷰만 변경할 수 있습니다.");
        return review;
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 리뷰 목록과 통계를 페이지 단위로 조회한다.
     * @details 읽기 전용 트랜잭션에서 실행한다. 본문에서 호출하는 주요 처리: reviews.today, result.setServeDate, result.setSummary, reviews.getSummary, Math.max, result.getSummary().getReviewCount, result.getSummary, Math.min 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param requestedPage 사용자가 요청한 페이지 번호(서비스에서 유효 범위로 보정).
     * @param mealTime 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조).
     * @return 조회 대상, 별점 집계, 보정한 페이지 번호 및 해당 페이지 리뷰 목록.
     */
    @Override
    @Transactional(readOnly = true)
    public DailyReviewPage getPage(int requestedPage, String mealTime) {
        // Capture one database day for the entire response, even across midnight.
        Date today = reviews.today();
        DailyReviewPage result = new DailyReviewPage();
        result.setServeDate(today);
        result.setSummary(reviews.getSummary(today, mealTime));
        int totalPages = (int) Math.max(1L, (result.getSummary().getReviewCount() + 9L) / 10L);
        int page = Math.max(1, Math.min(requestedPage, totalPages));
        result.setPage(page);
        result.setTotalPages(totalPages);
        result.setReviews(reviews.getList(today, (page - 1L) * 10L + 1, page * 10L, mealTime));
        String userid = currentUser();
        if (userid != null) result.setOwnReview(reviews.findOwn(today, userid, mealTime));
        return result;
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 끼니·별점·본문을 검사하여 해당 날짜·회원·끼니의 리뷰를 등록한다.
     * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: authenticatedUser, "BREAKFAST".equals, "LUNCH".equals, failure, validate, lock, reviews.today, reviews.findOwn 등. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param score 요청 별점(리뷰 서비스에서 1~5 검증).
     * @param text 입력 리뷰 본문.
     * @param mealTime 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조).
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Override
    @Transactional
    public void register(Integer score, String text, String mealTime) {
        String userid = authenticatedUser();
        if (!"BREAKFAST".equals(mealTime) && !"LUNCH".equals(mealTime))
            throw failure(HttpStatus.BAD_REQUEST, "조식 또는 중식을 선택해 주세요.");
        String content = validate(score, text);
        lock(userid);
        Date today = reviews.today();
        if (reviews.findOwn(today, userid, mealTime) != null)
            throw failure(HttpStatus.CONFLICT, "해당 끼니의 리뷰를 이미 작성했습니다. 내 리뷰를 수정해 주세요.");
        DailyReviewVO review = new DailyReviewVO();
        review.setServeDate(today);
        review.setMealTime(mealTime);
        review.setUserid(userid);
        review.setStarScore(score);
        review.setReviewText(content);
        try {
            if (reviews.insert(review) != 1)
                throw failure(HttpStatus.CONFLICT, "오늘 해당 끼니에 등록된 식단이 없습니다.");
        } catch (DuplicateKeyException e) {
            throw failure(HttpStatus.CONFLICT, "해당 끼니의 리뷰를 이미 작성했습니다. 내 리뷰를 수정해 주세요.");
        }
        // Daily averages are aggregated from this table on GET, never cached on tbl_menu.
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 작성자와 당일 조건을 확인하여 학식 리뷰를 수정한다.
     * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: authenticatedUser, validate, lock, owned, review.isEditable, failure, review.setStarScore, review.setReviewText 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param reviewId 당일 끼니별 학식 리뷰 식별번호.
     * @param score 요청 별점(리뷰 서비스에서 1~5 검증).
     * @param text 입력 리뷰 본문.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Override
    @Transactional
    public void modify(Long reviewId, Integer score, String text) {
        String userid = authenticatedUser();
        String content = validate(score, text);
        lock(userid);
        DailyReviewVO review = owned(reviewId, userid, false);
        if (!review.isEditable()) throw failure(HttpStatus.FORBIDDEN, "리뷰는 작성한 당일에만 수정할 수 있습니다.");
        review.setStarScore(score);
        review.setReviewText(content);
        if (reviews.update(review) != 1)
            throw failure(HttpStatus.FORBIDDEN, "리뷰 수정 가능 시간이 지났습니다.");
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 작성자 또는 관리자가 학식 리뷰를 삭제한다.
     * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: authenticatedUser, lock, owned, reviews.delete, review.getUserid, failure. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param reviewId 당일 끼니별 학식 리뷰 식별번호.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Override
    @Transactional
    public void remove(Long reviewId) {
        String userid = authenticatedUser();
        lock(userid);
        DailyReviewVO review = owned(reviewId, userid, true);
        if (reviews.delete(reviewId, review.getUserid()) != 1)
            throw failure(HttpStatus.CONFLICT, "리뷰가 이미 변경되었습니다.");
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: HTTP 상태를 포함하는 예외 객체를 생성한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param status 응답 HTTP 상태.
     * @param message 오류 설명.
     * @return 전달받은 HTTP 상태와 메시지를 보관하는 ResponseStatusException 객체. 이 메서드 자체는 객체를 반환한다.
     */
    private static ResponseStatusException failure(HttpStatus status, String message) {
        return new ResponseStatusException(status, message);
    }
}
