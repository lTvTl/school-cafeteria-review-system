package org.zerock.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.zerock.domain.PreferredMenuVO;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 관리자 선호 메뉴 조회 계약을 선언하는 인터페이스
 * @details 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.
 */
public interface PreferredMenuMapper {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 관리자 선호 메뉴 조회: 조건에 맞는 목록을 조회한다.
     * @details MyBatis namespace org.zerock.mapper.PreferredMenuMapper의 statement list에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/PreferredMenuMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu, tbl_menu_review, tbl_bookmark, tbl_daily_diet.
     * @param category 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC).
     * @param ratingBand 평점 구간 필터.
     * @param sort 정렬 기준(recent, name, bookmarks).
     * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
     */
    List<PreferredMenuVO> list(@Param("category") String category, @Param("ratingBand") Integer ratingBand,
                               @Param("sort") String sort);
}
