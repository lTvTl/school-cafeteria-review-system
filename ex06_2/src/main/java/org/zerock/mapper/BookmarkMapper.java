package org.zerock.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.zerock.domain.BookmarkVO;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 메뉴 북마크 계약을 선언하는 인터페이스
 * @details 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.
 */
public interface BookmarkMapper {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: lockMenu에서 조회 대상 행을 잠근다.
     * @details MyBatis namespace org.zerock.mapper.BookmarkMapper의 statement lockMenu에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BookmarkMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu.
     * @param menuId 음식 메뉴 식별번호.
     * @return lockMenu 처리 데이터(Long) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
     */
    Long lockMenu(@Param("menuId") Long menuId);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: exists에서 조건에 맞는 건수 또는 존재 여부를 조회한다.
     * @details MyBatis namespace org.zerock.mapper.BookmarkMapper의 statement exists에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BookmarkMapper.xml. SQL 종류: select; 참조 테이블: tbl_bookmark.
     * @param menuId 음식 메뉴 식별번호.
     * @param userid 회원 식별 아이디.
     * @return exists 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
     */
    int exists(@Param("menuId") Long menuId, @Param("userid") String userid);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: 데이터를 저장한다.
     * @details MyBatis namespace org.zerock.mapper.BookmarkMapper의 statement insert에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BookmarkMapper.xml. SQL 종류: insert; 참조 테이블: tbl_bookmark.
     * @param bookmark bookmark 처리 데이터(BookmarkVO).
     * @return SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
     */
    int insert(BookmarkVO bookmark);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: 대상 데이터의 삭제 SQL을 실행한다.
     * @details MyBatis namespace org.zerock.mapper.BookmarkMapper의 statement delete에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BookmarkMapper.xml. SQL 종류: delete; 참조 테이블: tbl_bookmark.
     * @param menuId 음식 메뉴 식별번호.
     * @param userid 회원 식별 아이디.
     * @return SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
     */
    int delete(@Param("menuId") Long menuId, @Param("userid") String userid);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: countByMenu에서 조건에 맞는 건수 또는 존재 여부를 조회한다.
     * @details MyBatis namespace org.zerock.mapper.BookmarkMapper의 statement countByMenu에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BookmarkMapper.xml. SQL 종류: select; 참조 테이블: tbl_bookmark.
     * @param menuId 음식 메뉴 식별번호.
     * @return countByMenu 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
     */
    int countByMenu(@Param("menuId") Long menuId);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: getListByUser에서 지정 조건에 맞는 목록을 조회한다.
     * @details MyBatis namespace org.zerock.mapper.BookmarkMapper의 statement getListByUser에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BookmarkMapper.xml. SQL 종류: select; 참조 테이블: tbl_bookmark.
     * @param userid 회원 식별 아이디.
     * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
     */
    List<BookmarkVO> getListByUser(@Param("userid") String userid);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: refreshCount에서 대상 데이터를 갱신한다.
     * @details MyBatis namespace org.zerock.mapper.BookmarkMapper의 statement refreshCount에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BookmarkMapper.xml. SQL 종류: update; 참조 테이블: tbl_menu, tbl_bookmark.
     * @param menuId 음식 메뉴 식별번호.
     * @return SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
     */
    int refreshCount(@Param("menuId") Long menuId);
}
