package org.zerock.controller;

import java.util.Collections;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.zerock.domain.MenuCategory;
import org.zerock.domain.MenuVO;
import org.zerock.service.MenuService;

import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 음식 카테고리 요청을 처리하는 컨트롤러
 * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 * @see org.zerock.service.MenuService
 */
@Controller
@Log4j
@AllArgsConstructor
public class CategoryController {

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief service: MenuService 처리 의존 객체.
	 */
	private MenuService service;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 카테고리: category에서 선언된 입력에 대한 처리 절차를 수행한다.
	 * @details Spring 요청 매핑: \@GetMapping("/category") . 본문에서 호출하는 주요 처리: model.addAttribute, MenuCategory.values, Collections.emptyList, MenuCategory.fromType, response.setStatus, category.getType, category.getLabel, service.getListByCategory(category, q) 등.
	 * @param type 요청 유형 또는 검색 조건 코드.
	 * @param q 선택 검색어. 현재 카테고리 안에서 메뉴명 부분일치(대소문자 무시)로 거른다. 비어 있으면 전체 목록.
	 * @param model JSP 렌더링에 전달할 모델.
	 * @param response 현재 HTTP 응답.
	 * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
	 */
	@GetMapping("/category")
	public String category(@RequestParam(value = "type", required = false) String type,
			@RequestParam(value = "q", required = false) String q,
			Model model, HttpServletResponse response) {
		model.addAttribute("categories", MenuCategory.values());
		model.addAttribute("menuList", Collections.emptyList());
		model.addAttribute("menuCount", 0);
		model.addAttribute("selectedCategory", "");

		MenuCategory category;
		try {
			category = MenuCategory.fromType(type);
		} catch (IllegalArgumentException e) {
			response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
			model.addAttribute("errorMessage", "올바른 음식 카테고리를 선택해 주세요.");
			return "category";
		}

		model.addAttribute("selectedCategory", category.getType());
		model.addAttribute("keyword", q == null ? "" : q.trim());
		model.addAttribute("categoryLabel", category.getLabel());
		try {
			List<MenuVO> menuList = service.getListByCategory(category.name(), q);
			model.addAttribute("menuList", menuList);
			// Count the displayed snapshot to avoid a second, potentially inconsistent query.
			model.addAttribute("menuCount", menuList.size());
		} catch (RuntimeException e) {
			log.error("Failed to load menu category " + category.name(), e);
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			model.addAttribute("errorMessage", "음식 목록을 불러오지 못했습니다. 잠시 후 다시 시도해 주세요.");
		}
		return "category";
	}
}
