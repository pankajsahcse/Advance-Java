<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

	<%!
	  public int factorial(int n) {
		int f = 1;
		for (int i = 1; i <= n; i++) {
			f = f * i;
		}
		return f;
	}
	
	%>

	<%
	int n1 = Integer.parseInt(request.getParameter("num1"));
	String btn = request.getParameter("btn");

	if (btn.equals("add")) {
		int n2 = Integer.parseInt(request.getParameter("num2"));
		int ans = n1 + n2;
	%>

	<h2>Dono ka yog : <%=ans%></h2>

	<%
	} else {
		%> 
		<h2> Eska Kram-Gunit ye hota hai : <%= factorial(n1)  %> </h2>
	<%
	}
	%>

</body>
</html>