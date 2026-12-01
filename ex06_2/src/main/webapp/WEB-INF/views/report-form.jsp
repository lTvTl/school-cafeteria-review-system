<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@include file="includes/header.jsp"%>
<main class="container-fluid">
<h1 class="page-header">${target.label} 신고</h1>
<c:if test="${not empty notice}"><p role="status"><c:out value="${notice}"/></p></c:if>
<c:if test="${not finished}">
<form method="post" action="<c:url value='/reports/${target}/${id}'/>" style="max-width:36em">
    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
    <div class="form-group"><label for="reason">신고 사유</label>
        <select class="form-control" id="reason" name="reason" required>
            <option value="">사유 선택</option>
            <c:forEach items="${reasons}" var="item"><option><c:out value="${item}"/></option></c:forEach>
        </select>
    </div>
    <div id="other-reason" class="form-group"><label for="detail">기타 사유 (최대 500자)</label>
        <textarea class="form-control" id="detail" name="detail" rows="4" maxlength="500"></textarea>
    </div>
    <p>신고자 정보는 관리자만 확인할 수 있습니다.</p>
    <button class="btn btn-primary" type="submit">신고 접수</button>
</form>
<script>
(function () {
    var reason = document.getElementById('reason');
    function updateDetail() {
        var other = reason.value === '기타';
        document.getElementById('other-reason').hidden = !other;
        document.getElementById('detail').required = other;
    }
    reason.addEventListener('change', updateDetail);
    updateDetail();
})();
</script>
</c:if>
</main>
<%@include file="includes/footer.jsp"%>
