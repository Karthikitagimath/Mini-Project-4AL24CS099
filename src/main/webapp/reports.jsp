<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Reports</title>

<style>
body { font-family: Arial; background: #eef; }
.box {
    width: 300px;
    margin: 100px auto;
    padding: 20px;
    background: white;
    border-radius: 10px;
}
input, button {
    width: 100%;
    padding: 8px;
    margin: 8px 0;
}
button {
    background: blue;
    color: white;
    border: none;
}
</style>

</head>

<body>

<div class="box">
<h2>Generate Report</h2>

<form action="ReportServlet" method="post">
<input name="marks" placeholder="Marks Above">
<input name="subject" placeholder="Subject">
<input name="top" placeholder="Top N">

<button type="submit">Generate</button>
</form>

<a href="index.jsp">Back</a>
</div>

</body>
</html>