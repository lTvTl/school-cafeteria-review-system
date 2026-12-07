package org.zerock.service;

import org.zerock.domain.MemberVO;

/**
 * 회원 가입 및 회원 관련 비즈니스 로직 인터페이스
 * - 기본 회원가입 (아이디, 비밀번호, 이름)
 * - 추후 학교 웹메일 인증 기능 확장을 위한 기본 메서드 포함
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 회원가입·학생 메일 인증·회원 정보 계약을 선언하는 인터페이스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다.
 */
public interface MemberService {

	// 아이디 중복 여부 확인 (중복이면 true, 사용 가능하면 false)
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 회원 아이디 중복 여부를 조회한다.
	 * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
	 * @param userid 회원 식별 아이디.
	 * @return 해당 아이디의 DB 건수가 양수이면 true, 아니면 false.
	 */
	public boolean isIdDuplicate(String userid);

	// 회원 가입 처리 (비밀번호 암호화 후 회원 테이블 + 권한 테이블 저장)
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 데이터를 등록한다.
	 * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
	 * @param member member 처리 데이터(MemberVO).
	 */
	public void register(MemberVO member);

	// 학교 웹메일로 인증번호 발송
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 6자리 인증번호를 생성하여 학교 메일로 전송한다.
	 * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
	 * @param schoolEmail 학생 인증 메일 수신 주소.
	 * @return 메일로 발송한 6자리 인증번호 문자열. 컨트롤러가 세션에 저장한다.
	 */
	public String sendSchoolEmailCode(String schoolEmail);

	// 사용자가 입력한 인증번호 검증
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 입력 인증번호와 저장된 인증번호를 비교한다.
	 * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
	 * @param inputCode 사용자가 입력한 인증번호.
	 * @param savedCode 세션에 보관한 인증번호.
	 * @return 두 값이 null이 아니고 입력 앞뒤 공백을 제거한 값이 저장 코드와 같으면 true, 아니면 false.
	 */
	public boolean verifySchoolEmailCode(String inputCode, String savedCode);

	// 회원 정보 조회 (마이페이지용)
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 단건 정보를 조회한다.
	 * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
	 * @param userid 회원 식별 아이디.
	 * @return 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
	 */
	public MemberVO get(String userid);

	// 회원 정보 수정 (이름 및 선택적 비밀번호 변경)
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 데이터를 수정한다.
	 * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
	 * @param member member 처리 데이터(MemberVO).
	 * @return 데이터 변경 성공 여부. 구현의 영향받은 행 수 또는 성공 조건이 충족되면 true, 아니면 false.
	 */
	public boolean modify(MemberVO member);

}
