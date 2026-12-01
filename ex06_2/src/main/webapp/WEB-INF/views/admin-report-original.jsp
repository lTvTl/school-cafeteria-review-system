<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@include file="includes/header.jsp"%>
<main class="container-fluid">
<h1 class="page-header">${target.label} 원문</h1>
<c:choose><c:when test="${empty original}"><p>삭제되었거나 존재하지 않는 글입니다.</p></c:when>
<c:otherwise><c:if test="${not empty original.BNO}"><p><a href="<c:url value='/board/get?bno=${original.BNO}'/>">댓글이 달린 게시글 보기</a></p></c:if><h2><c:out value="${original.TITLE}"/></h2>
<p>작성자 <c:out value="${original.USERID}"/><c:if test="${not empty original.STAR_SCORE}"> · 별점 <c:out value="${original.STAR_SCORE}"/> / 5</c:if></p>
<p style="white-space:pre-wrap"><c:out value="${original.REVIEW_TEXT}"/></p>
</c:otherwise></c:choose><a href="<c:url value='/admin/reports'/>">신고 목록으로</a>
</main>
<%@include file="includes/footer.jsp"%>
