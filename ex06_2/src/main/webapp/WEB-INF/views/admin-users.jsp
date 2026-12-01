<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@include file="includes/header.jsp"%>
<main class="container-fluid">
    <h1 class="page-header">유저 관리</h1>
    <form method="get" class="form-inline">
        <label for="user-search">회원 검색</label>
        <input id="user-search" class="form-control" type="search" name="q" placeholder="아이디 또는 이름" value="<c:out value='${q}'/>">
        <button class="btn btn-default">검색</button>
    </form>
    <p class="help-block">제한할 작성 항목을 선택하고 저장하세요. 리뷰 제한은 메뉴별 리뷰와 오늘의 학식 리뷰에 함께 적용됩니다.</p>
    <c:if test="${not empty notice}"><p role="status" class="alert alert-success"><c:out value="${notice}"/></p></c:if>
    <div class="table-responsive"><table class="table">
        <thead><tr><th>회원</th><th>권한</th><th>작성 제한</th><th></th></tr></thead>
        <tbody>
        <c:forEach items="${users}" var="u" varStatus="i">
            <tr><td><strong><c:out value="${u.USERNAME}"/></strong><br><c:out value="${u.USERID}"/></td>
                <td><select class="form-control" form="member-${i.index}" name="role" aria-label="회원 권한">
                    <option value="user" ${actor eq u.USERID ? 'disabled' : ''}>일반 사용자</option>
                    <option value="admin" ${u.ADMIN_ROLE eq 'Y' ? 'selected' : ''}>관리자</option>
                </select></td>
                <td><label class="checkbox-inline"><input form="member-${i.index}" type="checkbox" name="board" value="true" ${u.BOARD_WRITE_BLOCKED eq 'Y' ? 'checked' : ''}>게시글</label>
                    <label class="checkbox-inline"><input form="member-${i.index}" type="checkbox" name="reply" value="true" ${u.REPLY_WRITE_BLOCKED eq 'Y' ? 'checked' : ''}>댓글</label>
                    <label class="checkbox-inline"><input form="member-${i.index}" type="checkbox" name="review" value="true" ${u.REVIEW_WRITE_BLOCKED eq 'Y' ? 'checked' : ''}>리뷰</label></td>
                <td><form method="post" id="member-${i.index}" action="<c:url value='/admin/users'/>">
                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                    <input type="hidden" name="userid" value="<c:out value='${u.USERID}'/>">
                    <input type="hidden" name="q" value="<c:out value='${q}'/>"><input type="hidden" name="page" value="${page}">
                    <button class="btn btn-default">저장</button>
                </form></td>
            </tr>
        </c:forEach>
        <c:if test="${empty users}"><tr><td colspan="4">해당하는 회원이 없습니다.</td></tr></c:if>
        </tbody>
    </table></div>
    <nav aria-label="회원 목록 페이지">
        <c:forEach items="이전,다음" var="label"><c:if test="${label eq '이전' ? page gt 1 : more}">
            <c:url var="link" value="/admin/users"><c:param name="q" value="${q}"/><c:param name="page" value="${label eq '이전' ? page-1 : page+1}"/></c:url>
            <a class="btn btn-default" href="<c:out value='${link}'/>">${label}</a>
        </c:if></c:forEach>
    </nav>
</main>
<%@include file="includes/footer.jsp"%>
