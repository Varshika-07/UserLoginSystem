<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
<link rel="stylesheet" href="css/style.css">

<script>
function validateForm() {
    var name = document.forms["regForm"]["name"].value.trim();
    var email = document.forms["regForm"]["email"].value.trim();
    var password = document.forms["regForm"]["password"].value;

    var namePattern = /^[A-Za-z ]+$/;
    var emailPattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
    var passwordPattern = /^(?=.*[A-Za-z])(?=.*\d)(?=.*[@$!%*#?&]).{6,}$/;

    if (!namePattern.test(name)) {
        alert("Name must contain only alphabets");
        return false;
    }

    if (!emailPattern.test(email)) {
        alert("Enter a valid email (example@gmail.com)");
        return false;
    }

    if (!passwordPattern.test(password)) {
        alert("Password must contain letters, numbers & special character (min 6)");
        return false;
    }

    return true;
}
</script>
</head>

<body>

<div class="box">
    <h2>Register</h2>

    <form name="regForm" action="RegisterServlet" method="post" onsubmit="return validateForm()">
        <input type="text" name="name" placeholder="Name" required>
        <input type="email" name="email" placeholder="Email" required>
        <input type="password" name="password" placeholder="Password" required>
        <button type="submit">Register</button>
    </form>

    <p>
        Already have an account?
        <a href="login.jsp">Login</a>
    </p>
</div>

</body>
</html>


