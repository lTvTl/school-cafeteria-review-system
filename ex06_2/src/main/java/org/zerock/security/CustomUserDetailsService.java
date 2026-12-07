package org.zerock.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.zerock.domain.MemberVO;
import org.zerock.mapper.MemberMapper;
import org.zerock.security.domain.CustomUser;

import lombok.Setter;
import lombok.extern.log4j.Log4j;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief DB 기반 인증 사용자 조회 처리를 담당하는 서비스
 * @details 패키지 org.zerock.security. 운영 소스에 선언되어 있다. 구현 인터페이스: UserDetailsService.
 * @see org.zerock.mapper.MemberMapper
 */
@Log4j
public class CustomUserDetailsService implements UserDetailsService {

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief memberMapper: MemberMapper 처리 의존 객체.
	 */
	@Setter(onMethod_ = { @Autowired })
	private MemberMapper memberMapper;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief DB 기반 인증 사용자 조회: 아이디로 회원과 권한을 읽어 인증 객체로 변환한다.
	 * @details 본문에서 호출하는 주요 처리: memberMapper.read.
	 * @param userName 회원 표시 이름.
	 * @return loadUserByUsername 처리 데이터(UserDetails) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
	 * @throws UsernameNotFoundException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
	 */
	@Override
	public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {

		log.warn("Load User By UserName : " + userName);

		// userName means userid
		MemberVO vo = memberMapper.read(userName);

		log.warn("queried by member mapper: " + vo);

		return vo == null ? null : new CustomUser(vo);
	} 

}
