package org.zerock.domain;

import java.util.Locale;

/** Shared category codes for the URL, service validation and view labels.
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 메뉴 카테고리 코드 값을 정의하는 열거형
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다.
 * @see org.zerock.domain.MenuCategory
 */
public enum MenuCategory {
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief MAIN: MAIN 처리 데이터(MenuCategory).
	 * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
	 */
	MAIN("메인메뉴"), /**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief SIDE: SIDE 처리 데이터(MenuCategory).
	 * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
	 */
	SIDE("반찬"), /**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief DESSERT: DESSERT 처리 데이터(MenuCategory).
	 * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
	 */
	DESSERT("디저트"), /**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief DRINK: DRINK 처리 데이터(MenuCategory).
	 * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
	 */
	DRINK("음료"), /**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief ETC: ETC 처리 데이터(MenuCategory).
	 * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
	 */
	ETC("기타");

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief label: 사용자에게 표시할 이름.
	 * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
	 */
	private final String label;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 메뉴 카테고리 코드 객체의 초기 상태와 의존 객체를 설정한다.
	 * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
	 * @param label 사용자에게 표시할 이름.
	 */
	MenuCategory(String label) {
		this.label = label;
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 메뉴 카테고리 코드: 표시 이름을 반환한다.
	 * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
	 * @return 열거값 생성 시 저장한 한국어 표시 이름.
	 */
	public String getLabel() {
		return label;
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 메뉴 카테고리 코드: 카테고리 코드의 소문자 표기를 반환한다.
	 * @details 본문에서 호출하는 주요 처리: name().toLowerCase, name.
	 * @return 카테고리 이름을 Locale.ROOT 기준 소문자로 변환한 URL 코드.
	 */
	public String getType() {
		return name().toLowerCase(Locale.ROOT);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 메뉴 카테고리 코드: URL 카테고리 값을 정규화하여 열거값으로 변환한다.
	 * @details 본문에서 호출하는 주요 처리: fromCode, type.trim().toUpperCase, type.trim.
	 * @param type 요청 유형 또는 검색 조건 코드.
	 * @return 입력값을 정규화한 카테고리. null이면 MAIN을 사용하고 미지원 값은 예외로 거부한다.
	 * @throws IllegalArgumentException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
	 */
	public static MenuCategory fromType(String type) {
		return fromCode(type == null ? "MAIN" : type.trim().toUpperCase(Locale.ROOT));
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 메뉴 카테고리 코드: 지원하는 카테고리 코드에 대응하는 열거값을 반환한다.
	 * @details 본문에서 호출하는 주요 처리: values, category.name().equals, category.name. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param code 변환 또는 확인할 코드.
	 * @return 코드와 이름이 일치하는 카테고리. null 또는 미지원 코드는 IllegalArgumentException으로 거부한다.
	 * @throws IllegalArgumentException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
	 */
	public static MenuCategory fromCode(String code) {
		if (code != null) {
			for (MenuCategory category : values()) {
				if (category.name().equals(code)) {
					return category;
				}
			}
		}
		throw new IllegalArgumentException("Unsupported menu category");
	}
}
