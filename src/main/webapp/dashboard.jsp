<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="in.sp.backend.Accounts" %>

<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>Dashboard</title>

<link rel="stylesheet" href="Css/Styal.css">

</head>

<body>
<%
String email = (String) session.getAttribute("email");

if(email == null){
    response.sendRedirect("login.jsp");
    return;
}

Class.forName("com.mysql.cj.jdbc.Driver");

Connection connection = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/banking_system",
        "root",
        "PHW#84#jeor");

Accounts accounts = new Accounts(connection);

String fullName = accounts.getFullName(email);

long accountNumber = accounts.getAccount_number(email);

double balance = accounts.getBalance(accountNumber);
%>

<div class="dashboard">

<div class="header">
<h1>My Banking System</h1>
<a href="logout" class="logout">Logout</a>
</div>

<div class="profile-card">
<h2>Welcome, <%= fullName %></h2>
<p><b>Account Number :</b> <%= accountNumber %></p>
<p><b>Current Balance :</b> ₹<%= balance %></p>
</div>

<div class="cards">

<a href="credit.jsp" class="card">
<h3>Credit Money</h3>
</a>

<a href="debit.jsp" class="card">
<h3>Debit Money</h3>
</a>

<a href="transfer.jsp" class="card">
<h3>Transfer Money</h3>
</a>

<a href="balance.jsp" class="card">
<h3>Check Balance</h3>
</a>

<a href="history" class="card history">
    <h3>Transaction History</h3>
</a>

</div>

</div>

</body>
</html>