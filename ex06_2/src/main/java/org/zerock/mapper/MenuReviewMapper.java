package org.zerock.mapper;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.zerock.domain.MenuReviewVO;
import org.zerock.domain.MenuReviewSummary;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 음식별 별점과 리뷰 계약을 선언하는 인터페이스
 * @details 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.
 */
public interface MenuReviewMapper {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: lockMenu에서 조회 대상 행을 잠근다.
     * @details MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement lockMenu에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu.
     * @param menuId 음식 메뉴 식별번호.
     * @return lockMenu 처리 데이터(Long) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
     */
    Long lockMenu(@Param("menuId") Long menuId);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 목록을 조회한다.
     * @details MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement getList에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu_review, tbl_member.
     * @param menuId 음식 메뉴 식별번호.
     * @param start 조회 시작 행 번호.
     * @param end 조회 마지막 행 번호.
     * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
     */
    List<MenuReviewVO> getList(@Param("menuId") Long menuId, @Param("start") long start, @Param("end") long end);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: getListByUserid에서 지정 조건에 맞는 목록을 조회한다.
     * @details MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement getListByUserid에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu_review, tbl_member, tbl_menu.
     * @param userid 회원 식별 아이디.
     * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
     */
    List<MenuReviewVO> getListByUserid(@Param("userid") String userid);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 식별 조건으로 단건 정보를 조회한다.
     * @details MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement read에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu_review, tbl_member.
     * @param reviewId 음식별 리뷰 식별번호.
     * @return 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
     */
    MenuReviewVO read(@Param("reviewId") Long reviewId);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: countToday에서 조건에 맞는 건수 또는 존재 여부를 조회한다.
     * @details MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement countToday에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu_review.
     * @param menuId 음식 메뉴 식별번호.
     * @param userid 회원 식별 아이디.
     * @return countToday 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
     */
    int countToday(@Param("menuId") Long menuId, @Param("userid") String userid);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 리뷰 별점 통계를 조회한다.
     * @details MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement getSummary에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu_review.
     * @param menuId 음식 메뉴 식별번호.
     * @return 평균 별점, 리뷰 개수와 별점별 개수를 포함하는 집계 결과.
     */
    MenuReviewSummary getSummary(@Param("menuId") Long menuId);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 데이터를 저장한다.
     * @details MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement insert에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: insert; 참조 테이블: tbl_menu_review.
     * @param review 처리할 리뷰 데이터.
     * @return SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
     */
    int insert(MenuReviewVO review);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 데이터를 갱신한다.
     * @details MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement update에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: update; 참조 테이블: tbl_menu_review.
     * @param review 처리할 리뷰 데이터.
     * @return SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
     */
    int update(MenuReviewVO review);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: 대상 데이터의 삭제 SQL을 실행한다.
     * @details MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement delete에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: update; 참조 테이블: tbl_menu_review.
     * @param menuId 음식 메뉴 식별번호.
     * @param reviewId 음식별 리뷰 식별번호.
     * @param userid 회원 식별 아이디.
     * @return SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
     */
    int delete(@Param("menuId") Long menuId, @Param("reviewId") Long reviewId, @Param("userid") String userid);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 음식별 별점과 리뷰: refreshAverage에서 대상 데이터를 갱신한다.
     * @details MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement refreshAverage에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: update; 참조 테이블: tbl_menu, tbl_menu_review.
     * @param menuId 음식 메뉴 식별번호.
     * @return SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
     */
    int refreshAverage(@Param("menuId") Long menuId);


}