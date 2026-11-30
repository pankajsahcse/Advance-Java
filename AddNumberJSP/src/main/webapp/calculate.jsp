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
int factorial(int n){
	int f = 1;
	for(int i =1;i<=n;i++){
		f=f*i;
	}
	return f;
}
%>

<%
       int n1=Integer.parseInt(request.getParameter("n1"));
      String btn=request.getParameter("btn");
      //add numbers
      if(btn.equals("add")){
    	  int n2=Integer.parseInt(request.getParameter("n2"));
    	  int sum=n1+n2;
   %> 	  
    	 <h1>Addition : <%=sum %></h1>
 <%
      }else{
    	          int f=factorial(n1);
    	  %>
    	     <h1>Factorial : <%=f %></h1>
<%      }
%>
	

	
</body>
</html>