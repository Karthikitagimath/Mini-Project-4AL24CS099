<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Delete Marks</title>

<style>
body { font-family: Arial; background: #eee; }
.box {
    width: 300px;
    margin: 100px auto;
    padding: 20px;
    background: white;
    text-align: center;
    border-radius: 10px;
}
input, button {
    width: 100%;
    padding: 10px;
    margin: 10px 0;
}
button { background: red; color: white; border: none; }
</style>

</head>

<body>

<div class="box">
<h2>Delete Record</h2>

<form action="DeleteMarkServlet" method="post">
<input type="text" name="id" placeholder="Enter ID">
<button type="submit">Delete</button>
</form>

<a href="index.jsp">Back</a>
</div>

</body>
</html>