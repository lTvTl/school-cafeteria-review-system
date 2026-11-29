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

@Controller
@RequestMapping("/admin/menu-categories")
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class AdminMenuCategoryController {
    private static final List<MenuCategory> OPTIONS = Arrays.asList(
            MenuCategory.SIDE, MenuCategory.DESSERT, MenuCategory.DRINK, MenuCategory.ETC);
    private final AdminMenuCategoryMapper mapper;

    private final SchoolMenuWeek schoolMenuWeek;

    public AdminMenuCategoryController(AdminMenuCategoryMapper mapper, SchoolMenuWeek schoolMenuWeek) {
        this.mapper = mapper;
        this.schoolMenuWeek = schoolMenuWeek;
    }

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
