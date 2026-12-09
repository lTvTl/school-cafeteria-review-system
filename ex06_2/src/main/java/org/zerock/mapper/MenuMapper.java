package org.zerock.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.zerock.domain.MenuVO;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 음식 메뉴 조회 계약을 선언하는 인터페이스
 * @details 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.
 */
public interface MenuMapper {

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: 목록을 조회한다.
	 * @details MyBatis namespace org.zerock.mapper.MenuMapper의 statement getList에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu.
	 * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
	 */
	public List<MenuVO> getList();

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: getListByCategory에서 지정 조건에 맞는 목록을 조회한다.
	 * @details MyBatis namespace org.zerock.mapper.MenuMapper의 statement getListByCategory에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuMapper.xml. SQL 종류: select; 참조 테이블: tbl_bookmark, tbl_menu.
	 * @param category 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC).
	 * @param userid 회원 식별 아이디.
	 * @param keyword 메뉴명 검색어(LIKE 이스케이프 \\ 적용 완료). null이면 검색 조건을 적용하지 않는다.
	 * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
	 */
	public List<MenuVO> getListByCategory(@Param("category") String category, @Param("userid") String userid,
			@Param("keyword") String keyword);

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: 식별 조건으로 단건 정보를 조회한다.
	 * @details MyBatis namespace org.zerock.mapper.MenuMapper의 statement read에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu.
	 * @param menuId 음식 메뉴 식별번호.
	 * @return 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
	 */
	public MenuVO read(@Param("menuId") Long menuId);

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: getCountByCategory에서 조건에 맞는 건수 또는 존재 여부를 조회한다.
	 * @details MyBatis namespace org.zerock.mapper.MenuMapper의 statement getCountByCategory에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu.
	 * @param category 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC).
	 * @return countByCategory 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
	 */
	public int getCountByCategory(@Param("category") String category);

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: getBookmarkedListByUserid에서 대상 정보를 조회한다.
	 * @details MyBatis namespace org.zerock.mapper.MenuMapper의 statement getBookmarkedListByUserid에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuMapper.xml. SQL 종류: select; 참조 테이블: tbl_bookmark, tbl_menu.
	 * @param userid 회원 식별 아이디.
	 * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
	 */
	public List<MenuVO> getBookmarkedListByUserid(@Param("userid") String userid);
}
