package org.zerock.domain;

import lombok.Data;

/**
 * 소스 파일: AttachFileDTO.java
 * @brief 업로드된 첨부파일 정보를 브라우저로 전달하기 위한 DTO 클래스
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @details 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.
 */
@Data
public class AttachFileDTO {

	/** @brief 원본 파일명
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private String fileName;

	/** @brief 업로드 폴더 경로 (yyyy/MM/dd)
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private String uploadPath;

	/** @brief 첨부파일 고유 식별값 (UUID)
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private String uuid;

	/** @brief 이미지 파일 여부
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 */
	private boolean image;

}
