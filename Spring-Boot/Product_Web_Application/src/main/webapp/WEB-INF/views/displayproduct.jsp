<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

		<h1>Welcome to Product Application</h1>

		<table border='2'>
				<tr>
						<th>Product id</th>
						<th>Product Name</th>
						<th>Quantity</th>
						<th>Price</th>
						<th>mfgdate</th>
						<th>action</th>

				</tr>
				<c:forEach var="prod" items="${plist}">
						<tr>
								<td>${prod.pid}</td>
								<td>${prod.pname}</td>
								<td>${prod.qty}</td>
								<td>${prod.price}</td>
								<td>${prod.mfgdate}</td>
								<td><a href="deleteproduct/${prod.pid}">delete</a>/<a href="editproduct/${prod.pid}">edit</a></td>
						</tr>
				</c:forEach>
		</table>
		<a href="addproduct">Add new product</a>
</body>
</html>