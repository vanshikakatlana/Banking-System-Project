<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Credit Money</title>

<link rel="stylesheet" href="Css/Styal.css">

</head>

<body>

<div class="main">

    <div class="left">

        <div class="logo">🏦</div>

        <h1>My Banking System</h1>

        <h3>Credit Money</h3>

        <p>Secure Banking</p>

    </div>

    <div class="right">

        <h2>Credit Amount</h2>

        <form action="credit" method="post">

            <input
            type="number"
            name="amount"
            placeholder="Enter Amount"
            required>

            <input
            type="password"
            name="securityPin"
            placeholder="Security Pin"
            required>

            <button type="submit">

                Credit Money

            </button>

        </form>

        <br>

        <a href="dashboard.jsp">⬅ Back to Dashboard</a>

    </div>

</div>

</body>
</html>