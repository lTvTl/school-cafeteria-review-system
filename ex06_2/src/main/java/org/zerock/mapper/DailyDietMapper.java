package org.zerock.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.zerock.domain.DailyDietVO;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief DailyDiet 계약을 선언하는 인터페이스
 * @details 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.
 */
public interface DailyDietMapper {
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief DailyDiet: getDietList에서 대상 정보를 조회한다.
	 * @details MyBatis namespace org.zerock.mapper.DailyDietMapper의 statement getDietList에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyDietMapper.xml. SQL 종류: select; 참조 테이블: tbl_bookmark, tbl_daily_diet, tbl_menu.
	 * @param dayOffset DB 기준 오늘로부터의 날짜 차이(홈에서는 0과 1 사용).
	 * @param userid 회원 식별 아이디.
	 * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
	 */
	List<DailyDietVO> getDietList(@Param("dayOffset") int dayOffset, @Param("userid") String userid);
}
