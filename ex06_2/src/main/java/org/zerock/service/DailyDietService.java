package org.zerock.service;

import java.util.List;
import org.zerock.domain.DailyDietVO;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief DailyDiet 계약을 선언하는 인터페이스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다.
 */
public interface DailyDietService {
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief DailyDiet: getDietList에서 대상 정보를 조회한다.
	 * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
	 * @param dayOffset DB 기준 오늘로부터의 날짜 차이(홈에서는 0과 1 사용).
	 * @param userid 회원 식별 아이디.
	 * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
	 */
	List<DailyDietVO> getDietList(int dayOffset, String userid);
}
