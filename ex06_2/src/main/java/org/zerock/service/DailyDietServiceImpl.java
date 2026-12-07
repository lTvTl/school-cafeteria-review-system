package org.zerock.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.zerock.domain.DailyDietVO;
import org.zerock.mapper.DailyDietMapper;
import lombok.AllArgsConstructor;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief DailyDiet 처리를 담당하는 서비스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다. 구현 인터페이스: DailyDietService. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 * @see org.zerock.mapper.DailyDietMapper
 */
@Service
@AllArgsConstructor
public class DailyDietServiceImpl implements DailyDietService {
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief mapper: DailyDietMapper 처리 의존 객체.
	 * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
	 */
	private final DailyDietMapper mapper;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief DailyDiet: getDietList에서 대상 정보를 조회한다.
	 * @details 본문에서 호출하는 주요 처리: mapper.getDietList.
	 * @param dayOffset DB 기준 오늘로부터의 날짜 차이(홈에서는 0과 1 사용).
	 * @param userid 회원 식별 아이디.
	 * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
	 */
	@Override
	public List<DailyDietVO> getDietList(int dayOffset, String userid) {
		return mapper.getDietList(dayOffset, userid);
	}
}
