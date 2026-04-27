<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*,com.model.*" %>

<!DOCTYPE html>
<html>
<head>
<title>Display Marks</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: linear-gradient(to right, #74ebd5, #9face6);
    margin: 0;
    padding: 0;
    text-align: center;
}

.container {
    width: 85%;
    margin: 50px auto;
    background: white;
    padding: 20px;
    border-radius: 12px;
    box-shadow: 0 0 15px rgba(0,0,0,0.2);
}

h2 {
    margin-bottom: 20px;
}

table {
    width: 100%;
    border-collapse: collapse;
}

th, td {
    padding: 12px;
    border-bottom: 1px solid #ddd;
}

th {
    background: #4CAF50;
    color: white;
}

tr:nth-child(even) {
    background: #f9f9f9;
}

tr:hover {
    background: #f1f1f1;
}

.no-data {
    color: red;
    font-weight: bold;
}

a {
    display: inline-block;
    margin-top: 20px;
    padding: 10px 20px;
    background: #333;
    color: white;
    text-decoration: none;
    border-radius: 6px;
}
</style>

</head>

<body>

<div class="container">

<h2>Student Marks Details</h2>

<table>
<tr>
<th>ID</th>
<th>Name</th>
<th>Subject</th>
<th>Marks</th>
<th>Date</th>
</tr>

<%
List<StudentMark> list = (List<StudentMark>) request.getAttribute("list");

if (list != null && !list.isEmpty()) {
    for (StudentMark s : list) {
%>
<tr>
<td><%= s.getStudentID() %></td>
<td><%= s.getStudentName() %></td>
<td><%= s.getSubject() %></td>
<td><%= s.getMarks() %></td>
<td><%= s.getExamDate() %></td>
</tr>
<%
    }
} else {
%>
<tr>
<td colspan="5" class="no-data">No Data Found</td>
</tr>
<%
}
%>

</table>

<a href="index.jsp">Back to Home</a>

</div>

</body>
</html>