<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<%
	int pid = Integer.parseInt(request.getParameter("pid"));
	String name = request.getParameter("pname");
	int qty = Integer.parseInt(request.getParameter("qty"));
	%>

	<%--   	// Product p=new Product(pid,pname,qty) --%>


	<jsp:useBean id="ps" class="com.model.Product"></jsp:useBean>

	<jsp:setProperty property="pid" name="ps" value="<%=pid%>" />
	<jsp:setProperty property="pname" name="ps" value="<%=name%>" />
	<jsp:setProperty property="qty" name="ps" value="<%=qty%>" />

	<%--   <jsp:setProperty property="*" name="ps"/> --%>


	<h2>DISPLAY HOGI AB</h2>

	<jsp:getProperty property="pid" name="ps"></jsp:getProperty><br />
	<jsp:getProperty property="pname" name="ps"></jsp:getProperty><br />
	<jsp:getProperty property="qty" name="ps"></jsp:getProperty><br />

</body>
</html>