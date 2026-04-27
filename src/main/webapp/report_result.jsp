<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*,com.model.*" %>

<!DOCTYPE html>
<html>
<head>
<title>Report Result</title>

<style>
body { font-family: Arial; text-align: center; }

table {
    margin: 30px auto;
    border-collapse: collapse;
    width: 70%;
}

th, td {
    padding: 10px;
    border: 1px solid #ccc;
}

th {
    background: blue;
    color: white;
}
</style>

</head>

<body>

<h2>Report Results</h2>

<table>
<tr>
<th>ID</th><th>Name</th><th>Subject</th><th>Marks</th>
</tr>

<%
List<StudentMark> list=(List<StudentMark>)request.getAttribute("list");

if(list!=null){
for(StudentMark s:list){
%>
<tr>
<td><%=s.getStudentID()%></td>
<td><%=s.getStudentName()%></td>
<td><%=s.getSubject()%></td>
<td><%=s.getMarks()%></td>
</tr>
<% }} %>

</table>

<a href="index.jsp">Back</a>

</body>
</html>