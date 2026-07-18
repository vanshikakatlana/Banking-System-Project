<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Account Balance</title>

<link rel="stylesheet" href="Css/Styal.css">

</head>

<body>

<div class="dashboard">

    <div class="profile-card">

        <h2>Your Current Balance</h2>

        <h1>₹ <%= request.getAttribute("balance") %></h1>

        <br>

        <a href="dashboard.jsp" class="logout">Back to Dashboard</a>

    </div>

</div>

</body>
</html>