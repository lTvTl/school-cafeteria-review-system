package org.zerock.mapper;

import java.util.Date;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.zerock.domain.DailyReviewVO;
import org.zerock.domain.DailyReviewSummary;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 당일 끼니별 학식 리뷰 계약을 선언하는 인터페이스
 * @details 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.
 */
public interface DailyReviewMapper {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: today에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement today에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: select; 참조 테이블: 직접 테이블 참조 없음.
     * @return 주간 식단 계산 기준 날짜 결과. 구체적인 반환식은 메서드 상세에 기록한다.
     */
    Date today();
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: lockUser에서 조회 대상 행을 잠근다.
     * @details MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement lockUser에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_member.
     * @param userid 회원 식별 아이디.
     * @return lockUser 처리 데이터(String) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
     */
    String lockUser(@Param("userid") String userid);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 리뷰 별점 통계를 조회한다.
     * @details MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement getSummary에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_daily_review.
     * @param serveDate 식단 제공 날짜.
     * @param mealTime 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조).
     * @return 평균 별점, 리뷰 개수와 별점별 개수를 포함하는 집계 결과.
     */
    DailyReviewSummary getSummary(@Param("serveDate") Date serveDate, @Param("mealTime") String mealTime);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 목록을 조회한다.
     * @details MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement getList에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_daily_review, tbl_member.
     * @param serveDate 식단 제공 날짜.
     * @param start 조회 시작 행 번호.
     * @param end 조회 마지막 행 번호.
     * @param mealTime 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조).
     * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
     */
    List<DailyReviewVO> getList(@Param("serveDate") Date serveDate, @Param("start") long start, @Param("end") long end, @Param("mealTime") String mealTime);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: findOwn에서 대상 정보를 조회한다.
     * @details MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement findOwn에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_daily_review, tbl_member.
     * @param serveDate 식단 제공 날짜.
     * @param userid 회원 식별 아이디.
     * @param mealTime 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조).
     * @return 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
     */
    DailyReviewVO findOwn(@Param("serveDate") Date serveDate, @Param("userid") String userid, @Param("mealTime") String mealTime);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 식별 조건으로 단건 정보를 조회한다.
     * @details MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement read에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_daily_review, tbl_member.
     * @param reviewId 당일 끼니별 학식 리뷰 식별번호.
     * @return 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
     */
    DailyReviewVO read(@Param("reviewId") Long reviewId);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 데이터를 저장한다.
     * @details MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement insert에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: insert; 참조 테이블: tbl_daily_review, tbl_daily_diet.
     * @param review 처리할 리뷰 데이터.
     * @return SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
     */
    int insert(DailyReviewVO review);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 데이터를 갱신한다.
     * @details MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement update에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: update; 참조 테이블: tbl_daily_review.
     * @param review 처리할 리뷰 데이터.
     * @return SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
     */
    int update(DailyReviewVO review);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 당일 끼니별 학식 리뷰: 대상 데이터의 삭제 SQL을 실행한다.
     * @details MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement delete에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: delete; 참조 테이블: tbl_daily_review.
     * @param reviewId 당일 끼니별 학식 리뷰 식별번호.
     * @param userid 회원 식별 아이디.
     * @return SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
     */
    int delete(@Param("reviewId") Long reviewId, @Param("userid") String userid);
}
