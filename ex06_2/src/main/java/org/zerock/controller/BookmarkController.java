package org.zerock.controller;

import java.util.Collections;
import java.util.Map;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.zerock.domain.BookmarkStatus;
import org.zerock.service.BookmarkService;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 메뉴 북마크 요청을 처리하는 컨트롤러
 * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.
 * @see org.zerock.service.BookmarkService
 */
@RestController
@RequestMapping("/menu/{menuId}/bookmark")
public class BookmarkController {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief log: 처리 로그 기록기.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private static final Logger log = Logger.getLogger(BookmarkController.class);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief service: BookmarkService 처리 의존 객체.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final BookmarkService service;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크 객체의 초기 상태와 의존 객체를 설정한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param service BookmarkService 처리 의존 객체.
     */
    @Autowired
    public BookmarkController(BookmarkService service) { this.service = service; }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: add에서 데이터를 추가한다.
     * @details Spring 요청 매핑: \@PostMapping(value = "/add", produces = MediaType.APPLICATION_JSON_VALUE) . 본문에서 호출하는 주요 처리: service.add.
     * @param menuId 음식 메뉴 식별번호.
     * @return 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
     */
    @PostMapping(value = "/add", produces = MediaType.APPLICATION_JSON_VALUE)
    public BookmarkStatus add(@PathVariable("menuId") Long menuId) { return service.add(menuId); }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: 대상 데이터를 삭제한다.
     * @details Spring 요청 매핑: \@PostMapping(value = "/remove", produces = MediaType.APPLICATION_JSON_VALUE) . 본문에서 호출하는 주요 처리: service.remove.
     * @param menuId 음식 메뉴 식별번호.
     * @return 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
     */
    @PostMapping(value = "/remove", produces = MediaType.APPLICATION_JSON_VALUE)
    public BookmarkStatus remove(@PathVariable("menuId") Long menuId) { return service.remove(menuId); }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: 거부된 북마크 요청을 HTTP 오류 응답으로 변환한다.
     * @details 본문에서 호출하는 주요 처리: ResponseEntity.status(e.getStatus()).body, ResponseEntity.status, e.getStatus, Collections.singletonMap, e.getReason.
     * @param e e 처리 데이터(ResponseStatusException).
     * @return 처리 상태 코드와 응답 본문을 함께 담는 HTTP 응답.
     */
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, String>> rejected(ResponseStatusException e) {
        return ResponseEntity.status(e.getStatus()).body(Collections.singletonMap("message", e.getReason()));
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: 북마크 처리 실패를 서버 오류 응답으로 변환한다.
     * @details 본문에서 호출하는 주요 처리: ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body, ResponseEntity.status, Collections.singletonMap.
     * @param e e 처리 데이터(DataAccessException).
     * @return 처리 상태 코드와 응답 본문을 함께 담는 HTTP 응답.
     */
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<Map<String, String>> failed(DataAccessException e) {
        log.error("Bookmark persistence failed", e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Collections.singletonMap("message", "북마크를 변경하지 못했습니다. 잠시 후 다시 시도해 주세요."));
    }
}
