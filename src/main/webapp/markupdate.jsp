<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Update Marks</title>

<style>
body { font-family: Arial; background: #f5f5f5; }
.box {
    width: 350px;
    margin: 60px auto;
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
    background: orange;
    color: white;
    border: none;
}
</style>

</head>

<body>

<div class="box">
<h2>Update Marks</h2>

<form action="UpdateMarkServlet" method="post">
<input name="id" placeholder="ID">
<input name="name" placeholder="Name">
<input name="subject" placeholder="Subject">
<input name="marks" placeholder="Marks">
<input type="date" name="date">

<button type="submit">Update</button>
</form>

<a href="index.jsp">Back</a>
</div>

</body>
</html>