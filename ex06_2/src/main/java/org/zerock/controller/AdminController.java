package org.zerock.controller;

import java.util.LinkedHashMap;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.zerock.listener.SessionListener;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 관리자 서버 상태 요청을 처리하는 컨트롤러
 * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.
 */
@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class AdminController {
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 관리자 서버 상태: 서버 상태를 관리자 화면 모델에 전달한다.
	 * @details Spring 요청 매핑: \@GetMapping({"", "/server"}) . 본문에서 호출하는 주요 처리: model.addAllAttributes, status.
	 * @param request 현재 HTTP 요청.
	 * @param response 현재 HTTP 응답.
	 * @param model JSP 렌더링에 전달할 모델.
	 * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
	 */
	@GetMapping({"", "/server"})
	public String admin(HttpServletRequest request, HttpServletResponse response, Model model) {
		model.addAllAttributes(status(request, response));
		return "admin";
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief JVM 메모리 사용률과 활성 세션 수로 관리자 상태 응답을 만든다.
	 * @details Spring 요청 매핑: \@GetMapping("/status") . 본문에서 호출하는 주요 처리: response.setHeader, request.getSession, Runtime.getRuntime, runtime.totalMemory, runtime.freeMemory, runtime.maxMemory, status.put, SessionListener.getActiveUserCnt 등.
	 * @param request 현재 HTTP 요청.
	 * @param response 현재 HTTP 응답.
	 * @return serverStatus(NORMAL/BUSY), memoryUsage(퍼센트), activeUserCnt(활성 세션 수)를 담은 맵.
	 */
	@GetMapping("/status")
	@ResponseBody
	public Map<String, Object> status(HttpServletRequest request, HttpServletResponse response) {
		response.setHeader("Cache-Control", "no-store");
		request.getSession();
		Runtime runtime = Runtime.getRuntime();
		double memoryUsage = 100.0 * (runtime.totalMemory() - runtime.freeMemory()) / runtime.maxMemory();
		Map<String, Object> status = new LinkedHashMap<>();
		status.put("serverStatus", memoryUsage >= 90.0 ? "BUSY" : "NORMAL");
		status.put("memoryUsage", memoryUsage);
		status.put("activeUserCnt", SessionListener.getActiveUserCnt(request.getServletContext()));
		return status;
	}
}
