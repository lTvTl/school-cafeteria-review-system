package org.zerock.domain;

import java.util.Date;
import lombok.Data;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 메뉴 북마크 데이터를 전달하는 객체
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 */
@Data
public class BookmarkVO {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief bookmarkId: 북마크 식별번호.
     */
    private Long bookmarkId;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief userid: 회원 식별 아이디.
     */
    private String userid;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief menuId: 음식 메뉴 식별번호.
     */
    private Long menuId;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief regDate: 등록 시각.
     */
    private Date regDate;
}
