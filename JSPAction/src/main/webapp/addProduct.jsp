<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
     <form action="DisplayProduct.jsp">
	
		 <label for="pid">Product id</label>
		 <input type="text" name="pid" id="pid" /><br />
		 
		  <label for="pid">Product name</label>
		   <input	type="text" name="pname" id="pname" /><br /> 
		   
		   <label for="pid">Product	qty</label>
		    <input type="text" name="qty" id="qty" /><br />
		    
		<button type="submit" name="add" id="add" value="add">Add New Product</button>
		
		</form>
</body>
</html>