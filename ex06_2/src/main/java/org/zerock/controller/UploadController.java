package org.zerock.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import org.zerock.domain.AttachFileDTO;

import lombok.extern.log4j.Log4j;
import net.coobird.thumbnailator.Thumbnailator;

/**
 * 소스 파일: UploadController.java
 * @brief 첨부파일 업로드, 조회(썸네일), 다운로드 및 삭제를 처리하는 Controller 클래스
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.
 */
@Controller
@Log4j
public class UploadController {

	/** @brief 업로드 파일 저장 루트 경로(기존 값 유지). BoardController의 첨부 삭제도 이 값을 사용한다. */
	public static final String UPLOAD_ROOT = "C:\\upload";

	/** @brief 업로드 가능한 파일 한 개의 최대 크기(5MB). register/modify.jsp의 클라이언트 검사와 같은 값이며 size >= 이 값이면 거부한다.
	 *  web.xml multipart max-file-size(20MB)는 이 값보다 크게 두어, 초과 시 컨테이너 오류 대신 아래 검사가 400과 사유를 응답한다. */
	public static final long MAX_UPLOAD_SIZE = 5242880L;

	/** @brief 업로드 금지 확장자(소문자). register/modify.jsp의 클라이언트 검사와 같은 규칙이다. */
	static final Set<String> BLOCKED_EXTENSIONS = Collections
			.unmodifiableSet(new HashSet<>(Arrays.asList("exe", "sh", "zip", "alz")));

	/**
	 * @brief 업로드 파일 한 개가 서버 규칙(파일명, 크기, 금지 확장자)을 만족하는지 검사한다.
	 * @details 경로 구분자 앞부분은 버리고, 끝의 점·공백(Windows가 무시함)을 제거한 뒤 소문자로 바꿔
	 *          첫 번째 점 뒤의 모든 구간을 확장자로 검사한다. 따라서 .EXE 같은 대소문자 변형과
	 *          a.exe.jpg, a.zip.txt 같은 이중 확장자도 거부한다.
	 * @param file 검사할 업로드 파일. null이면 거부한다.
	 * @return 거부 사유 메시지. 통과하면 null.
	 */
	static String validateUpload(MultipartFile file) {
		if (file == null) {
			return "업로드할 파일이 없습니다.";
		}
		String name = file.getOriginalFilename();
		if (name == null) {
			return "파일 이름이 올바르지 않습니다.";
		}
		name = name.substring(Math.max(name.lastIndexOf('/'), name.lastIndexOf('\\')) + 1);
		while (!name.isEmpty() && (name.endsWith(".") || name.endsWith(" "))) {
			name = name.substring(0, name.length() - 1);
		}
		if (name.isEmpty()) {
			return "파일 이름이 올바르지 않습니다.";
		}
		if (file.getSize() >= MAX_UPLOAD_SIZE) {
			return "파일 사이즈 초과: 파일당 5MB 미만만 업로드할 수 있습니다.";
		}
		String[] parts = name.toLowerCase(Locale.ROOT).split("\\.", -1);
		for (int i = 1; i < parts.length; i++) {
			if (BLOCKED_EXTENSIONS.contains(parts[i].trim())) {
				return "해당 종류의 파일은 업로드할 수 없습니다: " + parts[i].trim();
			}
		}
		return null;
	}

	/** 요청에 포함된 모든 파일을 검사해 첫 번째 거부 사유를 반환한다. 저장 전에 호출해 부분 저장을 막는다. */
	private static String validateAll(MultipartFile[] files) {
		if (files == null) {
			return null;
		}
		for (MultipartFile file : files) {
			String reason = validateUpload(file);
			if (reason != null) {
				return reason;
			}
		}
		return null;
	}

	/**
	 * @brief 기본 폼 방식 업로드 테스트 화면으로 이동한다.
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@GetMapping("/uploadForm") .
	 */
	@GetMapping("/uploadForm")
	public void uploadForm() {

		log.info("upload form");
	}

	/**
	 * @brief 폼 방식의 다중 파일 업로드를 처리한다.
	 * @param uploadFile 업로드된 파일 배열
	 * @param model 뷰 데이터 모델
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@PostMapping("/uploadFormAction") . 본문에서 호출하는 주요 처리: multipartFile.getOriginalFilename, multipartFile.getSize, multipartFile.transferTo, e.getMessage.
	 */
	@PostMapping("/uploadFormAction")
	public void uploadFormPost(MultipartFile[] uploadFile, Model model) {

		String rejected = validateAll(uploadFile);
		if (rejected != null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, rejected);
		}

		String uploadFolder = UPLOAD_ROOT;

		for (MultipartFile multipartFile : uploadFile) {

			log.info("-------------------------------------");
			log.info("Upload File Name: " + multipartFile.getOriginalFilename());
			log.info("Upload File Size: " + multipartFile.getSize());

			File saveFile = new File(uploadFolder, multipartFile.getOriginalFilename());

			try {
				multipartFile.transferTo(saveFile);
			} catch (Exception e) {
				log.error(e.getMessage());
			} // end catch
		} // end for

	}

	/**
	 * @brief Ajax 방식 파일 업로드 화면으로 이동한다.
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@GetMapping("/uploadAjax") . 메서드 인가 조건: "isAuthenticated()".
	 */
	@PreAuthorize("isAuthenticated()")
	@GetMapping("/uploadAjax")
	public void uploadAjax() {
		log.info("upload ajax");
	}
	
	/**
	 * @brief 오늘 날짜 기준의 폴더 경로(yyyy/MM/dd) 문자열을 생성한다.
	 * @return 날짜별 폴더 경로 문자열
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: sdf.format, str.replace.
	 */
	private String getFolder() {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		Date date = new Date();

		String str = sdf.format(date);

		return str.replace("-", File.separator);
	}

	/**
	 * @brief 대상 파일이 이미지 파일인지 MIME 타입을 검사한다.
	 * @param file 검사할 파일 객체
	 * @return 이미지 여부 (true: 이미지, false: 일반 파일)
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details 본문에서 호출하는 주요 처리: Files.probeContentType, file.toPath, contentType.startsWith, e.printStackTrace.
	 */
	private boolean checkImageType(File file) {

		try {
			String contentType = Files.probeContentType(file.toPath());

			return contentType.startsWith("image");

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return false;
	}
	
	/**
	 * @brief Ajax를 통한 다중 파일 업로드 및 이미지 썸네일 생성을 처리한다.
	 * @param uploadFile 업로드된 파일 배열
	 * @return 업로드된 파일 정보(AttachFileDTO) 목록 ResponseEntity
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@PostMapping(value = "/uploadAjaxAction", produces = MediaType.APPLICATION_JSON_UTF8_VALUE) . 메서드 인가 조건: "isAuthenticated()". 본문에서 호출하는 주요 처리: getFolder, uploadPath.exists, uploadPath.mkdirs, multipartFile.getOriginalFilename, uploadFileName.substring, uploadFileName.lastIndexOf, attachDTO.setFileName, UUID.randomUUID 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 */
	@PreAuthorize("isAuthenticated()")
	@PostMapping(value = "/uploadAjaxAction", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
	@ResponseBody
	public ResponseEntity<?> uploadAjaxPost(MultipartFile[] uploadFile) {

		String rejected = validateAll(uploadFile);
		if (rejected != null) {
			log.warn("upload rejected: " + rejected);
			return new ResponseEntity<>(Collections.singletonMap("message", rejected), HttpStatus.BAD_REQUEST);
		}

		List<AttachFileDTO> list = new ArrayList<>();
		String uploadFolder = UPLOAD_ROOT;

		String uploadFolderPath = getFolder();
		// make folder --------
		File uploadPath = new File(uploadFolder, uploadFolderPath);

		if (uploadPath.exists() == false) {
			uploadPath.mkdirs();
		}
		// make yyyy/MM/dd folder

		for (MultipartFile multipartFile : uploadFile) {

			AttachFileDTO attachDTO = new AttachFileDTO();

			String uploadFileName = multipartFile.getOriginalFilename();

			// IE has file path
			uploadFileName = uploadFileName.substring(uploadFileName.lastIndexOf("\\") + 1);
			log.info("only file name: " + uploadFileName);
			attachDTO.setFileName(uploadFileName);

			UUID uuid = UUID.randomUUID();

			uploadFileName = uuid.toString() + "_" + uploadFileName;

			try {
				File saveFile = new File(uploadPath, uploadFileName);
				multipartFile.transferTo(saveFile);

				attachDTO.setUuid(uuid.toString());
				attachDTO.setUploadPath(uploadFolderPath);

				// check image type file
				if (checkImageType(saveFile)) {

					attachDTO.setImage(true);

					FileOutputStream thumbnail = new FileOutputStream(new File(uploadPath, "s_" + uploadFileName));

					Thumbnailator.createThumbnail(multipartFile.getInputStream(), thumbnail, 100, 100);

					thumbnail.close();
				}

				// add to List
				list.add(attachDTO);

			} catch (Exception e) {
				e.printStackTrace();
			}

		} // end for
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	/**
	 * @brief 업로드된 이미지(썸네일 또는 원본)의 바이트 데이터를 반환한다.
	 * @param fileName 경로가 포함된 파일명
	 * @return 이미지 바이트 배열 ResponseEntity
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@GetMapping("/display") . 본문에서 호출하는 주요 처리: header.add, Files.probeContentType, file.toPath, FileCopyUtils.copyToByteArray, e.printStackTrace.
	 */
	@GetMapping("/display")
	@ResponseBody
	public ResponseEntity<byte[]> getFile(String fileName) {

		log.info("fileName: " + fileName);

		File file = new File(UPLOAD_ROOT + "\\" + fileName);

		log.info("file: " + file);

		ResponseEntity<byte[]> result = null;

		try {
			HttpHeaders header = new HttpHeaders();

			header.add("Content-Type", Files.probeContentType(file.toPath()));
			result = new ResponseEntity<>(FileCopyUtils.copyToByteArray(file), header, HttpStatus.OK);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;
	}

	/**
	 * @brief 첨부파일을 원본 파일명으로 다운로드한다.
	 * @param userAgent 브라우저 판별을 위한 User-Agent 헤더
	 * @param fileName 다운로드할 파일 경로 및 이름
	 * @return 파일 리소스 ResponseEntity
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@GetMapping(value = "/download", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE) . 본문에서 호출하는 주요 처리: resource.exists, resource.getFilename, resourceName.substring, resourceName.indexOf, userAgent.indexOf, URLEncoder.encode(resourceOriginalName, "UTF8").replaceAll, URLEncoder.encode, resourceOriginalName.getBytes 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 */
	@GetMapping(value = "/download", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
	@ResponseBody
	public ResponseEntity<Resource> downloadFile(@RequestHeader("User-Agent") String userAgent, String fileName) {

		Resource resource = new FileSystemResource(UPLOAD_ROOT + "\\" + fileName);

		if (resource.exists() == false) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		String resourceName = resource.getFilename();

		// remove UUID
		String resourceOriginalName = resourceName.substring(resourceName.indexOf("_") + 1);

		HttpHeaders headers = new HttpHeaders();
		try {

			boolean checkIE = (userAgent.indexOf("MSIE") > -1 || userAgent.indexOf("Trident") > -1);

			String downloadName = null;

			if (checkIE) {
				downloadName = URLEncoder.encode(resourceOriginalName, "UTF8").replaceAll("\\+", " ");
			} else {
				downloadName = new String(resourceOriginalName.getBytes("UTF-8"), "ISO-8859-1");
			}

			headers.add("Content-Disposition", "attachment; filename=" + downloadName);

		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}

		return new ResponseEntity<Resource>(resource, headers, HttpStatus.OK);
	}
	

	/**
	 * @brief 서버에 업로드된 파일(이미지의 경우 원본 및 썸네일 포함)을 삭제한다.
	 * @param fileName 삭제할 대상 파일명
	 * @param type 파일 타입 (image 또는 file)
	 * @return 삭제 결과 문자열 ResponseEntity
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @details Spring 요청 매핑: \@PostMapping("/deleteFile") . 메서드 인가 조건: "isAuthenticated()". 본문에서 호출하는 주요 처리: URLDecoder.decode, file.delete, type.equals, file.getAbsolutePath().replace, file.getAbsolutePath, e.printStackTrace. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 */
	@PreAuthorize("isAuthenticated()")
	@PostMapping("/deleteFile")
	@ResponseBody
	public ResponseEntity<String> deleteFile(String fileName, String type) {

		log.info("deleteFile: " + fileName);

		File file;

		try {
			file = new File(UPLOAD_ROOT + "\\" + URLDecoder.decode(fileName, "UTF-8"));

			file.delete();

			if (type.equals("image")) {

				String largeFileName = file.getAbsolutePath().replace("s_", "");

				log.info("largeFileName: " + largeFileName);

				file = new File(largeFileName);

				file.delete();
			}

		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<String>("deleted", HttpStatus.OK);

	}
	

}
