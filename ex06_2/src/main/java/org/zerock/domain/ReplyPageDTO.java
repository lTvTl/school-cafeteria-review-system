package org.zerock.domain;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

/**
 * 소스 파일: ReplyPageDTO.java
 * @brief 특정 게시글의 전체 댓글 수와 페이징된 댓글 목록을 함께 전달하는 DTO 클래스
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 */
@Data
@AllArgsConstructor
@Getter
public class ReplyPageDTO {

  /** @brief 해당 게시글의 전체 댓글 수
   * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
   */
  private int replyCnt;

  /** @brief 현재 페이지의 댓글 목록
   * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
   */
  private List<ReplyVO> list;
}
