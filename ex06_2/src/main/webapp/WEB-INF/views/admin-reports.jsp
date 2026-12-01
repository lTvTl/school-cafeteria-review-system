<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@include file="includes/header.jsp"%>
<main class="container-fluid">
<h1 class="page-header">신고 목록</h1>
<c:choose><c:when test="${empty reports}"><p>접수된 신고가 없습니다.</p></c:when>
<c:otherwise><div class="table-responsive"><table class="table">
<thead><tr><th>접수 일시</th><th>신고 대상</th><th>신고자 ID</th><th>사유</th><th>상세 내용</th></tr></thead>
<tbody><c:forEach items="${reports}" var="r"><tr>
<td><c:out value="${r.REGDATE}"/></td>
<td><a href="<c:url value='/admin/reports/${r.TARGET_TYPE}/${r.TARGET_ID}'/>"><c:out value="${requestScope[r.TARGET_TYPE]}"/> #${r.TARGET_ID}</a></td>
<td><c:out value="${r.REPORTER}"/></td><td><c:out value="${r.REASON}"/></td>
<td style="white-space:pre-wrap;overflow-wrap:anywhere"><c:out value="${r.DETAIL}"/></td>
</tr></c:forEach></tbody></table></div></c:otherwise></c:choose>
</main>
<%@include file="includes/footer.jsp"%>
