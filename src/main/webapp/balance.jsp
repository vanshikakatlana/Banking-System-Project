<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Check Balance</title>

<link rel="stylesheet" href="Css/Styal.css">

</head>

<body>

<div class="main">

    <div class="left">

        <div class="logo">🏦</div>

        <h1>My Banking System</h1>

        <h3>Check Balance</h3>

        <p>Secure Banking</p>

    </div>

    <div class="right">

        <h2>Check Balance</h2>

        <form action="balance" method="post">

            <input type="password"
                   name="securityPin"
                   placeholder="Enter Security Pin"
                   required>

            <button type="submit">

                Check Balance

            </button>

        </form>

        <br>

        <a href="dashboard.jsp">⬅ Back to Dashboard</a>

    </div>

</div>

</body>
</html>