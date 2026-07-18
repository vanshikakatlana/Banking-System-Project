<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Create Account</title>

<link rel="stylesheet" href="Css/Styal.css">

</head>

<body>

<div class="main">

    <div class="left">

        <div class="logo">🏦</div>

        <h1>My Banking System</h1>

        <h3>Create Your Account</h3>

        <p>Fast • Secure • Reliable</p>

    </div>

    <div class="right">

        <h2>Register</h2>

        <form action="register" method="post">

            <input
            type="text"
            name="fullName"
            placeholder="Full Name"
            required>

            <input
            type="email"
            name="email"
            placeholder="Email"
            required>

            <input
            type="password"
            name="password"
            placeholder="Password"
            required>
            
            <input
             type="number"
              name="balance"
             placeholder="Initial Balance"
              required>

<input
type="password"
name="securityPin"
placeholder="Security Pin"
maxlength="4"
required>

            <button type="submit">

                Register

            </button>

        </form>

        <p>

            Already have an account?

            <a href="login.jsp">

                Login

            </a>

        </p>

    </div>

</div>

</body>

</html>