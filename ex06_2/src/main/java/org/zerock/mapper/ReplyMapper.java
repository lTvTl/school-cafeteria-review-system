package org.zerock.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.zerock.domain.Criteria;
import org.zerock.domain.ReplyVO;

/**
 * 소스 파일: ReplyMapper.java
 * @brief 댓글(tbl_reply) 관련 MyBatis Mapper 인터페이스
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @details 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.
 */
public interface ReplyMapper {

	/**
	 * @brief 댓글 등록
	 * @param vo 등록할 댓글
	 * @return 등록된 행 수
	 * @todo [통합] replyer 는 세션 유저 정보로 변경 (XML 에서 임시값 "user00" 처리)
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details MyBatis namespace org.zerock.mapper.ReplyMapper의 statement insert에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: insert; 참조 테이블: tbl_reply.
	 */
	public int insert(ReplyVO vo);

	/**
	 * @brief 댓글 상세 조회
	 * @param rno 댓글 번호
	 * @return 댓글 정보
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details MyBatis namespace org.zerock.mapper.ReplyMapper의 statement read에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: select; 참조 테이블: tbl_member, tbl_reply.
	 */
	public ReplyVO read(Long rno);

	/**
	 * @brief 댓글 삭제
	 * @param rno 댓글 번호
	 * @return 삭제된 행 수
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details MyBatis namespace org.zerock.mapper.ReplyMapper의 statement delete에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: delete; 참조 테이블: tbl_reply.
	 */
	public int delete(Long rno);

	/**
	 * @brief 댓글 수정
	 * @param reply 수정할 댓글 (rno, reply 사용)
	 * @return 수정된 행 수
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details MyBatis namespace org.zerock.mapper.ReplyMapper의 statement update에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: update; 참조 테이블: tbl_reply.
	 */
	public int update(ReplyVO reply);

	/**
	 * @brief 특정 게시글의 댓글 전체 목록 조회
	 * @param bno 게시글 번호
	 * @return 댓글 목록 (rno 오름차순)
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details MyBatis namespace org.zerock.mapper.ReplyMapper의 statement getList에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: select; 참조 테이블: tbl_member, tbl_reply.
	 */
	public List<ReplyVO> getList(Long bno);

	/**
	 * @brief 특정 게시글의 댓글 목록 조회 (페이징)
	 * @param cri 페이지 번호, 페이지당 개수
	 * @param bno 게시글 번호
	 * @return 댓글 목록
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details MyBatis namespace org.zerock.mapper.ReplyMapper의 statement getListWithPaging에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: select; 참조 테이블: tbl_reply, tbl_member.
	 */
	public List<ReplyVO> getListWithPaging(@Param("cri") Criteria cri, @Param("bno") Long bno);

	/**
	 * @brief 특정 게시글의 댓글 수 조회
	 * @param bno 게시글 번호
	 * @return 댓글 수
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details MyBatis namespace org.zerock.mapper.ReplyMapper의 statement getCountByBno에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: select; 참조 테이블: tbl_reply.
	 */
	public int getCountByBno(Long bno);

	/**
	 * @brief 특정 게시글의 댓글 전체 삭제 (게시글 삭제 시 외래키 제약조건 해소용)
	 * @param bno 게시글 번호
	 * @return 삭제된 행 수
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details MyBatis namespace org.zerock.mapper.ReplyMapper의 statement deleteAll에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: delete; 참조 테이블: tbl_reply.
	 */
	public int deleteAll(Long bno);

	/**
	 * @brief 특정 작성자가 작성한 댓글 목록 조회 (마이페이지용)
	 * @param replyer 댓글 작성자 아이디
	 * @return 댓글 목록
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details MyBatis namespace org.zerock.mapper.ReplyMapper의 statement getListByReplyer에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: select; 참조 테이블: tbl_reply.
	 */
	public List<ReplyVO> getListByReplyer(String replyer);
}