package org.zerock.security;

import org.springframework.security.crypto.password.PasswordEncoder;

import lombok.extern.log4j.Log4j;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 원문 비밀번호 인코더 기능을 담당하는 클래스
 * @details 패키지 org.zerock.security. 운영 소스에 선언되어 있다. 구현 인터페이스: PasswordEncoder.
 */
@Log4j
public class CustomNoOpPasswordEncoder implements PasswordEncoder {

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 원문 비밀번호 인코더: 입력 원문 비밀번호를 문자열로 반환한다.
	 * @details 본문에서 호출하는 주요 처리: rawPassword.toString.
	 * @param rawPassword 검증할 원문 비밀번호.
	 * @return encode 처리 데이터(String) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
	 */
	public String encode(CharSequence rawPassword) {

		log.warn("before encode :" + rawPassword);

		return rawPassword.toString();
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 원문 비밀번호 인코더: 원문과 저장된 비밀번호의 일치 여부를 비교한다.
	 * @details 본문에서 호출하는 주요 처리: rawPassword.toString().equals, rawPassword.toString.
	 * @param rawPassword 검증할 원문 비밀번호.
	 * @param encodedPassword 저장된 비교 대상 비밀번호.
	 * @return 본문의 비교·검사 조건을 만족하면 true, 만족하지 않으면 false.
	 */
	public boolean matches(CharSequence rawPassword, String encodedPassword) {

		log.warn("matches: " + rawPassword + ":" + encodedPassword);

		return rawPassword.toString().equals(encodedPassword);
	}

}
