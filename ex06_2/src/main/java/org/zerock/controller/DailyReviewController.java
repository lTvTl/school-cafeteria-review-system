package org.zerock.controller;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.zerock.service.DailyReviewService;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 당일 끼니별 학식 리뷰 요청을 처리하는 컨트롤러
 * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.
 * @see org.zerock.service.DailyReviewService
 */
@Controller
@RequestMapping("/daily-reviews")
public class DailyReviewController {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief log: 처리 로그 기록기.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private static final Logger log = Logger.getLogger(DailyReviewController.class);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief service: DailyReviewService 처리 의존 객체.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final DailyReviewService service;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰 객체의 초기 상태와 의존 객체를 설정한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param service DailyReviewService 처리 의존 객체.
     */
    @Autowired
    public DailyReviewController(DailyReviewService service) { this.service = service; }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 조건에 맞는 목록을 조회한다.
     * @details Spring 요청 매핑: \@GetMapping . 본문에서 호출하는 주요 처리: redirect.addAttribute, Math.max.
     * @param page 요청 또는 응답 페이지 번호.
     * @param redirect 리다이렉트 속성 전달 객체.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     */
    @GetMapping
    public String list(@RequestParam(value = "page", defaultValue = "1") int page, RedirectAttributes redirect) {
        redirect.addAttribute("reviewPage", Math.max(1, page));
        return "redirect:/main#daily-reviews";
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 데이터를 등록한다.
     * @details Spring 요청 매핑: \@PostMapping . 메서드 인가 조건: "isAuthenticated() and @userManagementService.canWrite(authentication.name, \'REVIEW\')". 본문에서 호출하는 주요 처리: flash.addAttribute, change, service.register, score.
     * @param mealTime 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조).
     * @param score 요청 별점(리뷰 서비스에서 1~5 검증).
     * @param text 입력 리뷰 본문.
     * @param flash 리다이렉트 일회성 메시지 전달 객체.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @PreAuthorize("isAuthenticated() and @userManagementService.canWrite(authentication.name, 'REVIEW')")
    @PostMapping
    public String register(@RequestParam("mealTime") String mealTime, @RequestParam(value = "starScore", required = false) String score,
            @RequestParam(value = "reviewText", required = false) String text, RedirectAttributes flash) {
        flash.addAttribute("reviewMeal", mealTime);
        return change(flash, () -> service.register(score(score), text, mealTime));
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 데이터를 수정한다.
     * @details Spring 요청 매핑: \@PostMapping("/{reviewId}/modify") . 본문에서 호출하는 주요 처리: flash.addAttribute, change, service.modify, score. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param reviewId 당일 끼니별 학식 리뷰 식별번호.
     * @param mealTime 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조).
     * @param score 요청 별점(리뷰 서비스에서 1~5 검증).
     * @param text 입력 리뷰 본문.
     * @param flash 리다이렉트 일회성 메시지 전달 객체.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @PostMapping("/{reviewId}/modify")
    public String modify(@PathVariable("reviewId") Long reviewId, @RequestParam(value="mealTime", required=false) String mealTime,
            @RequestParam(value = "starScore", required = false) String score,
            @RequestParam(value = "reviewText", required = false) String text, RedirectAttributes flash) {
        if (mealTime != null) flash.addAttribute("reviewMeal", mealTime);
        return change(flash, () -> service.modify(reviewId, score(score), text));
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 대상 데이터를 삭제한다.
     * @details Spring 요청 매핑: \@PostMapping("/{reviewId}/remove") . 본문에서 호출하는 주요 처리: flash.addAttribute, change, service.remove. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param reviewId 당일 끼니별 학식 리뷰 식별번호.
     * @param mealTime 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조).
     * @param flash 리다이렉트 일회성 메시지 전달 객체.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     */
    @PostMapping("/{reviewId}/remove")
    public String remove(@PathVariable("reviewId") Long reviewId, @RequestParam(value="mealTime", required=false) String mealTime, RedirectAttributes flash) {
        if (mealTime != null) flash.addAttribute("reviewMeal", mealTime);
        return change(flash, () -> service.remove(reviewId));
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 전달된 변경 요청을 처리한다.
     * @details 본문에서 호출하는 주요 처리: mutation.run, flash.addFlashAttribute, e.getStatus, e.getReason. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param flash 리다이렉트 일회성 메시지 전달 객체.
     * @param mutation 실행할 변경 작업.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     */
    private String change(RedirectAttributes flash, Runnable mutation) {
        try {
            mutation.run();
            flash.addFlashAttribute("dailySuccessMessage", "오늘의 학식 리뷰 변경사항이 저장되었습니다.");
        } catch (ResponseStatusException e) {
            if (e.getStatus() != HttpStatus.BAD_REQUEST && e.getStatus() != HttpStatus.CONFLICT) throw e;
            flash.addFlashAttribute("dailyErrorMessage", e.getReason());
        } catch (DataAccessException e) {
            log.error("Daily review persistence failed", e);
            flash.addFlashAttribute("dailyErrorMessage", "리뷰를 저장하지 못했습니다. 잠시 후 다시 시도해 주세요.");
        }
        return "redirect:/main#daily-reviews";
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 문자열 별점을 정수로 변환한다.
     * @details 본문에서 호출하는 주요 처리: Integer.valueOf.
     * @param value value 처리 데이터(String).
     * @return 요청 별점(리뷰 서비스에서 1~5 검증) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private Integer score(String value) {
        try { return Integer.valueOf(value); }
        catch (NumberFormatException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "별점은 1~5점 중 선택해 주세요.");
        }
    }
}
