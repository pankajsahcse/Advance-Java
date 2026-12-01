<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Count</title>
</head>
<body>
	<c:forEach var="i" begin="1" end="5">
        ${i}
    </c:forEach>

	<br>


	<c:set var="i" value='<%=request.getParameter("n1")%>'></c:set>
	<c:set var="j" value='${param.n1}'></c:set>
	<br>

	<c:out value="${i}"></c:out>
	<c:out value="${j}"></c:out>


	<c:if test="${i>=5}">
		<h2>i is greater than 5</h2>
	</c:if>

	<c:choose>
		<c:when test="${i==1 }">Monday</c:when>
		<c:when test="${i==2 }">Tuesday</c:when>
		<c:when test="${i==3 }">Wednesday</c:when>
		<c:otherwise>Sunday</c:otherwise>
	</c:choose>
</body>
</html>
