<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Mark Management System</title>

<style>
body {
    font-family: Arial;
    background: linear-gradient(to right, #4facfe, #00f2fe);
    text-align: center;
}

.container {
    margin-top: 100px;
}

h2 {
    color: white;
}

a {
    display: block;
    width: 200px;
    margin: 15px auto;
    padding: 12px;
    background: white;
    text-decoration: none;
    color: black;
    border-radius: 8px;
    font-weight: bold;
    transition: 0.3s;
}

a:hover {
    background: #333;
    color: white;
}
</style>
</head>

<body>
<div class="container">
    <h2>Mark Management System</h2>

    <a href="markadd.jsp">Add Marks</a>
    <a href="markupdate.jsp">Update Marks</a>
    <a href="markdelete.jsp">Delete Marks</a>
    <a href="DisplayMarksServlet">Display Marks</a>
    <a href="reports.jsp">Reports</a>
</div>
</body>
</html>