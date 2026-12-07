package org.zerock.controller;

import java.util.List;
import org.zerock.domain.PreferredMenuVO;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.zerock.domain.MenuCategory;
import org.zerock.mapper.PreferredMenuMapper;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 관리자 선호 메뉴 조회 요청을 처리하는 컨트롤러
 * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.
 * @see org.zerock.mapper.PreferredMenuMapper
 */
@Controller
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class PreferredMenuController {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief mapper: PreferredMenuMapper 처리 의존 객체.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final PreferredMenuMapper mapper;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 관리자 선호 메뉴 조회 객체의 초기 상태와 의존 객체를 설정한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param mapper PreferredMenuMapper 처리 의존 객체.
     */
    public PreferredMenuController(PreferredMenuMapper mapper) { this.mapper = mapper; }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 관리자 선호 메뉴 조회: 조건에 맞는 목록을 조회한다.
     * @details Spring 요청 매핑: \@GetMapping("/admin/preferred-menus") . 본문에서 호출하는 주요 처리: "name".equals, "bookmarks".equals, mapper.list, category.name, matches.isEmpty, matches.size, Math.max, Math.min 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param category 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC).
     * @param band 평점 구간 필터.
     * @param sort 정렬 기준(recent, name, bookmarks).
     * @param size 한 페이지 표시 개수.
     * @param page 요청 또는 응답 페이지 번호.
     * @param model JSP 렌더링에 전달할 모델.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     */
    @GetMapping("/admin/preferred-menus")
    public String list(@RequestParam(value="category", required=false) MenuCategory category,
                       @RequestParam(value="band", required=false) Integer band,
                       @RequestParam(value="sort", defaultValue="recent") String sort,
                       @RequestParam(value="size", defaultValue="10") int size,
                       @RequestParam(value="page", defaultValue="1") int page, Model model) {
        if (!"name".equals(sort) && !"bookmarks".equals(sort)) sort = "recent";
        if (size != 20 && size != 50) size = 10;
        List<PreferredMenuVO> matches = mapper.list(category == null ? null : category.name(), band, sort);
        int pages = matches.isEmpty() ? 1 : 1 + (matches.size() - 1) / size;
        page = Math.max(1, Math.min(page, pages));
        int start = (page - 1) * size;
        model.addAttribute("menus", matches.subList(start, start + Math.min(size, matches.size() - start)));
        model.addAttribute("page", page);
        model.addAttribute("pages", pages);
        model.addAttribute("size", size);
        model.addAttribute("total", matches.size());
        model.addAttribute("categories", MenuCategory.values());
        model.addAttribute("category", category);
        model.addAttribute("band", band);
        model.addAttribute("sort", sort);
        return "admin-preferred-menus";
    }
}
