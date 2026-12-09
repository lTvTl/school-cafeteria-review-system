package org.zerock.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zerock.domain.AuthVO;
import org.zerock.domain.MemberVO;
import org.zerock.mapper.MemberMapper;

import lombok.Setter;
import lombok.extern.log4j.Log4j;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 회원가입·학생 메일 인증·회원 정보 처리를 담당하는 서비스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다. 구현 인터페이스: MemberService.
 * @see org.zerock.mapper.MemberMapper
 */
@Log4j
@Service
public class MemberServiceImpl implements MemberService {

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief memberMapper: MemberMapper 처리 의존 객체.
	 */
	@Setter(onMethod_ = @Autowired)
	private MemberMapper memberMapper;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief pwencoder: pwencoder 처리 데이터(PasswordEncoder).
	 */
	@Setter(onMethod_ = @Autowired(required = false))
	private PasswordEncoder pwencoder = new BCryptPasswordEncoder();

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief mailSender: mailSender 처리 데이터(JavaMailSender).
	 */
	@Setter(onMethod_ = @Autowired(required = false))
	private JavaMailSender mailSender;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 회원 아이디 중복 여부를 조회한다.
	 * @details 본문에서 호출하는 주요 처리: memberMapper.checkId.
	 * @param userid 회원 식별 아이디.
	 * @return 해당 아이디의 DB 건수가 양수이면 true, 아니면 false.
	 */
	@Override
	public boolean isIdDuplicate(String userid) {
		return memberMapper.checkId(userid) > 0;
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 비밀번호를 인코딩하고 회원과 ROLE_USER 권한을 한 트랜잭션으로 등록한다.
	 * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: member.getUserid, pwencoder.encode, member.getUserpw, member.setUserpw, memberMapper.insertMember, auth.setUserid, auth.setAuth, memberMapper.insertAuth.
	 * @param member member 처리 데이터(MemberVO).
	 */
	@Transactional
	@Override
	public void register(MemberVO member) {
		log.info("회원가입 요청 처리: " + member.getUserid());

		// 1. 비밀번호 BCrypt 암호화
		String encodedPw = pwencoder.encode(member.getUserpw());
		member.setUserpw(encodedPw);

		// 2. tbl_member 테이블에 회원 저장 (userid, userpw, userName)
		memberMapper.insertMember(member);

		// 3. tbl_member_auth 테이블에 기본 권한(ROLE_USER) 부여
		AuthVO auth = new AuthVO();
		auth.setUserid(member.getUserid());
		auth.setAuth("ROLE_USER");
		memberMapper.insertAuth(auth);

		// TODO: [추후 확장] 특정 조건이나 관리자 승인 등에 따라 추가 권한을 부여하려면 아래에 작성
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 6자리 인증번호를 생성하여 학교 메일로 전송한다.
	 * @details 본문에서 호출하는 주요 처리: String.valueOf, ((JavaMailSenderImpl)mailSender).getUsername, fromUser.isEmpty, message.setFrom, message.setTo, message.setSubject, message.setText, mailSender.send. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param schoolEmail 학생 인증 메일 수신 주소.
	 * @return 메일로 발송한 6자리 인증번호 문자열. 컨트롤러가 세션에 저장한다.
	 * @throws IllegalStateException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
	 */
	@Override
	public String sendSchoolEmailCode(String schoolEmail) {
		// 1. 6자리 난수 인증코드 생성 (100000 ~ 999999)
		int randomNum = new java.util.Random().nextInt(900000) + 100000;
		String code = String.valueOf(randomNum);

		// 인증번호는 로그에 남기지 않고, 이메일은 마스킹한다.
		log.info("[학교 웹메일 인증] 인증번호 발송 요청: " + maskEmail(schoolEmail));

		// 2. JavaMailSender를 통해 실제 이메일 발송
		if (mailSender == null) {
			throw new IllegalStateException("root-context.xml에 mailSender가 설정되지 않았습니다.");
		}

		SimpleMailMessage message = new SimpleMailMessage();
		if (mailSender instanceof JavaMailSenderImpl) {
			String fromUser = ((JavaMailSenderImpl) mailSender).getUsername();
			if (fromUser != null && !fromUser.isEmpty()) {
				message.setFrom(fromUser);
			}
		}
		message.setTo(schoolEmail);
		message.setSubject("[학식 리뷰 시스템] 학교 웹메일 회원가입 인증번호 안내");
		message.setText("안녕하세요.\n\n요청하신 학교 웹메일 회원가입 인증번호는 [" + code + "] 입니다.\n회원가입 화면에 6자리 인증번호를 입력해주세요.");
		mailSender.send(message);

		return code;
	}

	/**
	 * @brief 로그 출력용으로 이메일 아이디 부분을 마스킹한다. 예: ab***@school.ac.kr
	 * @param email 원본 이메일 주소.
	 * @return 마스킹된 문자열. null 또는 형식이 맞지 않으면 "***".
	 */
	static String maskEmail(String email) {
		if (email == null) {
			return "***";
		}
		int at = email.indexOf('@');
		if (at < 1) {
			return "***";
		}
		return email.substring(0, Math.min(2, at)) + "***" + email.substring(at);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 입력 인증번호와 저장된 인증번호를 비교한다.
	 * @details 본문에서 호출하는 주요 처리: savedCode.equals, inputCode.trim. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param inputCode 사용자가 입력한 인증번호.
	 * @param savedCode 세션에 보관한 인증번호.
	 * @return 두 값이 null이 아니고 입력 앞뒤 공백을 제거한 값이 저장 코드와 같으면 true, 아니면 false.
	 */
	@Override
	public boolean verifySchoolEmailCode(String inputCode, String savedCode) {
		if (inputCode == null || savedCode == null) {
			return false;
		}
		return savedCode.equals(inputCode.trim());
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 단건 정보를 조회한다.
	 * @details 본문에서 호출하는 주요 처리: memberMapper.read.
	 * @param userid 회원 식별 아이디.
	 * @return 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
	 */
	@Override
	public MemberVO get(String userid) {
		return memberMapper.read(userid);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 데이터를 수정한다.
	 * @details 본문에서 호출하는 주요 처리: member.getUserpw, member.getUserpw().trim().isEmpty, member.getUserpw().trim, member.setUserpw, pwencoder.encode, memberMapper.updateMember. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param member member 처리 데이터(MemberVO).
	 * @return 데이터 변경 성공 여부. 구현의 영향받은 행 수 또는 성공 조건이 충족되면 true, 아니면 false.
	 */
	@Override
	public boolean modify(MemberVO member) {
		if (member.getUserpw() != null && !member.getUserpw().trim().isEmpty()) {
			member.setUserpw(pwencoder.encode(member.getUserpw().trim()));
		} else {
			member.setUserpw(null);
		}
		return memberMapper.updateMember(member) == 1;
	}

}
