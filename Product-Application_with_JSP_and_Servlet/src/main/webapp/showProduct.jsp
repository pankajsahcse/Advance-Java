<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h1>Show Product</h1>

	<table border="2">
		<tr>
			<th>Product Id</th>
			<th>Product Name</th>
			<th>Product Qty</th>
			<th>Product Price</th>
			<th>Product mfgdate</th>
			<th>Action</th>
		</tr>
		<c:forEach var="prod" items="${plist }">
			<tr>
				<td>${prod.pid }</td>
				<td>${prod.pname }</td>
				<td>${prod.qty }</td>
				<td>${prod.price }</td>
				<td>${prod.mfgdate }</td>
				<td><a href="deleteProduct?id=${prod.pid }">delete</a>/<a
					href="editProduct?id=${prod.pid }">edit</a></td>
			</tr>
		</c:forEach>

	</table>
	<br>
	<a href="addProduct.jsp"><button type="button">Add new Product</button> </a>

</body>
</html>