package org.zerock.security.domain;

import java.util.Collection;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.zerock.domain.MemberVO;

import lombok.Getter;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 회원 정보를 포함하는 인증 사용자 기능을 담당하는 클래스
 * @details 패키지 org.zerock.security.domain. 운영 소스에 선언되어 있다. 상위 타입 User. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 * @see org.zerock.domain.MemberVO
 */
@Getter
public class CustomUser extends User {

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief serialVersionUID: 인증 사용자 직렬화 호환 식별값.
	 * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief member: member 처리 데이터(MemberVO).
	 */
	private MemberVO member;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원 정보를 포함하는 인증 사용자 객체의 초기 상태와 의존 객체를 설정한다.
	 * @details 본문에서 호출하는 주요 처리: super.
	 * @param username 인증 사용자 이름.
	 * @param password 인증용 비밀번호(문서에 값은 노출하지 않음).
	 * @param authorities 인증 사용자 권한 목록.
	 */
	public CustomUser(String username, String password, Collection<? extends GrantedAuthority> authorities) {
		super(username, password, authorities);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원 정보를 포함하는 인증 사용자 객체의 초기 상태와 의존 객체를 설정한다.
	 * @details 본문에서 호출하는 주요 처리: super, vo.getUserid, vo.getUserpw, vo.getAuthList().stream().map((auth)->new SimpleGrantedAuthority(auth.getAuth())).collect, vo.getAuthList().stream().map, vo.getAuthList().stream, vo.getAuthList, auth.getAuth 등.
	 * @param vo vo 처리 데이터(MemberVO).
	 */
	public CustomUser(MemberVO vo) {

		super(vo.getUserid(), vo.getUserpw(), vo.getAuthList().stream()
				.map(auth -> new SimpleGrantedAuthority(auth.getAuth())).collect(Collectors.toList()));

		this.member = vo;
	}
}
