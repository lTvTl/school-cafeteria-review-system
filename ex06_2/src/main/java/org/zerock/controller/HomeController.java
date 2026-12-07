package org.zerock.controller;
import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;
import java.security.Principal;
import java.util.Collections;
import java.util.List;
import java.time.LocalDate;
import java.time.ZoneId;
import org.zerock.domain.DailyDietVO;
import org.zerock.service.SchoolMenuWeek;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;

import org.zerock.service.DailyDietService;
import org.zerock.service.DailyReviewService;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/**
 * Handles requests for the application home page.
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 오늘·내일 식단과 메인 화면 요청을 처리하는 컨트롤러
 * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.
 * @see org.zerock.service.DailyDietService
 * @see org.zerock.service.DailyReviewService
 * @see org.zerock.service.SchoolMenuWeek
 */
@Controller
public class HomeController {
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief dailyDietService: DailyDietService 처리 의존 객체.
	 */
	@Autowired
	private DailyDietService dailyDietService;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief dailyReviewService: DailyReviewService 처리 의존 객체.
	 */
	@Autowired
	private DailyReviewService dailyReviewService;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief schoolMenuWeek: schoolMenuWeek 처리 데이터(SchoolMenuWeek).
	 */
	@Autowired
	private SchoolMenuWeek schoolMenuWeek;
	
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief logger: 처리 로그 기록기.
	 * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
	 */
	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);
	
	/**
	 * Simply selects the home view to render by returning its name.
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 오늘·내일 식단과 메인 화면: 서버 시각을 모델에 넣고 메인 경로로 리다이렉트한다.
	 * @details Spring 요청 매핑: \@RequestMapping(value = "/", method = RequestMethod.GET) . 본문에서 호출하는 주요 처리: DateFormat.getDateTimeInstance, dateFormat.format, model.addAttribute.
	 * @param locale 요청 로캘.
	 * @param model JSP 렌더링에 전달할 모델.
	 * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
	 */
	@RequestMapping(value = "/", method = RequestMethod.GET)
	public String home(Locale locale, Model model) {
		logger.info("Welcome home! The client locale is {}.", locale);
		
		Date date = new Date();
		DateFormat dateFormat = DateFormat.getDateTimeInstance(DateFormat.LONG, DateFormat.LONG, locale);
		
		String formattedDate = dateFormat.format(date);
		
		model.addAttribute("serverTime", formattedDate );
		
		return "redirect:/main";
	}
	
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 오늘·내일 식단과 메인 화면: 식단을 갱신하고 오늘·내일 식단 및 끼니별 리뷰를 표시한다.
	 * @details Spring 요청 매핑: \@RequestMapping(value = "/main", method = RequestMethod.GET) . 본문에서 호출하는 주요 처리: principal.getName, LocalDate.now, ZoneId.of, schoolMenuWeek.refresh, Collections.emptyList, dailyDietService.getDietList, model.addAttribute, dailyReviewService.getPage 등.
	 * @param principal 현재 인증 주체.
	 * @param model JSP 렌더링에 전달할 모델.
	 * @param reviewPage reviewPage 처리 데이터(int).
	 * @param reviewMeal reviewMeal 처리 데이터(String).
	 * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
	 */
	@RequestMapping(value = "/main", method = RequestMethod.GET)
	public String main(Principal principal, Model model,
			@RequestParam(value = "reviewPage", defaultValue = "1") int reviewPage,
            @RequestParam(value="reviewMeal", defaultValue="") String reviewMeal) {
		String userid = principal == null ? null : principal.getName();
		LocalDate today = LocalDate.now(ZoneId.of("Asia/Seoul"));
		schoolMenuWeek.refresh(today);
		for (int offset = 0; offset < 2; offset++) {
			List<DailyDietVO> saved = Collections.emptyList();
			try {
				saved = dailyDietService.getDietList(offset, userid);
			} catch (DataAccessException e) {
				logger.error("Could not load saved cafeteria menus", e);
				model.addAttribute("menuLoadError", "저장된 식단을 불러오지 못했습니다.");
			}
			model.addAttribute(offset == 0 ? "todayDietList" : "tomorrowDietList", saved);
		}
		try {
			for (String meal : new String[]{"BREAKFAST", "LUNCH"}) {
                model.addAttribute(meal + "Reviews", dailyReviewService.getPage(meal.equals(reviewMeal) ? reviewPage : 1, meal));
            }
		} catch (DataAccessException e) {
			logger.error("Could not load daily reviews", e);
			model.addAttribute("dailyReviewLoadError", "오늘의 학식 리뷰를 불러오지 못했습니다. 잠시 후 다시 시도해 주세요.");
		}
		return "main";
	}
	
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 오늘·내일 식단과 메인 화면: 회원가입 화면 이름을 반환한다.
	 * @details Spring 요청 매핑: \@RequestMapping(value = "/customSignup", method = RequestMethod.GET) .
	 * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
	 */
	@RequestMapping(value = "/customSignup", method = RequestMethod.GET)
	public String signup() {
		return "customSignup";
	}
	
}
