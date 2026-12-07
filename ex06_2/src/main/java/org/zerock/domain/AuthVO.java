package org.zerock.domain;


import lombok.Data;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 회원 권한 데이터를 전달하는 객체
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 */
@Data
public class AuthVO {

  /**
   * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
   * @brief userid: 회원 식별 아이디.
   */
  private String userid;
  /**
   * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
   * @brief auth: 회원 권한 코드.
   */
  private String auth;
  
}
