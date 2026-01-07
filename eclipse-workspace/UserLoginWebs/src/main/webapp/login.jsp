<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="box">
    <h2>Login</h2>

    <% if ("invalid".equals(request.getParameter("error"))) { %>
        <p class="error">Invalid email or password</p>
    <% } %>

    <form action="<%= request.getContextPath() %>/LoginServlet" method="post">
        <input type="email" name="email" placeholder="Email" required>
        <input type="password" name="password" placeholder="Password" required>
        <button type="submit">Login</button>
    </form>

    <p>
        New user?
        <a href="register.jsp">Register here</a>
    </p>
</div>

</body>
</html>






