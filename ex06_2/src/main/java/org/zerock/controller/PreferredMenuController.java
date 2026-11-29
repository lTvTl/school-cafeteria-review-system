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

@Controller
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class PreferredMenuController {
    private final PreferredMenuMapper mapper;

    public PreferredMenuController(PreferredMenuMapper mapper) { this.mapper = mapper; }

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
