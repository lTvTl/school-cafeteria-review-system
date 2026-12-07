package org.zerock.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import lombok.extern.log4j.Log4j;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 로그인·로그아웃 및 접근 거부 화면 요청을 처리하는 컨트롤러
 * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.
 */
@Controller
@Log4j
public class CommonController {

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 로그인·로그아웃 및 접근 거부 화면: 접근 거부 정보를 오류 모델에 전달한다.
	 * @details Spring 요청 매핑: \@GetMapping("/accessError") . 본문에서 호출하는 주요 처리: model.addAttribute.
	 * @param auth 회원 권한 코드.
	 * @param model JSP 렌더링에 전달할 모델.
	 */
	@GetMapping("/accessError")
	public void accessDenied(Authentication auth, Model model) {

		log.info("access Denied : " + auth);

		model.addAttribute("msg", "Access Denied");
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 로그인·로그아웃 및 접근 거부 화면: 로그인 실패·로그아웃 안내 메시지를 구성한다.
	 * @details Spring 요청 매핑: \@GetMapping("/customLogin") . 본문에서 호출하는 주요 처리: model.addAttribute. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param error error 처리 데이터(String).
	 * @param logout logout 처리 데이터(String).
	 * @param model JSP 렌더링에 전달할 모델.
	 */
	@GetMapping("/customLogin")
	public void loginInput(String error, String logout, Model model) {

		log.info("error: " + error);
		log.info("logout: " + logout);

		if (error != null) {
			model.addAttribute("error", "Login Error Check Your Account");
		}

		if (logout != null) {
			model.addAttribute("logout", "Logout!!");
		}
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 로그인·로그아웃 및 접근 거부 화면: 로그아웃 확인 화면을 연결한다.
	 * @details Spring 요청 매핑: \@GetMapping("/customLogout") .
	 */
	@GetMapping("/customLogout")
	public void logoutGET() {

		log.info("custom logout");
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 로그인·로그아웃 및 접근 거부 화면: 로그아웃 POST 처리 지점을 제공한다.
	 * @details Spring 요청 매핑: \@PostMapping("/customLogout") .
	 */
	@PostMapping("/customLogout")
	public void logoutPost() {

		log.info("post custom logout");
	}

}
