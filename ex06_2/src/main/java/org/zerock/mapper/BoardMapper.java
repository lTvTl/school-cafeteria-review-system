package org.zerock.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.zerock.domain.BoardAttachVO;
import org.zerock.domain.BoardVO;
import org.zerock.domain.Criteria;
import org.zerock.domain.DailyReviewSummary;
import org.zerock.domain.DailyReviewVO;

/**
 * @file BoardMapper.java
 * @brief 게시글(tbl_board) 관련 MyBatis Mapper 인터페이스
 */
public interface BoardMapper {

	/**
	 * @brief 게시글 전체 목록 조회
	 * @return 게시글 목록
	 */
	public List<BoardVO> getList();

	/**
	 * @brief 게시글 목록 조회 (페이징, 검색 조건 포함)
	 * @param cri 페이지 번호, 페이지당 개수, 검색 조건
	 * @return 게시글 목록
	 */
	public List<BoardVO> getListWithPaging(Criteria cri);

	/**
	 * @brief 게시글 등록 (PK 를 미리 확보하지 않음)
	 * @param board 등록할 게시글
	 * @todo [통합] writer 는 세션 유저 정보로 변경 (XML 에서 임시값 "user00" 처리)
	 */
	public void insert(BoardVO board);

	/**
	 * @brief 게시글 등록 (selectKey 로 bno 를 사전 확보하여 첨부파일 등록에 사용)
	 * @param board 등록할 게시글 (등록 후 bno 가 채워짐)
	 * @return 등록된 행 수
	 * @todo [통합] writer 는 세션 유저 정보로 변경 (XML 에서 임시값 "user00" 처리)
	 */
	public Integer insertSelectKey(BoardVO board);

	/**
	 * @brief 게시글 상세 조회
	 * @param bno 게시글 번호
	 * @return 게시글 정보
	 */
	public BoardVO read(Long bno);

	/**
	 * @brief 게시글 삭제
	 * @param bno 게시글 번호
	 * @return 삭제된 행 수
	 */
	public int delete(Long bno);

	/**
	 * @brief 게시글 수정
	 * @param board 수정할 게시글
	 * @return 수정된 행 수
	 * @todo [통합] 작성자 본인 검증은 세션 유저 정보로 처리
	 */
	public int update(BoardVO board);

	/**
	 * @brief 검색 조건에 해당하는 게시글 총 개수 조회
	 * @param cri 검색 조건
	 * @return 게시글 총 개수
	 */
	public int getTotalCount(Criteria cri);

	/**
	 * @brief 댓글 수 증감
	 * @param bno 게시글 번호
	 * @param amount 증감 값 (등록 +1, 삭제 -1)
	 */
	public void updateReplyCnt(@Param("bno") Long bno, @Param("amount") int amount);

	/**
	 * @brief 게시글의 첨부파일 목록 조회
	 * @param bno 게시글 번호
	 * @return 첨부파일 목록
	 */
	public List<BoardAttachVO> findByBno(Long bno);

	/**
	 * @brief 특정 작성자가 작성한 게시글 목록 조회 (마이페이지용)
	 * @param writer 작성자 아이디
	 * @return 게시글 목록
	 */
	public List<BoardVO> getListByWriter(String writer);

	/**
	 * @brief 게시판 내 학식 리뷰 확인 목록 조회 (페이징 및 끼니 필터 포함, 당일 작성 여부 editable 계산)
	 * @param cri 페이징 조건
	 * @param mealTime 끼니 필터 (BREAKFAST, LUNCH 또는 null/빈 문자열 시 전체)
	 * @return 학식 리뷰 목록
	 */
	public List<DailyReviewVO> getDailyReviewListWithPaging(@Param("cri") Criteria cri, @Param("mealTime") String mealTime);

	/**
	 * @brief 오늘 작성된 학식 리뷰 개수 조회 (끼니 필터 선택 가능)
	 * @param cri 페이징 조건
	 * @param mealTime 끼니 필터 (BREAKFAST, LUNCH 또는 null/빈 문자열 시 전체)
	 * @return 학식 리뷰 총 개수
	 */
	public int getDailyReviewTotalCount(@Param("cri") Criteria cri, @Param("mealTime") String mealTime);

	/**
	 * @brief 오늘 작성된 학식 리뷰의 평균 별점 및 별점별(1~5점) 개수 요약 조회 (끼니 필터 선택 가능)
	 * @param mealTime 끼니 필터 (BREAKFAST, LUNCH 또는 null/빈 문자열 시 전체)
	 * @return 오늘의 학식 리뷰 별점 통계 요약
	 */
	public DailyReviewSummary getDailyReviewSummary(@Param("mealTime") String mealTime);

	/**
	 * @brief 특정 학식 리뷰 단건 조회 (당일 작성 여부 editable 포함)
	 * @param dailyReviewId 학식 리뷰 고유번호
	 * @return 학식 리뷰 정보
	 */
	public DailyReviewVO readDailyReview(Long dailyReviewId);

	/**
	 * @brief 당일 작성한 본인의 학식 리뷰 수정 (작성일이 오늘 SYSDATE 와 같을 때만 수정 가능)
	 * @param review 수정할 학식 리뷰 정보
	 * @return 수정된 행 수
	 */
	public int updateDailyReview(DailyReviewVO review);

	/**
	 * @brief 학식 리뷰 삭제 (이전 날짜 리뷰도 본인 또는 관리자는 삭제 가능)
	 * @param dailyReviewId 삭제할 학식 리뷰 번호
	 * @return 삭제된 행 수
	 */
	public int deleteDailyReview(Long dailyReviewId);

}