package org.zerock.domain;

import java.util.Date;
import lombok.Getter;
import lombok.Setter;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 선호 메뉴와 최근 제공일 데이터를 전달하는 객체
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. 상위 타입 MenuVO. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 */
@Getter
@Setter
public class PreferredMenuVO extends MenuVO {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief lastServed: 가장 최근 식단 제공일.
     */
    private Date lastServed;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 선호 메뉴와 최근 제공일: 카테고리 표시 이름을 반환한다.
     * @details 본문에서 호출하는 주요 처리: MenuCategory.fromCode(getCategory()).getLabel, MenuCategory.fromCode, getCategory.
     * @return categoryLabel 처리 데이터(String) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
     */
    public String getCategoryLabel() { return MenuCategory.fromCode(getCategory()).getLabel(); }
}
