<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Bank Login</title>

<link rel="stylesheet" href="Css/Styal.css">

</head>

<body>

<div class="main">

    <!-- Left Side Start -->
    <div class="left">

        <div class="logo">🏦</div>

        <h1>My Banking System</h1>

        <h3>Safe Banking</h3>

        <p>Secure • Fast • Reliable</p>

    </div>
    <!-- Left Side End -->


    <!-- Right Side Start -->
    <div class="right">

        <h2>Welcome Back</h2>

        <form action="login" method="post">

            <input type="email"
                   name="email"
                   placeholder="Enter Email"
                   required>

            <input type="password"
                   name="password"
                   placeholder="Enter Password"
                   required>

            <button type="submit">
                LOGIN
            </button>

        </form>

        <p>
            Don't have an account?
            <a href="register.jsp">Register</a>
        </p>

    </div>
    <!-- Right Side End -->

</div>

</body>

</html>