package org.zerock.controller;

import java.security.Principal;
import java.util.Collections;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.zerock.domain.MemberVO;
import org.zerock.security.domain.CustomUser;
import org.zerock.service.BoardService;
import org.zerock.service.MemberService;
import org.zerock.service.MenuReviewService;
import org.zerock.service.MenuService;
import org.zerock.service.ReplyService;

import lombok.Setter;
import lombok.extern.log4j.Log4j;

/**
 * 회원가입 및 회원 인증 관련 요청을 처리하는 컨트롤러
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 회원가입·학생 메일 인증·회원 정보 요청을 처리하는 컨트롤러
 * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.
 * @see org.zerock.service.MemberService
 * @see org.zerock.service.MenuReviewService
 * @see org.zerock.service.MenuService
 * @see org.zerock.service.BoardService
 * @see org.zerock.service.ReplyService
 */
@Controller
@Log4j
public class MemberController {

	// 대학교 공식 웹메일 도메인(.ac.kr 또는 .edu) 검증용 정규식
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief UNIV_EMAIL_REGEX: 학교 메일 도메인(.ac.kr 또는 .edu) 검증 정규식.
	 * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
	 */
	private static final String UNIV_EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.(ac\\.kr|edu)$";

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief memberService: MemberService 처리 의존 객체.
	 */
	@Setter(onMethod_ = @Autowired)
	private MemberService memberService;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief menuReviewService: MenuReviewService 처리 의존 객체.
	 */
	@Setter(onMethod_ = @Autowired)
	private MenuReviewService menuReviewService;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief menuService: MenuService 처리 의존 객체.
	 */
	@Setter(onMethod_ = @Autowired)
	private MenuService menuService;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief boardService: BoardService 처리 의존 객체.
	 */
	@Setter(onMethod_ = @Autowired)
	private BoardService boardService;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief replyService: ReplyService 처리 의존 객체.
	 */
	@Setter(onMethod_ = @Autowired)
	private ReplyService replyService;

	/**
	 * 회원가입 폼 제출 처리 (POST /customSignup)
	 * - 입력값: userid(아이디), userpw(비밀번호), userName(이름)
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 가입 입력값과 메일 인증 상태를 검사하여 회원을 등록한다.
	 * @details Spring 요청 매핑: \@PostMapping("/customSignup") . 본문에서 호출하는 주요 처리: member.getUserid, member.getUserid().trim, member.getUserpw, member.getUserpw().trim, member.getUserName, member.getUserName().trim, userid.isEmpty, userpw.isEmpty 등. 조건 분기 4개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param member member 처리 데이터(MemberVO).
	 * @param session 인증 상태와 인증번호를 보관하는 HTTP 세션.
	 * @param rttr 리다이렉트 일회성 메시지 전달 객체.
	 * @param model JSP 렌더링에 전달할 모델.
	 * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
	 */
	@PostMapping("/customSignup")
	public String signupPost(MemberVO member, HttpSession session, RedirectAttributes rttr, Model model) {
		log.info("회원가입 요청: " + member);

		String userid = member.getUserid() != null ? member.getUserid().trim() : "";
		String userpw = member.getUserpw() != null ? member.getUserpw().trim() : "";
		String userName = member.getUserName() != null ? member.getUserName().trim() : "";

		// 1. 기본 입력값 검증
		if (userid.isEmpty() || userpw.isEmpty() || userName.isEmpty()) {
			model.addAttribute("errorMsg", "아이디, 비밀번호, 이름을 모두 입력해주세요.");
			return "customSignup";
		}

		// 2. 비밀번호 유효성 검사 (신규 가입 시에만 8자리 이상 및 특수문자 1개 이상 포함 확인)
		if (userpw.length() < 8 || !userpw.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?~`].*")) {
			model.addAttribute("errorMsg", "비밀번호는 8자리 이상이어야 하며, 특수문자를 최소 1개 포함해야 합니다.");
			return "customSignup";
		}

		// 3. 아이디 중복 검사
		if (memberService.isIdDuplicate(userid)) {
			model.addAttribute("errorMsg", "이미 사용 중인 아이디입니다.");
			return "customSignup";
		}

		// 4. 학교 웹메일 재학생 인증 완료 여부 확인
		Boolean emailVerified = (Boolean) session.getAttribute("emailVerified");
		if (emailVerified == null || !emailVerified) {
			model.addAttribute("errorMsg", "학교 웹메일 인증을 완료해주세요.");
			return "customSignup";
		}

		// 5. 회원 등록 진행
		member.setUserid(userid);
		member.setUserpw(userpw);
		member.setUserName(userName);
		memberService.register(member);

		// 가입 완료 후 세션 내 이메일 인증 정보 초기화
		session.removeAttribute("authCode");
		session.removeAttribute("emailVerified");

		rttr.addFlashAttribute("msg", "회원가입이 완료되었습니다. 로그인해주세요.");
		return "redirect:/customLogin";
	}

	/**
	 * 아이디 중복 체크 (AJAX 호출용: GET /member/checkId?userid=...)
	 * - 사용 가능: "available" 반환
	 * - 중복: "duplicate" 반환
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 아이디 사용 가능 여부를 조회한다.
	 * @details Spring 요청 매핑: \@GetMapping(value = "/member/checkId", produces = "text/plain;charset=UTF-8") . 본문에서 호출하는 주요 처리: userid.trim().isEmpty, userid.trim, memberService.isIdDuplicate. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param userid 회원 식별 아이디.
	 * @return 빈 입력은 empty, 중복 아이디는 duplicate, 사용 가능한 아이디는 available.
	 */
	@GetMapping(value = "/member/checkId", produces = "text/plain;charset=UTF-8")
	@ResponseBody
	public String checkId(@RequestParam("userid") String userid) {
		if (userid == null || userid.trim().isEmpty()) {
			return "empty";
		}
		return memberService.isIdDuplicate(userid.trim()) ? "duplicate" : "available";
	}

	/**
	 * 학교 웹메일 인증번호 발송 (AJAX 호출용: POST /member/sendMail)
	 * - 대학교 도메인(.ac.kr 또는 .edu)인지 확인 후 6자리 인증번호 발급 및 세션 저장
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 학교 메일 도메인을 검사하고 인증번호 발송 결과를 반환한다.
	 * @details Spring 요청 매핑: \@PostMapping(value = "/member/sendMail", produces = "text/plain;charset=UTF-8") . 본문에서 호출하는 주요 처리: schoolEmail.trim().isEmpty, schoolEmail.trim, email.matches, memberService.sendSchoolEmailCode, session.setAttribute, e.getMessage. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param schoolEmail 학생 인증 메일 수신 주소.
	 * @param session 인증 상태와 인증번호를 보관하는 HTTP 세션.
	 * @return sendAuthMail 처리 데이터(String) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
	 */
	@PostMapping(value = "/member/sendMail", produces = "text/plain;charset=UTF-8")
	@ResponseBody
	public String sendAuthMail(@RequestParam("schoolEmail") String schoolEmail, HttpSession session) {
		if (schoolEmail == null || schoolEmail.trim().isEmpty()) {
			return "empty";
		}

		String email = schoolEmail.trim();
		if (!email.matches(UNIV_EMAIL_REGEX)) {
			return "invalid_domain";
		}

		try {
			String code = memberService.sendSchoolEmailCode(email);
			session.setAttribute("authCode", code);
			session.setAttribute("emailVerified", false);
			return "sent";
		} catch (Exception e) {
			log.error("학교 웹메일 인증번호 발송 실패: " + e.getMessage(), e);
			return "mail_error";
		}
	}

	/**
	 * 학교 웹메일 인증번호 확인 (AJAX 호출용: POST /member/verifyMail)
	 * - 세션에 저장된 authCode와 사용자가 입력한 code가 일치하면 emailVerified = true 처리
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 세션 인증번호를 확인하고 메일 인증 상태를 변경한다.
	 * @details Spring 요청 매핑: \@PostMapping(value = "/member/verifyMail", produces = "text/plain;charset=UTF-8") . 본문에서 호출하는 주요 처리: session.getAttribute, memberService.verifySchoolEmailCode, session.setAttribute. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param inputCode 사용자가 입력한 인증번호.
	 * @param session 인증 상태와 인증번호를 보관하는 HTTP 세션.
	 * @return verifyAuthMail 처리 데이터(String) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
	 */
	@PostMapping(value = "/member/verifyMail", produces = "text/plain;charset=UTF-8")
	@ResponseBody
	public String verifyAuthMail(@RequestParam("code") String inputCode, HttpSession session) {
		String savedCode = (String) session.getAttribute("authCode");
		if (savedCode == null) {
			return "no_code";
		}
		if (memberService.verifySchoolEmailCode(inputCode, savedCode)) {
			session.setAttribute("emailVerified", true);
			return "verified";
		}
		return "mismatch";
	}

	/**
	 * 마이페이지 조회 (GET /mypage)
	 * - 내 정보, 북마크한 선호 메뉴(myBookmarkList), 내가 작성한 메뉴 리뷰(myReviewList), 게시글(myBoardList), 댓글(myReplyList) 조회
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 회원·북마크·작성 리뷰·게시글·댓글 목록을 조회한다.
	 * @details Spring 요청 매핑: \@GetMapping("/mypage") . 본문에서 호출하는 주요 처리: principal.getName, model.addAttribute, memberService.get, Collections.emptyList, menuService.getBookmarkedListByUserid, e.getMessage, menuReviewService.getListByUserid, boardService.getListByWriter 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param principal 현재 인증 주체.
	 * @param model JSP 렌더링에 전달할 모델.
	 * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
	 */
	@GetMapping("/mypage")
	public String mypage(Principal principal, Model model) {
		if (principal == null) {
			return "redirect:/customLogin";
		}
		String userid = principal.getName();

		model.addAttribute("member", memberService.get(userid));
		model.addAttribute("myBookmarkList", Collections.emptyList());
		model.addAttribute("myReviewList", Collections.emptyList());
		model.addAttribute("myBoardList", Collections.emptyList());
		model.addAttribute("myReplyList", Collections.emptyList());

		try {
			model.addAttribute("myBookmarkList", menuService.getBookmarkedListByUserid(userid));
		} catch (Exception e) {
			log.error("마이페이지 북마크 목록 조회 실패: " + e.getMessage(), e);
		}
		try {
			model.addAttribute("myReviewList", menuReviewService.getListByUserid(userid));
		} catch (Exception e) {
			log.error("마이페이지 리뷰 목록 조회 실패: " + e.getMessage(), e);
		}
		try {
			model.addAttribute("myBoardList", boardService.getListByWriter(userid));
		} catch (Exception e) {
			log.error("마이페이지 게시글 목록 조회 실패: " + e.getMessage(), e);
		}
		try {
			model.addAttribute("myReplyList", replyService.getListByReplyer(userid));
		} catch (Exception e) {
			log.error("마이페이지 댓글 목록 조회 실패: " + e.getMessage(), e);
		}

		return "mypage";
	}

	/**
	 * 마이페이지 회원 정보 수정 화면 (GET /mypage/edit)
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 로그인 회원의 정보 수정 화면을 구성한다.
	 * @details Spring 요청 매핑: \@GetMapping("/mypage/edit") . 본문에서 호출하는 주요 처리: model.addAttribute, memberService.get, principal.getName. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param principal 현재 인증 주체.
	 * @param model JSP 렌더링에 전달할 모델.
	 * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
	 */
	@GetMapping("/mypage/edit")
	public String editMemberForm(Principal principal, Model model) {
		if (principal == null) {
			return "redirect:/customLogin";
		}
		model.addAttribute("member", memberService.get(principal.getName()));
		return "mypageEdit";
	}

	/**
	 * 마이페이지 회원 정보 수정 (POST /mypage/update)
	 * - 이름(userName) 수정 및 새 비밀번호(userpw, 선택 입력) 변경
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 회원가입·학생 메일 인증·회원 정보: 이름과 선택적 새 비밀번호를 검증하여 수정한다.
	 * @details Spring 요청 매핑: \@PostMapping("/mypage/update") . 본문에서 호출하는 주요 처리: authentication.getName, userName.trim, userpw.trim, userpwConfirm.trim, trimmedName.isEmpty, rttr.addFlashAttribute, trimmedPw.isEmpty, trimmedPw.length 등. 조건 분기 8개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param userName 회원 표시 이름.
	 * @param userpw 회원 비밀번호 입력 또는 인코딩 값(문서에 값은 노출하지 않음).
	 * @param userpwConfirm 새 비밀번호 재확인 입력.
	 * @param authentication 현재 인증 상태.
	 * @param rttr 리다이렉트 일회성 메시지 전달 객체.
	 * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
	 */
	@PostMapping("/mypage/update")
	public String updateMember(@RequestParam("userName") String userName,
			@RequestParam(value = "userpw", required = false) String userpw,
			@RequestParam(value = "userpwConfirm", required = false) String userpwConfirm,
			Authentication authentication, RedirectAttributes rttr) {
		if (authentication == null) {
			return "redirect:/customLogin";
		}

		String userid = authentication.getName();
		String trimmedName = userName != null ? userName.trim() : "";
		String trimmedPw = userpw != null ? userpw.trim() : "";
		String trimmedConfirm = userpwConfirm != null ? userpwConfirm.trim() : "";

		if (trimmedName.isEmpty()) {
			rttr.addFlashAttribute("error", "이름을 입력해주세요.");
			return "redirect:/mypage/edit";
		}

		if (!trimmedPw.isEmpty()) {
			if (trimmedPw.length() < 8 || !trimmedPw.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?~`].*")) {
				rttr.addFlashAttribute("error", "비밀번호는 8자리 이상이어야 하며, 특수문자를 최소 1개 포함해야 합니다.");
				return "redirect:/mypage/edit";
			}
			if (!trimmedPw.equals(trimmedConfirm)) {
				rttr.addFlashAttribute("error", "새 비밀번호와 비밀번호 확인이 일치하지 않습니다.");
				return "redirect:/mypage/edit";
			}
		}

		MemberVO member = new MemberVO();
		member.setUserid(userid);
		member.setUserName(trimmedName);
		member.setUserpw(trimmedPw);

		if (memberService.modify(member)) {
			// 세션에 저장된 로그인 사용자 이름도 즉시 갱신
			if (authentication.getPrincipal() instanceof CustomUser) {
				CustomUser customUser = (CustomUser) authentication.getPrincipal();
				if (customUser.getMember() != null) {
					customUser.getMember().setUserName(trimmedName);
				}
			}
			rttr.addFlashAttribute("msg", "회원 정보가 수정되었습니다.");
			return "redirect:/mypage";
		} else {
			rttr.addFlashAttribute("error", "회원 정보 수정에 실패했습니다.");
			return "redirect:/mypage/edit";
		}
	}

}
