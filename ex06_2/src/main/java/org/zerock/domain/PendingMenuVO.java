package org.zerock.domain;

import lombok.Getter;
import lombok.Setter;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 카테고리 미확정 메뉴 데이터를 전달하는 객체
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. 상위 타입 MenuVO. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 */
@Getter
@Setter
public class PendingMenuVO extends MenuVO {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief firstDay: 해당 주 최초 제공일.
     */
    private String firstDay;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief servings: 제공 날짜·끼니 요약.
     */
    private String servings;
}
