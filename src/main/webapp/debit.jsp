<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Debit Money</title>

<link rel="stylesheet" href="Css/Styal.css">

</head>

<body>
<%
String msg = (String)request.getAttribute("msg");
if(msg != null){
%>

<p style="color:red;
font-size:18px;
font-weight:bold;
text-align:center;">

<%= msg %>

</p>

<%
}
%>

<div class="form-container">

    <div class="form-box">

        <h2>💸 Debit Money</h2>

        <form action="debit" method="post">

            <input
            type="number"
            name="amount"
            placeholder="Enter Amount"
            required>

            <input type="password" name="securityPin" placeholder="Enter pin" required>

            <button type="submit">

                Debit Money

            </button>

        </form>

        <a href="dashboard.jsp" class="back">

            ⬅ Back to Dashboard

        </a>

    </div>

</div>

</body>

</html>