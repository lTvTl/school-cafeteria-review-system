package org.zerock.domain;

import java.util.Date;

import lombok.Data;

/**
 * 소스 파일: ReplyVO.java
 * @brief 댓글 정보를 담는 VO 클래스 (tbl_reply)
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 */
@Data
public class ReplyVO {

	/** @brief 댓글 번호 (PK, seq_reply)
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private Long rno;

	/** @brief 댓글이 달린 게시글 번호 (FK, tbl_board.bno)
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private Long bno;

	/** @brief 댓글 내용
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private String reply;

	/**
	 * @brief 댓글 작성자 아이디
	 * @todo [통합] 로그인 모듈 연동 시 세션 유저 정보로 변경 (현재 임시값 "user00")
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private String replyer; // TODO: [통합] 세션 유저 정보로 변경

	/** @brief 댓글 작성자 이름 (tbl_member.username 조인 표시용)
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private String replyerName;

	/** @brief 댓글 작성일
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private Date replyDate;

	/** @brief 댓글 수정일
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private Date updateDate;
}