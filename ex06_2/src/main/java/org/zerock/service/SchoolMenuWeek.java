package org.zerock.service;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.zerock.domain.DailyDietVO;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 학교 홈페이지 주간 식단 수집 기능을 담당하는 클래스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다.
 * @see org.zerock.service.SchoolMenuImport
 */
@Service
public class SchoolMenuWeek {
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief log: 처리 로그 기록기.
	 * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
	 */
	private static final Logger log = LoggerFactory.getLogger(SchoolMenuWeek.class);
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief URL: 주간 식단 수집 대상 주소.
	 * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
	 */
	private static final String URL = "https://www.mokpo.ac.kr/www/2086/subview.do";
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief importer: 수집 식단 저장 서비스.
	 */
	@org.springframework.beans.factory.annotation.Autowired
	private SchoolMenuImport importer;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief refreshedDate: 마지막 갱신 시도 기준 날짜.
	 */
	private LocalDate refreshedDate;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief nextFetch: 다음 수집을 허용하는 밀리초 시각.
	 */
	private long nextFetch;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 수집 성공 시 15분, 실패 시 1분 뒤 재시도하도록 식단 갱신을 제어한다. 실패하면 단계(fetch/save), 대상 주 월요일, 예외 종류·메시지를 경고 로그로 남기고 화면 동작은 유지한다.
	 * @details 본문에서 호출하는 주요 처리: System.currentTimeMillis, today.equals, fetchWeek, importer.save, log.warn. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param today 주간 식단 계산 기준 날짜.
	 */
	public synchronized void refresh(LocalDate today) {
		long now = System.currentTimeMillis();
		if (now >= nextFetch || !today.equals(refreshedDate)) {
			String stage = "fetch";
			try {
				Map<LocalDate, List<DailyDietVO>> week = fetchWeek(today);
				stage = "save";
				importer.save(week);
				nextFetch = now + 15 * 60_000L;
			} catch (IOException | RuntimeException ex) {
				// stage fetch = 학교 홈페이지 수집/파싱 실패, save = DB 저장 실패(예: ORA-00904 컬럼 누락)
				log.warn("Could not refresh school cafeteria menu: stage={}, targetMonday={}, today={}, error={}: {}",
						stage, targetMonday(today), today, ex.getClass().getName(), ex.getMessage(), ex);
				nextFetch = now + 60_000L;
			}
		}
		refreshedDate = today;
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 학교 홈페이지 주간 식단 수집: 기준일에 이틀을 더한 날짜가 속하는 주의 월요일을 구한다.
	 * @details 본문에서 호출하는 주요 처리: today.plusDays(2).with, today.plusDays.
	 * @param today 주간 식단 계산 기준 날짜.
	 * @return 기준일에 이틀을 더한 날짜가 속한 주의 월요일.
	 */
	public static LocalDate targetMonday(LocalDate today) {
		return today.plusDays(2).with(java.time.DayOfWeek.MONDAY);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 학교 홈페이지 주간 식단 수집: 학교 홈페이지에서 대상 주 식단 HTML을 수집한다.
	 * @details 본문에서 호출하는 주요 처리: targetMonday, Jsoup.connect(URL).timeout(5000).get, Jsoup.connect(URL).timeout, Jsoup.connect, parse, week.containsKey, target.isAfter, page.selectFirst 등. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param today 주간 식단 계산 기준 날짜.
	 * @return 날짜를 키로 하고 해당 날짜의 조식·중식 메뉴 목록을 값으로 하는 주간 식단 맵.
	 * @throws IOException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
	 */
	static Map<LocalDate, List<DailyDietVO>> fetchWeek(LocalDate today) throws IOException {
		LocalDate target = targetMonday(today);
		Document page = Jsoup.connect(URL).timeout(5000).get();
		Map<LocalDate, List<DailyDietVO>> week = parse(page);
		if (!week.containsKey(target) && week.containsKey(today) && target.isAfter(today)) {
			Element layout = page.selectFirst("#viewForm input[name=layout]");
			if (layout == null) throw new IOException("Missing next-week form");
			Document next = Jsoup.connect("https://www.mokpo.ac.kr/diet/www/3/view.do")
					.timeout(5000).data("layout", layout.val(), "week", "next",
							"monday", target.minusWeeks(1).format(DateTimeFormatter.ofPattern("uuuu.MM.dd"))).post();
			week = parse(next);
		}
		if (!week.containsKey(target)) throw new IOException("Unexpected school menu week");
		return week;
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 학교 홈페이지 주간 식단 수집: 주간 식단 HTML의 날짜와 두 끼니를 검증하여 변환한다.
	 * @details 본문에서 호출하는 주요 처리: doc.selectFirst, widget.selectFirst, LocalDate.parse, monday.val, DateTimeFormatter.ofPattern, widget.select, days.size, date.format(DateTimeFormatter.ofPattern("MM.dd")).equals 등. 조건 분기 7개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param doc 파싱할 학교 식단 HTML 문서.
	 * @return 날짜를 키로 하고 해당 날짜의 조식·중식 메뉴 목록을 값으로 하는 주간 식단 맵.
	 * @throws IOException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
	 */
	static Map<LocalDate, List<DailyDietVO>> parse(Document doc) throws IOException {
		Element widget = doc.selectFirst("#_JW_diet_basic");
		Element monday = widget == null ? null : widget.selectFirst("input[name=monday]");
		if (monday == null) throw new IOException("Missing menu week");
		LocalDate date = LocalDate.parse(monday.val(), DateTimeFormatter.ofPattern("uuuu.MM.dd"));
		Elements days = widget.select("._dietListWrap > li");
		if (days.size() != 7) throw new IOException("Incomplete menu week");
		Map<LocalDate, List<DailyDietVO>> week = new LinkedHashMap<>();
		for (Element day : days) {
			if (!date.format(DateTimeFormatter.ofPattern("MM.dd")).equals(day.select(".date").text()))
				throw new IOException("Unexpected menu date");
			List<DailyDietVO> rows = new ArrayList<>();
			Elements meals = day.select(".contWrap");
			if (meals.size() != 2) throw new IOException("Unexpected meal slots");
			for (int i = 0; i < meals.size(); i++) {
				Element meal = meals.get(i);
				if (meal.hasClass("noData")) continue;
				int before = rows.size();
				for (String field : new String[]{"main", "menu"}) {
					for (String name : meal.select("." + field).text().split(",")) {
						if (name.trim().isEmpty()) continue;
						DailyDietVO row = new DailyDietVO();
						row.setMenuName(name.trim());
						row.setMealTime(i == 0 ? "BREAKFAST" : "LUNCH");
						row.setCategory(field.equals("main") ? "MAIN" : "ETC");
						rows.add(row);
					}
				}
				if (before == rows.size()) throw new IOException("Missing menu text");
			}
			week.put(date, rows);
			date = date.plusDays(1);
		}
		return week;
	}
}
