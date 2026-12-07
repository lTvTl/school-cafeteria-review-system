package org.zerock.service;

import java.util.List;
import org.zerock.domain.BookmarkStatus;
import org.zerock.domain.BookmarkVO;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 메뉴 북마크 계약을 선언하는 인터페이스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다.
 */
public interface BookmarkService {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: add에서 데이터를 추가한다.
     * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @return 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
     */
    BookmarkStatus add(Long menuId);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: 대상 데이터를 삭제한다.
     * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @return 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
     */
    BookmarkStatus remove(Long menuId);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: 메뉴의 현재 북마크 상태를 조회한다.
     * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
     * @param menuId 음식 메뉴 식별번호.
     * @return 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
     */
    BookmarkStatus getStatus(Long menuId);
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 메뉴 북마크: 현재 로그인 사용자의 북마크 목록을 조회한다.
     * @details 구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.
     * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
     */
    List<BookmarkVO> getMyBookmarks();
}
