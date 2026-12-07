package org.zerock.mapper;

import org.zerock.domain.AuthVO;
import org.zerock.domain.MemberVO;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 회원가입·학생 메일 인증·회원 정보 계약을 선언하는 인터페이스
 * @details 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.
 */
public interface MemberMapper {

	// 회원 정보 및 권한 조회 (로그인 시 사용)
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 식별 조건으로 단건 정보를 조회한다.
	 * @details MyBatis namespace org.zerock.mapper.MemberMapper의 statement read에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MemberMapper.xml. SQL 종류: select; 참조 테이블: tbl_member, tbl_member_auth.
	 * @param userid 회원 식별 아이디.
	 * @return 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
	 */
	public MemberVO read(String userid);

	// 아이디 중복 체크 (0이면 사용 가능, 1 이상이면 중복)
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 아이디 사용 가능 여부를 조회한다.
	 * @details MyBatis namespace org.zerock.mapper.MemberMapper의 statement checkId에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MemberMapper.xml. SQL 종류: select; 참조 테이블: tbl_member.
	 * @param userid 회원 식별 아이디.
	 * @return checkId 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
	 */
	public int checkId(String userid);

	// 회원 기본 정보 등록 (userid, userpw, userName)
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: insertMember에서 데이터를 추가한다.
	 * @details MyBatis namespace org.zerock.mapper.MemberMapper의 statement insertMember에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MemberMapper.xml. SQL 종류: insert; 참조 테이블: tbl_member.
	 * @param member member 처리 데이터(MemberVO).
	 * @return SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
	 */
	public int insertMember(MemberVO member);

	// 회원 권한 등록 (기본 ROLE_USER 등)
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: insertAuth에서 데이터를 추가한다.
	 * @details MyBatis namespace org.zerock.mapper.MemberMapper의 statement insertAuth에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MemberMapper.xml. SQL 종류: insert; 참조 테이블: tbl_member_auth.
	 * @param auth 회원 권한 코드.
	 * @return SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
	 */
	public int insertAuth(AuthVO auth);

	// 회원 정보 수정 (이름 및 비밀번호)
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 이름과 선택적 새 비밀번호를 검증하여 수정한다.
	 * @details MyBatis namespace org.zerock.mapper.MemberMapper의 statement updateMember에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MemberMapper.xml. SQL 종류: update; 참조 테이블: tbl_member.
	 * @param member member 처리 데이터(MemberVO).
	 * @return SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
	 */
	public int updateMember(MemberVO member);

}
