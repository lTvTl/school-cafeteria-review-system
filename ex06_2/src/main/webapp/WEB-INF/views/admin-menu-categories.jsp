<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@include file="includes/header.jsp"%>
<link href="<c:url value='/resources/css/admin.css'/>" rel="stylesheet">
<main class="admin-page category-management" lang="ko">
    <h1 class="page-header">${weekTitle} 메뉴 분류</h1>
    <p>${period} · 첫 제공일 기준입니다. 여러 번 제공되는 메뉴는 한 번만 분류하면 됩니다.</p>
    <c:if test="${not empty categoryMessage}"><p class="alert alert-info" role="status"><c:out value="${categoryMessage}"/></p></c:if>
    <c:if test="${empty days}"><p>확인할 메뉴가 없습니다.</p></c:if>
    <c:forEach items="${days}" var="day">
        <section class="classification-day">
        <h2><c:out value="${day.key}"/></h2>
        <c:forEach items="${day.value}" var="menu">
        <form method="post" action="<c:url value='/admin/menu-categories/${menu.menuId}'/>" class="classification-row">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
            <label for="category-${menu.menuId}"><c:out value="${menu.menuName}"/><small><c:out value="${menu.servings}"/></small></label>
            <select class="form-control" id="category-${menu.menuId}" name="category">
                <c:forEach items="${options}" var="option">
                    <option value="${option}" ${option == 'ETC' ? 'selected' : ''}><c:out value="${option.label}"/></option>
                </c:forEach>
            </select>
            <button type="submit" class="btn btn-primary">확정</button>
        </form>
    </c:forEach>
        </section>
    </c:forEach>
</main>
<%@include file="includes/footer.jsp"%>
