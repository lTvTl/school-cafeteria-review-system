package org.zerock.service;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.zerock.domain.MenuCategory;
import org.zerock.domain.MenuVO;
import org.zerock.mapper.MenuMapper;

import lombok.Setter;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 음식 메뉴 조회 처리를 담당하는 서비스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다. 구현 인터페이스: MenuService.
 * @see org.zerock.mapper.MenuMapper
 */
@Service
public class MenuServiceImpl implements MenuService {

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief mapper: MenuMapper 처리 의존 객체.
	 */
	@Setter(onMethod_ = @Autowired)
	private MenuMapper mapper;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: 목록을 조회한다.
	 * @details 본문에서 호출하는 주요 처리: mapper.getList.
	 * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
	 */
	@Override
	public List<MenuVO> getList() {
		return mapper.getList();
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: getListByCategory에서 지정 조건에 맞는 목록을 조회한다.
	 * @details 본문에서 호출하는 주요 처리: MenuCategory.fromCode, SecurityContextHolder.getContext().getAuthentication, SecurityContextHolder.getContext, auth.isAuthenticated, auth.getName, mapper.getListByCategory. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다.
	 * @param category 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC).
	 * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
	 */
	@Override
	public List<MenuVO> getListByCategory(String category) {
		return getListByCategory(category, null);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: 카테고리와 메뉴명 검색어로 목록을 조회한다.
	 * @details 검색어는 앞뒤 공백을 제거하고 {@value #MAX_KEYWORD_LENGTH}자로 자른 뒤 LIKE 와일드카드(\\, %, _)를 이스케이프해 매퍼에 전달한다. 비어 있으면 검색 조건 없이 조회한다.
	 * @param category 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC).
	 * @param keyword 메뉴명 검색어.
	 * @return 조건에 해당하는 데이터 목록.
	 */
	@Override
	public List<MenuVO> getListByCategory(String category, String keyword) {
		MenuCategory.fromCode(category);
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String userid = auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken ? null : auth.getName();
		return mapper.getListByCategory(category, userid, escapeLike(keyword));
	}

	/** 검색어 최대 길이. */
	static final int MAX_KEYWORD_LENGTH = 50;

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 검색어를 정규화하고 LIKE 특수문자를 이스케이프한다(이스케이프 문자는 역슬래시).
	 * @param keyword 원본 검색어.
	 * @return 이스케이프된 검색어. null 또는 공백이면 null.
	 */
	static String escapeLike(String keyword) {
		if (keyword == null) {
			return null;
		}
		String trimmed = keyword.trim();
		if (trimmed.isEmpty()) {
			return null;
		}
		if (trimmed.length() > MAX_KEYWORD_LENGTH) {
			trimmed = trimmed.substring(0, MAX_KEYWORD_LENGTH);
		}
		return trimmed.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: 단건 정보를 조회한다.
	 * @details 본문에서 호출하는 주요 처리: mapper.read. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param menuId 음식 메뉴 식별번호.
	 * @return 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
	 * @throws IllegalArgumentException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
	 */
	@Override
	public MenuVO get(Long menuId) {
		if (menuId == null || menuId <= 0) {
			throw new IllegalArgumentException("Menu ID must be positive");
		}
		return mapper.read(menuId);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: getCountByCategory에서 조건에 맞는 건수 또는 존재 여부를 조회한다.
	 * @details 본문에서 호출하는 주요 처리: MenuCategory.fromCode, mapper.getCountByCategory.
	 * @param category 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC).
	 * @return countByCategory 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
	 */
	@Override
	public int getCountByCategory(String category) {
		MenuCategory.fromCode(category);
		return mapper.getCountByCategory(category);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 음식 메뉴 조회: getBookmarkedListByUserid에서 대상 정보를 조회한다.
	 * @details 본문에서 호출하는 주요 처리: userid.trim().isEmpty, userid.trim, Collections.emptyList, mapper.getBookmarkedListByUserid. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param userid 회원 식별 아이디.
	 * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
	 */
	@Override
	public List<MenuVO> getBookmarkedListByUserid(String userid) {
		if (userid == null || userid.trim().isEmpty()) {
			return Collections.emptyList();
		}
		return mapper.getBookmarkedListByUserid(userid.trim());
	}
}
