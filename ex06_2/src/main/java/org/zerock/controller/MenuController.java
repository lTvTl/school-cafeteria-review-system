package org.zerock.controller;

import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.zerock.domain.*;
import org.zerock.service.MenuReviewService;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 음식 메뉴 조회 요청을 처리하는 컨트롤러
 * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.
 * @see org.zerock.service.MenuReviewService
 */
@Controller
@RequestMapping("/menu")
public class MenuController {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief service: MenuReviewService 처리 의존 객체.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final MenuReviewService service;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식 메뉴 조회 객체의 초기 상태와 의존 객체를 설정한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param service MenuReviewService 처리 의존 객체.
     */
    @Autowired
    public MenuController(MenuReviewService service) { this.service = service; }

    // A protected GET lets Spring Security save the destination before showing login.
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식 메뉴 조회: 메뉴 리뷰 쓰기 경로를 팝업으로 연결한다.
     * @details Spring 요청 매핑: \@GetMapping("/{menuId}/write") . 메서드 인가 조건: "isAuthenticated()". 본문에서 호출하는 주요 처리: service.getSummary.
     * @param menuId 음식 메뉴 식별번호.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     */
    @GetMapping("/{menuId}/write")
    @PreAuthorize("isAuthenticated()")
    public String write(@PathVariable("menuId") Long menuId) {
        service.getSummary(menuId);
        return "redirect:/menu/" + menuId;
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식 메뉴 조회: 메뉴 팝업에 메뉴·리뷰·통계를 전달한다.
     * @details Spring 요청 매핑: \@GetMapping("/{menuId}") . 본문에서 호출하는 주요 처리: response.setHeader, service.getPage, model.addAttribute, result.getMenu, result.getSummary, MenuCategory.fromCode(result.getMenu().getCategory()).getLabel, MenuCategory.fromCode, result.getMenu().getCategory.
     * @param menuId 음식 메뉴 식별번호.
     * @param page 요청 또는 응답 페이지 번호.
     * @param model JSP 렌더링에 전달할 모델.
     * @param response 현재 HTTP 응답.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     */
    @GetMapping("/{menuId}")
    public String popup(@PathVariable("menuId") Long menuId,
            @RequestParam(value = "page", defaultValue = "1") int page,
            Model model, HttpServletResponse response) {
        response.setHeader("Cache-Control", "no-store");
        MenuReviewPage result = service.getPage(menuId, page);
        model.addAttribute("reviewPage", result);
        model.addAttribute("menu", result.getMenu());
        model.addAttribute("summary", result.getSummary());
        model.addAttribute("categoryLabel", MenuCategory.fromCode(result.getMenu().getCategory()).getLabel());
        return "menu/popup";
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식 메뉴 조회: 메뉴 리뷰 요약 응답을 생성한다.
     * @details Spring 요청 매핑: \@GetMapping(value = "/{menuId}/summary", produces = "application/json") . 본문에서 호출하는 주요 처리: response.setHeader, service.getSummary.
     * @param menuId 음식 메뉴 식별번호.
     * @param response 현재 HTTP 응답.
     * @return 별점 집계 결과 결과. 구체적인 반환식은 메서드 상세에 기록한다.
     */
    @GetMapping(value = "/{menuId}/summary", produces = "application/json")
    @ResponseBody
    public MenuReviewSummary summary(@PathVariable("menuId") Long menuId, HttpServletResponse response) {
        response.setHeader("Cache-Control", "no-store");
        return service.getSummary(menuId);
    }
}
