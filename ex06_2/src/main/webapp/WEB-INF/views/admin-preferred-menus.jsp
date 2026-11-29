<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@include file="includes/header.jsp"%>
<link href="<c:url value='/resources/css/admin.css'/>" rel="stylesheet">
<main class="admin-page" lang="ko">
    <h1 class="page-header">선호 메뉴</h1>
    <form class="classification-row preference-filters" method="get">
        <label>카테고리
            <select class="form-control" name="category">
                <option value="">전체</option>
                <c:forEach items="${categories}" var="item"><option value="${item}" ${item == category ? 'selected' : ''}>${item.label}</option></c:forEach>
            </select>
        </label>
        <label>평균 별점
            <select class="form-control" name="band">
                <option value="">전체</option>
                <c:forEach begin="0" end="4" var="i"><option value="${5-i}" ${band == 5-i ? 'selected' : ''}>${5-i}점대</option></c:forEach>
            </select>
        </label>
        <label>정렬
            <select class="form-control" name="sort">
                <option value="recent" ${sort == 'recent' ? 'selected' : ''}>최근 제공순</option>
                <option value="name" ${sort == 'name' ? 'selected' : ''}>가나다순</option>
                <option value="bookmarks" ${sort == 'bookmarks' ? 'selected' : ''}>북마크순</option>
            </select>
        </label>
        <label>페이지당 메뉴
            <select class="form-control" name="size">
                <c:forTokens items="10,20,50" delims="," var="n"><option value="${n}" ${size == n ? 'selected' : ''}>${n}개</option></c:forTokens>
            </select>
        </label>
        <button class="btn btn-primary" type="submit">조회</button>
    </form>
    <p>총 ${total}개</p>
    <div class="table-responsive"><table class="table table-striped">
        <caption class="sr-only">메뉴별 평균 별점과 북마크 수</caption>
        <thead><tr><th>메뉴명</th><th>카테고리</th><th>평균 별점</th><th>북마크 수</th><th>최근 제공일</th></tr></thead>
        <tbody>
            <c:forEach items="${menus}" var="menu"><tr>
                <td><c:out value="${menu.menuName}"/></td><td>${menu.categoryLabel}</td>
                <td><c:choose><c:when test="${empty menu.avgRating}">평가 없음</c:when><c:otherwise><fmt:formatNumber value="${menu.avgRating}" pattern="0.00"/>점</c:otherwise></c:choose></td>
                <td>${menu.bookmarkCnt}</td><td><c:choose><c:when test="${empty menu.lastServed}">—</c:when><c:otherwise><fmt:formatDate value="${menu.lastServed}" pattern="yyyy.MM.dd"/></c:otherwise></c:choose></td>
            </tr></c:forEach>
            <c:if test="${empty menus}"><tr><td colspan="5">조건에 맞는 메뉴가 없습니다.</td></tr></c:if>
        </tbody>
    </table></div>
    <c:if test="${pages > 1}">
        <c:url var="pageUrl" value="/admin/preferred-menus">
            <c:param name="sort" value="${sort}"/><c:param name="size" value="${size}"/>
            <c:if test="${not empty category}"><c:param name="category" value="${category}"/></c:if>
            <c:if test="${not empty band}"><c:param name="band" value="${band}"/></c:if>
        </c:url>
        <nav aria-label="선호 메뉴 페이지" class="text-center">
            <c:if test="${page > 1}"><a class="btn btn-default" href="<c:out value='${pageUrl}'/>&amp;page=${page-1}">이전</a></c:if>
            <span>${page} / ${pages} 페이지</span>
            <c:if test="${page < pages}"><a class="btn btn-default" href="<c:out value='${pageUrl}'/>&amp;page=${page+1}">다음</a></c:if>
        </nav>
    </c:if>
</main>
<%@include file="includes/footer.jsp"%>
