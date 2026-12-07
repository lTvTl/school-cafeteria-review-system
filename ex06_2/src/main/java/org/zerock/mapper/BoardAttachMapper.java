package org.zerock.mapper;

import java.util.List;

import org.zerock.domain.BoardAttachVO;

/**
 * 소스 파일: BoardAttachMapper.java
 * @brief 첨부파일(tbl_attach) 관련 MyBatis Mapper 인터페이스
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @details 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.
 */
public interface BoardAttachMapper {

	/**
	 * @brief 첨부파일 등록 (bno 는 BoardMapper.insertSelectKey 로 확보된 값)
	 * @param vo 등록할 첨부파일 정보
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details MyBatis namespace org.zerock.mapper.BoardAttachMapper의 statement insert에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardAttachMapper.xml. SQL 종류: insert; 참조 테이블: tbl_attach.
	 */
	public void insert(BoardAttachVO vo);

	/**
	 * @brief 첨부파일 개별 삭제
	 * @param uuid 첨부파일 식별값
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details MyBatis namespace org.zerock.mapper.BoardAttachMapper의 statement delete에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardAttachMapper.xml. SQL 종류: delete; 참조 테이블: tbl_attach.
	 */
	public void delete(String uuid);

	/**
	 * @brief 특정 게시글의 첨부파일 전체 조회
	 * @param bno 게시글 번호
	 * @return 첨부파일 목록
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details MyBatis namespace org.zerock.mapper.BoardAttachMapper의 statement findByBno에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardAttachMapper.xml. SQL 종류: select; 참조 테이블: tbl_attach.
	 */
	public List<BoardAttachVO> findByBno(Long bno);

	/**
	 * @brief 특정 게시글의 첨부파일 전체 삭제
	 * @param bno 게시글 번호
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details MyBatis namespace org.zerock.mapper.BoardAttachMapper의 statement deleteAll에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardAttachMapper.xml. SQL 종류: delete; 참조 테이블: tbl_attach.
	 */
	public void deleteAll(Long bno);

	/**
	 * @brief 어제 날짜 폴더에 등록된 파일 목록 조회 (파일 정리 스케줄러용)
	 * @return 첨부파일 목록
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details MyBatis namespace org.zerock.mapper.BoardAttachMapper의 statement getOldFiles에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardAttachMapper.xml. SQL 종류: select; 참조 테이블: tbl_attach.
	 */
	public List<BoardAttachVO> getOldFiles();
}