package org.zerock.controller;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.zerock.domain.BoardAttachVO;
import org.zerock.domain.BoardVO;
import org.zerock.domain.Criteria;
import org.zerock.domain.DailyReviewVO;
import org.zerock.domain.PageDTO;
import org.zerock.service.BoardService;

import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j;

/**
 * 소스 파일: BoardController.java
 * @brief 커뮤니티 게시판 웹 요청을 처리하는 Spring MVC Controller 클래스
 * @details 게시글 목록, 등록, 상세 조회, 수정, 삭제 및 첨부파일 목록 조회를 담당한다.
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 * @see org.zerock.service.BoardService
 */
@Controller
@Log4j
@RequestMapping("/board/*")
@AllArgsConstructor
public class BoardController {

	/** @brief 게시판 비즈니스 로직 Service
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private BoardService service;
	
	/**
	 * @brief 게시글 목록 화면 및 페이징 정보를 조회한다.
	 * @param cri 페이징 및 검색 조건
	 * @param model 뷰에 전달할 데이터 모델
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@GetMapping("/list") . 본문에서 호출하는 주요 처리: model.addAttribute, service.getList, service.getTotal.
	 */
	@GetMapping("/list")
	public void list(Criteria cri, Model model) {

		log.info("list: " + cri);
		model.addAttribute("list", service.getList(cri));
		// model.addAttribute("pageMaker", new PageDTO(cri, 123));

		int total = service.getTotal(cri);

		log.info("total: " + total);

		model.addAttribute("pageMaker", new PageDTO(cri, total));

	}
	
	/**
	 * @brief 게시글 작성 화면으로 이동한다. (로그인 사용자 전용)
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@GetMapping("/register") . 메서드 인가 조건: "isAuthenticated()".
	 */
	@GetMapping("/register")
	@PreAuthorize("isAuthenticated()")
	public void register() {

	}

	/**
	 * @brief 신규 게시글 및 첨부파일을 등록한다.
	 * @param board 등록할 게시글 정보
	 * @param rttr 리다이렉트 시 일회성 알림 메시지 전달 객체
	 * @return 게시글 목록 리다이렉트 경로
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@PostMapping("/register") . 메서드 인가 조건: "isAuthenticated() and @userManagementService.canWrite(authentication.name, \'BOARD\')". 본문에서 호출하는 주요 처리: board.getAttachList, board.getAttachList().forEach, service.register, rttr.addFlashAttribute, board.getBno. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 */
	@PostMapping("/register")
	@PreAuthorize("isAuthenticated() and @userManagementService.canWrite(authentication.name, 'BOARD')")
	public String register(BoardVO board, RedirectAttributes rttr) {

		log.info("==========================");

		log.info("register: " + board);

		if (board.getAttachList() != null) {

			board.getAttachList().forEach(attach -> log.info(attach));

		}

		log.info("==========================");

		service.register(board);

		rttr.addFlashAttribute("result", board.getBno());

		return "redirect:/board/list";
	}


	/**
	 * @brief 게시글 상세 화면 또는 수정 화면 데이터를 조회한다.
	 * @param bno 조회할 게시글 번호
	 * @param cri 기존 페이징 및 검색 조건 유지용 객체
	 * @param model 뷰에 전달할 데이터 모델
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@GetMapping({"/get", "/modify"}) . 본문에서 호출하는 주요 처리: model.addAttribute, service.get.
	 */
	@GetMapping({ "/get", "/modify" })
	public void get(@RequestParam("bno") Long bno, @ModelAttribute("cri") Criteria cri, Model model) {

		log.info("/get or modify");
		model.addAttribute("board", service.get(bno));
	}

	/**
	 * @brief DB에 저장된 게시글 작성자 또는 관리자만 지정 게시글을 수정한다.
	 * @details 인가식은 요청 파라미터 writer가 아니라 bno로 조회한 저장 작성자와 인증 이름을 비교한다
	 *          (remove와 동일 기준, 관리자 ROLE_ADMIN 허용). 서비스는 작성자를 저장된 값으로 유지한다.
	 * @param board 수정할 게시글 정보
	 * @param cri 페이징 및 검색 조건
	 * @param rttr 리다이렉트 알림 메시지 전달 객체
	 * @return 게시글 목록 리다이렉트 경로
	 * @todo [통합] 회원 모듈의 로그인 세션 사용자 정보와 작성자 일치 검증 유지
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@PostMapping("/modify") . 메서드 인가 조건: "isAuthenticated() and (hasRole('ROLE_ADMIN') or authentication.name == @boardServiceImpl.get(\#board.bno)?.writer)". 본문에서 호출하는 주요 처리: service.modify, rttr.addFlashAttribute, cri.getListLink. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 */
	@PreAuthorize("isAuthenticated() and (hasRole('ROLE_ADMIN') or authentication.name == @boardServiceImpl.get(#board.bno)?.writer)")
	@PostMapping("/modify")
	public String modify(BoardVO board, Criteria cri, RedirectAttributes rttr) {
		log.info("modify:" + board);

		if (service.modify(board)) {
			rttr.addFlashAttribute("result", "success");
		}

		return "redirect:/board/list" + cri.getListLink();
	}
	
	/**
	 * @brief 게시글과 첨부파일을 삭제한다. (작성자 본인 또는 관리자 ROLE_ADMIN 가능)
	 * @param bno 삭제할 게시글 번호
	 * @param cri 페이징 및 검색 조건
	 * @param rttr 리다이렉트 알림 메시지 전달 객체
	 * @param writer 게시글 작성자 아이디
	 * @return 게시글 목록 리다이렉트 경로
	 * @todo [통합] 회원 모듈의 관리자 권한(ROLE_ADMIN) 및 작성자 검증 연동
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@PostMapping("/remove") . 메서드 인가 조건: "isAuthenticated() and (hasRole(\'ROLE_ADMIN\') or authentication.name == @boardServiceImpl.get(\#bno)?.writer)". 본문에서 호출하는 주요 처리: service.getAttachList, service.remove, deleteFiles, rttr.addFlashAttribute, cri.getListLink. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 */
	@PreAuthorize("isAuthenticated() and (hasRole('ROLE_ADMIN') or authentication.name == @boardServiceImpl.get(#bno)?.writer)")
	@PostMapping("/remove")
	public String remove(@RequestParam("bno") Long bno, Criteria cri, RedirectAttributes rttr, String writer) {

		log.info("remove..." + bno);

		List<BoardAttachVO> attachList = service.getAttachList(bno);

		if (service.remove(bno)) {

			// delete Attach Files
			deleteFiles(attachList);

			rttr.addFlashAttribute("result", "success");
		}
		return "redirect:/board/list" + cri.getListLink();
	}

	/**
	 * @brief 서버 디스크(C:/upload)에 저장된 실제 첨부파일 및 썸네일을 삭제한다.
	 * @param attachList 삭제할 첨부파일 목록
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: attachList.size, attachList.forEach, Paths.get, attach.getUploadPath, attach.getUuid, attach.getFileName, Files.deleteIfExists, Files.probeContentType(file).startsWith 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 */
	private void deleteFiles(List<BoardAttachVO> attachList) {

		if (attachList == null || attachList.size() == 0) {
			return;
		}

		log.info("delete attach files...................");
		log.info(attachList);

		attachList.forEach(attach -> {
			try {
				Path file = Paths.get(
						UploadController.UPLOAD_ROOT + "\\" + attach.getUploadPath() + "\\" + attach.getUuid() + "_" + attach.getFileName());

				Files.deleteIfExists(file);

				if (Files.probeContentType(file).startsWith("image")) {

					Path thumbNail = Paths.get(UploadController.UPLOAD_ROOT + "\\" + attach.getUploadPath() + "\\s_" + attach.getUuid() + "_"
							+ attach.getFileName());

					Files.delete(thumbNail);
				}

			} catch (Exception e) {
				log.error("delete file error" + e.getMessage());
			} // end catch
		});// end foreachd
	}

	/**
	 * @brief 특정 게시글의 첨부파일 목록을 JSON으로 반환한다.
	 * @param bno 게시글 번호
	 * @return 첨부파일 목록 ResponseEntity
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@GetMapping(value = "/getAttachList", produces = MediaType.APPLICATION_JSON_UTF8_VALUE) . 본문에서 호출하는 주요 처리: service.getAttachList.
	 */
	@GetMapping(value = "/getAttachList", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
	@ResponseBody
	public ResponseEntity<List<BoardAttachVO>> getAttachList(Long bno) {

		log.info("getAttachList " + bno);

		return new ResponseEntity<>(service.getAttachList(bno), HttpStatus.OK);

	}

	/**
	 * @brief 학식 리뷰 끼니 필터 파라미터를 정규화한다. (BREAKFAST, LUNCH 외의 값은 전체 조회용 null 반환)
	 * @param mealTime 요청으로 전달된 끼니 필터 값
	 * @return 정규화된 끼니 코드(BREAKFAST 또는 LUNCH) 또는 null
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: mealTime.trim().toUpperCase, mealTime.trim, "BREAKFAST".equals, "LUNCH".equals. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 */
	private String normalizeMealTime(String mealTime) {
		if (mealTime == null) {
			return null;
		}
		String trimmed = mealTime.trim().toUpperCase();
		if ("BREAKFAST".equals(trimmed) || "LUNCH".equals(trimmed)) {
			return trimmed;
		}
		return null;
	}

	/**
	 * @brief 학식 리뷰 확인 리다이렉트 URL을 생성한다. (페이징 및 끼니 필터 유지)
	 * @param cri 페이징 조건
	 * @param mealTime 정규화된 끼니 필터
	 * @return 리다이렉트 경로 문자열
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: cri.getListLink.
	 */
	private String buildReviewsRedirect(Criteria cri, String mealTime) {
		String base = "redirect:/board/reviews" + cri.getListLink();
		return mealTime != null ? base + "&mealTime=" + mealTime : base;
	}

	/**
	 * @brief 게시판 내 학식 리뷰 확인 목록 화면을 조회한다. (전체/조식/중식 필터 및 끼니별 통계 연동)
	 * @param cri 페이징 조건
	 * @param mealTime 끼니 필터 (BREAKFAST, LUNCH 또는 미지정 시 전체)
	 * @param model 뷰 데이터 모델
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@GetMapping("/reviews") . 본문에서 호출하는 주요 처리: normalizeMealTime, model.addAttribute, service.getDailyReviewList, service.getDailyReviewSummary, service.getDailyReviewTotal, "BREAKFAST".equals, "LUNCH".equals.
	 */
	@GetMapping("/reviews")
	public void reviews(Criteria cri, @RequestParam(value = "mealTime", required = false) String mealTime, Model model) {

		String normalizedMealTime = normalizeMealTime(mealTime);
		log.info("daily reviews list: " + cri + ", mealTime: " + normalizedMealTime);

		model.addAttribute("selectedMealTime", normalizedMealTime == null ? "" : normalizedMealTime);
		model.addAttribute("reviewList", service.getDailyReviewList(cri, normalizedMealTime));
		model.addAttribute("reviewSummary", service.getDailyReviewSummary(normalizedMealTime));

		int allCount = service.getDailyReviewTotal(cri, null);
		int breakfastCount = service.getDailyReviewTotal(cri, "BREAKFAST");
		int lunchCount = service.getDailyReviewTotal(cri, "LUNCH");
		model.addAttribute("allReviewCount", allCount);
		model.addAttribute("breakfastReviewCount", breakfastCount);
		model.addAttribute("lunchReviewCount", lunchCount);

		int total = "BREAKFAST".equals(normalizedMealTime) ? breakfastCount
				: ("LUNCH".equals(normalizedMealTime) ? lunchCount : allCount);
		model.addAttribute("pageMaker", new PageDTO(cri, total));
	}

	/**
	 * @brief 당일 작성한 본인의 학식 리뷰를 수정한다. (작성일이 오늘 SYSDATE 와 같고 본인일 때만 가능)
	 * @param review 수정할 학식 리뷰 정보 (dailyReviewId, userid, starScore, reviewText)
	 * @param mealTime 현재 선택된 끼니 필터 (리다이렉트 유지용)
	 * @param cri 페이징 조건
	 * @param rttr 리다이렉트 알림 메시지 전달 객체
	 * @return 학식 리뷰 확인 목록 리다이렉트 경로
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@PostMapping("/reviews/modify") . 메서드 인가 조건: "isAuthenticated() and principal.username == \#review.userid". 본문에서 호출하는 주요 처리: normalizeMealTime, review.getReviewText, review.getReviewText().trim, review.getStarScore, text.isEmpty, text.length, rttr.addFlashAttribute, buildReviewsRedirect 등. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 */
	@PreAuthorize("isAuthenticated() and principal.username == #review.userid")
	@PostMapping("/reviews/modify")
	public String modifyDailyReview(DailyReviewVO review,
			@RequestParam(value = "mealTime", required = false) String mealTime,
			Criteria cri, RedirectAttributes rttr) {

		String normalizedMealTime = normalizeMealTime(mealTime);
		log.info("modify daily review: " + review);

		String text = review.getReviewText() == null ? "" : review.getReviewText().trim();
		Integer star = review.getStarScore();

		if (star == null || star < 1 || star > 5 || text.isEmpty() || text.length() > 1000) {
			rttr.addFlashAttribute("reviewMsg", "별점(1~5점)과 리뷰 내용(1~1,000자)을 올바르게 입력해 주세요.");
			return buildReviewsRedirect(cri, normalizedMealTime);
		}

		DailyReviewVO current = service.getDailyReview(review.getDailyReviewId());
		if (current == null || !current.isEditable()) {
			rttr.addFlashAttribute("reviewMsg", "작성일이 오늘인 리뷰만 수정할 수 있습니다. (이전 날짜 리뷰는 삭제만 가능)");
			return buildReviewsRedirect(cri, normalizedMealTime);
		}

		review.setReviewText(text);
		if (service.modifyDailyReview(review)) {
			rttr.addFlashAttribute("reviewMsg", "학식 리뷰가 수정되었습니다.");
		} else {
			rttr.addFlashAttribute("reviewMsg", "리뷰를 수정하지 못했습니다. 당일 작성한 본인 리뷰인지 확인해 주세요.");
		}

		return buildReviewsRedirect(cri, normalizedMealTime);
	}

	/**
	 * @brief 학식 리뷰를 삭제한다. (이전 날짜 리뷰도 본인이거나 관리자 ROLE_ADMIN 이면 삭제 가능)
	 * @param dailyReviewId 삭제할 학식 리뷰 번호
	 * @param userid 리뷰 작성자 아이디
	 * @param mealTime 현재 선택된 끼니 필터 (리다이렉트 유지용)
	 * @param cri 페이징 조건
	 * @param rttr 리다이렉트 알림 메시지 전달 객체
	 * @return 학식 리뷰 확인 목록 리다이렉트 경로
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@PostMapping("/reviews/remove") . 메서드 인가 조건: "isAuthenticated() and (hasRole(\'ROLE_ADMIN\') or authentication.name == @boardServiceImpl.getDailyReview(\#dailyReviewId)?.userid)". 본문에서 호출하는 주요 처리: normalizeMealTime, service.removeDailyReview, rttr.addFlashAttribute, buildReviewsRedirect. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 */
	@PreAuthorize("isAuthenticated() and (hasRole('ROLE_ADMIN') or authentication.name == @boardServiceImpl.getDailyReview(#dailyReviewId)?.userid)")
	@PostMapping("/reviews/remove")
	public String removeDailyReview(@RequestParam("dailyReviewId") Long dailyReviewId,
			@RequestParam("userid") String userid,
			@RequestParam(value = "mealTime", required = false) String mealTime,
			Criteria cri, RedirectAttributes rttr) {

		String normalizedMealTime = normalizeMealTime(mealTime);
		log.info("remove daily review: " + dailyReviewId + ", userid: " + userid);

		if (service.removeDailyReview(dailyReviewId)) {
			rttr.addFlashAttribute("reviewMsg", "학식 리뷰가 삭제되었습니다.");
		} else {
			rttr.addFlashAttribute("reviewMsg", "이미 삭제되었거나 존재하지 않는 리뷰입니다.");
		}

		return buildReviewsRedirect(cri, normalizedMealTime);
	}

}
