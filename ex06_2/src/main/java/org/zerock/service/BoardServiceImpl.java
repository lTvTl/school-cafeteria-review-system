package org.zerock.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zerock.domain.BoardAttachVO;
import org.zerock.domain.BoardVO;
import org.zerock.domain.Criteria;
import org.zerock.domain.DailyReviewSummary;
import org.zerock.domain.DailyReviewVO;
import org.zerock.mapper.BoardAttachMapper;
import org.zerock.mapper.BoardMapper;
import org.zerock.mapper.ReplyMapper;

import lombok.Setter;
import lombok.extern.log4j.Log4j;

/**
 * 소스 파일: BoardServiceImpl.java
 * @brief 커뮤니티 게시판 비즈니스 로직을 구현하는 Service 클래스
 * @details 게시글 CRUD 및 첨부파일·댓글 연동을 트랜잭션 단위로 처리한다.
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다. 구현 인터페이스: BoardService.
 * @see org.zerock.mapper.BoardMapper
 * @see org.zerock.mapper.BoardAttachMapper
 * @see org.zerock.mapper.ReplyMapper
 */
@Log4j
@Service
public class BoardServiceImpl implements BoardService {

	/** @brief 게시글 Mapper
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	@Setter(onMethod_ = @Autowired)
	private BoardMapper mapper;

	/** @brief 첨부파일 Mapper
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	@Setter(onMethod_ = @Autowired)
	private BoardAttachMapper attachMapper;

	/** @brief 댓글 Mapper (게시글 삭제 시 댓글 선삭제용)
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	@Setter(onMethod_ = @Autowired)
	private ReplyMapper replyMapper;

	/**
	 * @brief 게시글과 첨부파일을 함께 등록한다.
	 * @param board 등록할 게시글 및 첨부파일 목록
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: mapper.insertSelectKey, board.getAttachList, board.getAttachList().size, board.getAttachList().forEach, attach.setBno, board.getBno, attachMapper.insert. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 */
	@Transactional
	@Override
	public void register(BoardVO board) {

		log.info("register......" + board);

		mapper.insertSelectKey(board);

		if (board.getAttachList() == null || board.getAttachList().size() <= 0) {
			return;
		}

		board.getAttachList().forEach(attach -> {

			attach.setBno(board.getBno());
			attachMapper.insert(attach);
		});
	}

	/**
	 * @brief 특정 번호의 게시글을 상세 조회한다.
	 * @param bno 게시글 번호
	 * @return 게시글 VO
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: mapper.read.
	 */
	@Override
	public BoardVO get(Long bno) {

		log.info("get......" + bno);

		return mapper.read(bno);

	}

	/**
	 * @brief 게시글 본문과 첨부파일 목록을 수정한다.
	 * @param board 수정할 게시글 및 첨부파일 정보. 요청의 writer 값은 무시하고 저장된 작성자로 덮어쓴다.
	 * @return 수정 성공 여부. 게시글이 없으면 false(첨부파일도 건드리지 않는다).
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: attachMapper.deleteAll, board.getBno, mapper.update, board.getAttachList, board.getAttachList().forEach, attach.setBno, attachMapper.insert. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 */
	@Transactional
	@Override
	public boolean modify(BoardVO board) {

		log.info("modify......" + board);

		BoardVO stored = board.getBno() == null ? null : mapper.read(board.getBno());
		if (stored == null) {
			return false;
		}
		// Never trust the request's writer: keep the stored author.
		board.setWriter(stored.getWriter());

		attachMapper.deleteAll(board.getBno());

		boolean modifyResult = mapper.update(board) == 1;
		
		if (modifyResult && board.getAttachList() != null) {

			board.getAttachList().forEach(attach -> {

				attach.setBno(board.getBno());
				attachMapper.insert(attach);
			});
		}

		return modifyResult;
	}

	// @Override
	// public boolean modify(BoardVO board) {
	//
	// log.info("modify......" + board);
	//
	// return mapper.update(board) == 1;
	// }

	// @Override
	// public boolean remove(Long bno) {
	//
	// log.info("remove...." + bno);
	//
	// return mapper.delete(bno) == 1;
	// }

	/**
	 * @brief 게시글 삭제 시 외래키로 연결된 댓글과 첨부파일을 먼저 삭제한 뒤 게시글을 삭제한다.
	 * @param bno 삭제할 게시글 번호
	 * @return 삭제 성공 여부
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: replyMapper.deleteAll, attachMapper.deleteAll, mapper.delete.
	 */
	@Transactional
	@Override
	public boolean remove(Long bno) {

		log.info("remove...." + bno);

		replyMapper.deleteAll(bno);
		attachMapper.deleteAll(bno);

		return mapper.delete(bno) == 1;
	}

	// @Override
	// public List<BoardVO> getList() {
	//
	// log.info("getList..........");
	//
	// return mapper.getList();
	// }

	/**
	 * @brief 페이징 및 검색 조건에 맞는 게시글 목록을 조회한다.
	 * @param cri 페이징 및 검색 조건
	 * @return 게시글 목록
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: mapper.getListWithPaging.
	 */
	@Override
	public List<BoardVO> getList(Criteria cri) {

		log.info("get List with criteria: " + cri);

		return mapper.getListWithPaging(cri);
	}

	/**
	 * @brief 검색 조건에 맞는 전체 게시글 수를 조회한다.
	 * @param cri 검색 조건
	 * @return 전체 게시글 수
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: mapper.getTotalCount.
	 */
	@Override
	public int getTotal(Criteria cri) {

		log.info("get total count");
		return mapper.getTotalCount(cri);
	}

	/**
	 * @brief 특정 게시글에 속한 첨부파일 목록을 조회한다.
	 * @param bno 게시글 번호
	 * @return 첨부파일 목록
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: attachMapper.findByBno.
	 */
	@Override
	public List<BoardAttachVO> getAttachList(Long bno) {

		log.info("get Attach list by bno" + bno);

		return attachMapper.findByBno(bno);
	}

	/**
	 * @brief 특정 게시글의 첨부파일을 DB에서 모두 삭제한다.
	 * @param bno 게시글 번호
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: attachMapper.deleteAll.
	 */
	@Override
	public void removeAttach(Long bno) {

		log.info("remove all attach files");

		attachMapper.deleteAll(bno);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 게시판과 게시판 학식 리뷰: getListByWriter에서 지정 조건에 맞는 목록을 조회한다.
	 * @details 본문에서 호출하는 주요 처리: mapper.getListByWriter.
	 * @param writer 게시글 작성자 아이디.
	 * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
	 */
	@Override
	public List<BoardVO> getListByWriter(String writer) {

		log.info("get board list by writer: " + writer);

		return mapper.getListByWriter(writer);
	}

	/**
	 * @brief 페이징 및 끼니 필터 조건에 맞는 학식 리뷰 목록을 조회한다.
	 * @param cri 페이징 조건
	 * @param mealTime 끼니 필터 (BREAKFAST, LUNCH 또는 null/빈 문자열 시 전체)
	 * @return 학식 리뷰 목록
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: mapper.getDailyReviewListWithPaging.
	 */
	@Override
	public List<DailyReviewVO> getDailyReviewList(Criteria cri, String mealTime) {

		log.info("get daily review list with criteria: " + cri + ", mealTime: " + mealTime);

		return mapper.getDailyReviewListWithPaging(cri, mealTime);
	}

	/**
	 * @brief 끼니 필터 조건에 맞는 오늘의 학식 리뷰 개수를 조회한다.
	 * @param cri 페이징 조건
	 * @param mealTime 끼니 필터 (BREAKFAST, LUNCH 또는 null/빈 문자열 시 전체)
	 * @return 학식 리뷰 총 개수
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: mapper.getDailyReviewTotalCount.
	 */
	@Override
	public int getDailyReviewTotal(Criteria cri, String mealTime) {

		log.info("get daily review total count, mealTime: " + mealTime);

		return mapper.getDailyReviewTotalCount(cri, mealTime);
	}

	/**
	 * @brief 오늘 작성된 학식 리뷰의 평균 별점 및 별점별 개수를 조회한다.
	 * @param mealTime 끼니 필터 (BREAKFAST, LUNCH 또는 null/빈 문자열 시 전체)
	 * @return 학식 리뷰 별점 통계 요약
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: mapper.getDailyReviewSummary.
	 */
	@Override
	public DailyReviewSummary getDailyReviewSummary(String mealTime) {

		log.info("get daily review summary, mealTime: " + mealTime);

		return mapper.getDailyReviewSummary(mealTime);
	}

	/**
	 * @brief 특정 학식 리뷰를 단건 조회한다.
	 * @param dailyReviewId 학식 리뷰 번호
	 * @return 학식 리뷰 VO
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: mapper.readDailyReview.
	 */
	@Override
	public DailyReviewVO getDailyReview(Long dailyReviewId) {

		log.info("get daily review: " + dailyReviewId);

		return mapper.readDailyReview(dailyReviewId);
	}

	/**
	 * @brief 당일 작성한 본인의 학식 리뷰를 수정한다.
	 * @param review 수정할 학식 리뷰 정보
	 * @return 수정 성공 여부
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: mapper.updateDailyReview.
	 */
	@Transactional
	@Override
	public boolean modifyDailyReview(DailyReviewVO review) {

		log.info("modify daily review: " + review);

		return mapper.updateDailyReview(review) == 1;
	}

	/**
	 * @brief 학식 리뷰를 삭제한다. (이전 날짜 리뷰도 삭제 가능)
	 * @param dailyReviewId 삭제할 학식 리뷰 번호
	 * @return 삭제 성공 여부
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: mapper.deleteDailyReview.
	 */
	@Transactional
	@Override
	public boolean removeDailyReview(Long dailyReviewId) {

		log.info("remove daily review: " + dailyReviewId);

		return mapper.deleteDailyReview(dailyReviewId) == 1;
	}

}
