package org.zerock.controller;

import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.zerock.service.ActualMenuService;

@RestController
@RequestMapping("/admin/actual-menu")
public class ActualMenuController {
    private final ActualMenuService menus;

    public ActualMenuController(ActualMenuService menus) {
        this.menus = menus;
    }

    @GetMapping(value="/search", produces="application/json")
    public List<Map<String,Object>> search(@RequestParam("q") String query) {
        return menus.search(query);
    }

    @PostMapping("/{dietId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void update(@PathVariable("dietId") long dietId, @RequestParam("expected") long expected,
            @RequestParam("name") String name, @RequestParam(value="selected", required=false) Long selected) {
        menus.replace(dietId, expected, name, selected);
    }
}
