package org.zerock.controller;

import java.time.LocalDate;
import java.time.ZoneId;
import java.sql.Date;
import org.zerock.service.SchoolMenuWeek;
import java.util.Arrays;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;
import org.zerock.domain.PendingMenuVO;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.zerock.domain.MenuCategory;
import org.zerock.mapper.AdminMenuCategoryMapper;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 수집 메뉴 카테고리 확정 요청을 처리하는 컨트롤러
 * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.
 * @see org.zerock.mapper.AdminMenuCategoryMapper
 * @see org.zerock.service.SchoolMenuWeek
 */
@Controller
@RequestMapping("/admin/menu-categories")
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class AdminMenuCategoryController {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief OPTIONS: 관리자가 확정할 수 있는 카테고리 목록.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private static final List<MenuCategory> OPTIONS = Arrays.asList(
            MenuCategory.SIDE, MenuCategory.DESSERT, MenuCategory.DRINK, MenuCategory.ETC);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief mapper: AdminMenuCategoryMapper 처리 의존 객체.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final AdminMenuCategoryMapper mapper;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief schoolMenuWeek: schoolMenuWeek 처리 데이터(SchoolMenuWeek).
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final SchoolMenuWeek schoolMenuWeek;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 수집 메뉴 카테고리 확정 객체의 초기 상태와 의존 객체를 설정한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param mapper AdminMenuCategoryMapper 처리 의존 객체.
     * @param schoolMenuWeek schoolMenuWeek 처리 데이터(SchoolMenuWeek).
     */
    public AdminMenuCategoryController(AdminMenuCategoryMapper mapper, SchoolMenuWeek schoolMenuWeek) {
        this.mapper = mapper;
        this.schoolMenuWeek = schoolMenuWeek;
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 수집 메뉴 카테고리 확정: 조건에 맞는 목록을 조회한다.
     * @details Spring 요청 매핑: \@GetMapping . 본문에서 호출하는 주요 처리: LocalDate.now, ZoneId.of, SchoolMenuWeek.targetMonday, schoolMenuWeek.refresh, model.addAttribute, monday.isAfter, monday.plusDays, mapper.pending(Date.valueOf(monday)).stream().collect 등.
     * @param model JSP 렌더링에 전달할 모델.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     */
    @GetMapping
    public String list(Model model) {
        LocalDate today = LocalDate.now(ZoneId.of("Asia/Seoul"));
        LocalDate monday = SchoolMenuWeek.targetMonday(today);
        schoolMenuWeek.refresh(today);
        model.addAttribute("weekTitle", monday.isAfter(today) ? "다음 주" : "이번 주");
        model.addAttribute("period", monday + " ~ " + monday.plusDays(4));
        model.addAttribute("days", mapper.pending(Date.valueOf(monday)).stream().collect(Collectors.groupingBy(
                PendingMenuVO::getFirstDay, LinkedHashMap::new, Collectors.toList())));
        model.addAttribute("options", OPTIONS);
        return "admin-menu-categories";
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 수집 메뉴 카테고리 확정: 수집 메뉴의 카테고리를 확정한다.
     * @details Spring 요청 매핑: \@PostMapping("/{menuId}") . 본문에서 호출하는 주요 처리: OPTIONS.contains, mapper.confirm, category.name, Date.valueOf, SchoolMenuWeek.targetMonday, LocalDate.now, ZoneId.of, category.getLabel 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @param category 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC).
     * @param redirect 리다이렉트 속성 전달 객체.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     */
    @PostMapping("/{menuId}")
    public String confirm(@PathVariable("menuId") long menuId,
            @RequestParam("category") MenuCategory category, RedirectAttributes redirect) {
        String message;
        if (!OPTIONS.contains(category)) {
            message = "선택할 수 없는 카테고리입니다.";
        } else if (mapper.confirm(menuId, category.name(), Date.valueOf(SchoolMenuWeek.targetMonday(LocalDate.now(ZoneId.of("Asia/Seoul"))))) == 1) {
            message = category.getLabel() + "로 확정했습니다.";
        } else {
            message = "이미 처리됐거나 현재 분류 대상이 아닙니다.";
        }
        redirect.addFlashAttribute("categoryMessage", message);
        return "redirect:/admin/menu-categories";
    }
}
