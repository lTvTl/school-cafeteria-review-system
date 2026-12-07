package org.zerock.controller;

import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.zerock.service.ActualMenuService;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 실제 제공 메뉴 보정 요청을 처리하는 컨트롤러
 * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.
 * @see org.zerock.service.ActualMenuService
 */
@RestController
@RequestMapping("/admin/actual-menu")
public class ActualMenuController {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief menus: 메뉴 데이터 접근 또는 처리 의존 객체.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final ActualMenuService menus;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 실제 제공 메뉴 보정 객체의 초기 상태와 의존 객체를 설정한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param menus 메뉴 데이터 접근 또는 처리 의존 객체.
     */
    public ActualMenuController(ActualMenuService menus) {
        this.menus = menus;
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 실제 제공 메뉴 보정: 이름으로 메뉴 후보를 검색한다.
     * @details Spring 요청 매핑: \@GetMapping(value = "/search", produces = "application/json") . 본문에서 호출하는 주요 처리: menus.search.
     * @param query 메뉴 검색어.
     * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
     */
    @GetMapping(value="/search", produces="application/json")
    public List<Map<String,Object>> search(@RequestParam("q") String query) {
        return menus.search(query);
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 실제 제공 메뉴 보정: 데이터를 갱신한다.
     * @details Spring 요청 매핑: \@PostMapping("/{dietId}") . 본문에서 호출하는 주요 처리: menus.replace.
     * @param dietId 식단 행 식별번호.
     * @param expected 클라이언트가 알고 있는 현재 메뉴 번호(경합 검사).
     * @param name 사용자가 입력하거나 선택한 실제 제공 메뉴 이름.
     * @param selected 선택한 기존 메뉴 번호(null이면 이름으로 조회·생성).
     */
    @PostMapping("/{dietId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void update(@PathVariable("dietId") long dietId, @RequestParam("expected") long expected,
            @RequestParam("name") String name, @RequestParam(value="selected", required=false) Long selected) {
        menus.replace(dietId, expected, name, selected);
    }
}
