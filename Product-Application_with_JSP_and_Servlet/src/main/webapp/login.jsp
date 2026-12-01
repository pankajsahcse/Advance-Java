<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

  <h1>Login Form</h1>

    <form action="LoginServlet" method="post">

        <label for="uname">Enter Username:</label>
        <input type="text" id="uname" name="uname" required>

        <br><br>

        <label for="passwd">Enter Password:</label>
        <input type="password" id="passwd" name="passwd" required>

        <br><br>

        <button type="submit">Login</button>
        <button type="reset">Reset</button>

    </form>

</body>
</html>