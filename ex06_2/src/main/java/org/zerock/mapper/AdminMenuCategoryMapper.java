package org.zerock.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.zerock.domain.PendingMenuVO;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 수집 메뉴 카테고리 확정 계약을 선언하는 인터페이스
 * @details 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.
 */
public interface AdminMenuCategoryMapper {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 수집 메뉴 카테고리 확정: pending에서 대상 정보를 조회한다.
     * @details MyBatis namespace org.zerock.mapper.AdminMenuCategoryMapper의 statement pending에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/AdminMenuCategoryMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu, tbl_daily_diet.
     * @param monday 대상 주의 월요일.
     * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
     */
    List<PendingMenuVO> pending(@Param("monday") java.sql.Date monday);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 수집 메뉴 카테고리 확정: 수집 메뉴의 카테고리를 확정한다.
     * @details MyBatis namespace org.zerock.mapper.AdminMenuCategoryMapper의 statement confirm에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/AdminMenuCategoryMapper.xml. SQL 종류: update; 참조 테이블: tbl_menu.
     * @param menuId 음식 메뉴 식별번호.
     * @param category 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC).
     * @param monday 대상 주의 월요일.
     * @return SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
     */
    int confirm(@Param("menuId") long menuId, @Param("category") String category, @Param("monday") java.sql.Date monday);
}
