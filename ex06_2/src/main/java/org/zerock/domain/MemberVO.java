package org.zerock.domain;

import java.util.Date;
import java.util.List;

import lombok.Data;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 회원가입·학생 메일 인증·회원 정보 데이터를 전달하는 객체
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 */
@Data
public class MemberVO {

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief userid: 회원 식별 아이디.
	 */
	private String userid;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief userpw: 회원 비밀번호 입력 또는 인코딩 값(문서에 값은 노출하지 않음).
	 */
	private String userpw;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief userName: 회원 표시 이름.
	 */
	private String userName;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief enabled: 계정 활성 상태.
	 */
	private boolean enabled;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief regDate: 등록 시각.
	 */
	private Date regDate;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief updateDate: 수정 시각.
	 */
	private Date updateDate;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief authList: 회원 권한 목록.
	 */
	private List<AuthVO> authList;

}
