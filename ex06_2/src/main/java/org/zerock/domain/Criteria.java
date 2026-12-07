package org.zerock.domain;

import org.springframework.web.util.UriComponentsBuilder;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 소스 파일: Criteria.java
 * @brief 게시판 및 댓글의 페이징·검색 조건을 담는 클래스
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 */
@ToString
@Setter
@Getter
public class Criteria {

	/** @brief 현재 페이지 번호
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private int pageNum;

	/** @brief 한 페이지당 출력할 데이터 개수
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private int amount;

	/** @brief 검색 조건 타입 (T: 제목, C: 내용, W: 작성자 조합)
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private String type;

	/** @brief 검색 키워드
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private String keyword;

	/**
	 * @brief 기본 생성자 (1페이지, 10개씩 기본 설정)
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: this.
	 */
	public Criteria() {
		this(1, 10);
	}

	/**
	 * @brief 페이지 번호와 출력 개수를 지정하는 생성자
	 * @param pageNum 페이지 번호
	 * @param amount 페이지당 데이터 개수
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
	 */
	public Criteria(int pageNum, int amount) {
		this.pageNum = pageNum;
		this.amount = amount;
	}

	/**
	 * @brief 검색 조건 문자열을 배열로 분리하여 반환
	 * @return 검색 조건 배열
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: type.split.
	 */
	public String[] getTypeArr() {

		return type == null ? new String[] {} : type.split("");
	}

	/**
	 * @brief 페이징 및 검색 조건을 쿼리 스트링 형태로 생성하여 반환
	 * @return URL 쿼리 스트링
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: UriComponentsBuilder.fromPath("").queryParam("pageNum", this.pageNum).queryParam("amount", this.getAmount()).queryParam("type", this.getType()).queryParam, UriComponentsBuilder.fromPath("").queryParam("pageNum", this.pageNum).queryParam("amount", this.getAmount()).queryParam, UriComponentsBuilder.fromPath("").queryParam("pageNum", this.pageNum).queryParam, UriComponentsBuilder.fromPath("").queryParam, UriComponentsBuilder.fromPath, this.getAmount, this.getType, this.getKeyword 등.
	 */
	public String getListLink() {

		UriComponentsBuilder builder = UriComponentsBuilder.fromPath("")
				.queryParam("pageNum", this.pageNum)
				.queryParam("amount", this.getAmount())
				.queryParam("type", this.getType())
				.queryParam("keyword", this.getKeyword());

		return builder.toUriString();

	}
}
