<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.sql.ResultSet" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Transaction History</title>

<link rel="stylesheet" href="Css/Styal.css">

<style>
table{
    width:90%;
    margin:30px auto;
    border-collapse:collapse;
    background:white;
}

th,td{
    border:1px solid #ddd;
    padding:12px;
    text-align:center;
}

th{
    background:#1565c0;
    color:white;
}

h2{
    text-align:center;
    margin-top:20px;
}

.back{
    display:block;
    width:220px;
    margin:20px auto;
    text-align:center;
    background:#1565c0;
    color:white;
    text-decoration:none;
    padding:10px;
    border-radius:5px;
}
</style>

</head>
<body>

<h2>Transaction History</h2>

<table>

<tr>
    <th>ID</th>
    <th>Type</th>
    <th>Sender</th>
    <th>Receiver</th>
    <th>Amount</th>
    <th>Status</th>
    <th>Date</th>
</tr>

<%
ResultSet rs = (ResultSet)request.getAttribute("transactions");

while(rs != null && rs.next()){
%>

<tr>

<td><%= rs.getInt("transaction_id") %></td>

<td><%= rs.getString("transaction_type") %></td>

<td><%= rs.getLong("sender_account") %></td>

<td><%= rs.getLong("receiver_account") %></td>

<td>₹<%= rs.getDouble("amount") %></td>

<td><%= rs.getString("status") %></td>

<td><%= rs.getTimestamp("transaction_date") %></td>

</tr>

<%
}
%>

</table>

<a href="dashboard.jsp" class="back">Back to Dashboard</a>

</body>
</html>