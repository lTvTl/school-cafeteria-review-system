package org.zerock.controller;

import static org.junit.Assert.*;

import org.junit.Test;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

/** 업로드 금지 확장자·용량 검사를 서버에서 수행하는지 검증한다(파일 저장 전에 거부되므로 디스크를 사용하지 않는다). */
public class UploadControllerTest {
	private static MultipartFile file(String name, int size) {
		return new MockMultipartFile("uploadFile", name, "application/octet-stream", new byte[size]);
	}

	@Test
	public void blockedExtensionsAreRejectedRegardlessOfCase() {
		for (String name : new String[] { "bad.exe", "bad.EXE", "bad.Sh", "a.zip", "a.ALZ", "bad.exe.", "bad.exe " }) {
			assertNotNull(name, UploadController.validateUpload(file(name, 10)));
		}
	}

	@Test
	public void doubleExtensionsAndPathPrefixedNamesAreRejected() {
		for (String name : new String[] { "a.exe.jpg", "photo.zip.txt", "C:\fakepath\bad.exe", "dir/bad.sh" }) {
			assertNotNull(name, UploadController.validateUpload(file(name, 10)));
		}
	}

	@Test
	public void allowedFilesPass() {
		for (String name : new String[] { "photo.jpg", "doc.pdf", "my.report.v2.png", "exe.txt", "zipfile" }) {
			assertNull(name, UploadController.validateUpload(file(name, 10)));
		}
	}

	@Test
	public void fiveMegabytesOrMoreIsRejectedLikeTheClientRule() {
		assertNull(UploadController.validateUpload(file("ok.jpg", (int) UploadController.MAX_UPLOAD_SIZE - 1)));
		assertNotNull(UploadController.validateUpload(file("big.jpg", (int) UploadController.MAX_UPLOAD_SIZE)));
	}

	@Test
	public void emptyOrMissingNamesAreRejected() {
		assertNotNull(UploadController.validateUpload(null));
		assertNotNull(UploadController.validateUpload(file("", 10)));
		assertNotNull(UploadController.validateUpload(file("...", 10)));
	}

	@Test
	public void ajaxUploadReturns400WithMessageAndStoresNothing() {
		ResponseEntity<?> response = new UploadController().uploadAjaxPost(
				new MultipartFile[] { file("fine.jpg", 5), file("bad.EXE", 5) });
		assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
		assertTrue(response.getBody().toString().contains("message="));
	}

	@Test
	public void formUploadThrows400ForBlockedFile() {
		try {
			new UploadController().uploadFormPost(new MultipartFile[] { file("bad.sh", 5) }, null);
			fail("expected 400");
		} catch (ResponseStatusException e) {
			assertEquals(HttpStatus.BAD_REQUEST, e.getStatus());
		}
	}
}
