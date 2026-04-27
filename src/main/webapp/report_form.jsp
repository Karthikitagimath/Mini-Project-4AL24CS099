<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Generate Report</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: linear-gradient(to right, #43cea2, #185a9d);
    margin: 0;
    padding: 0;
}

.container {
    width: 350px;
    margin: 100px auto;
    background: white;
    padding: 25px;
    border-radius: 12px;
    box-shadow: 0 0 15px rgba(0,0,0,0.3);
}

h2 {
    text-align: center;
    margin-bottom: 20px;
}

input {
    width: 100%;
    padding: 10px;
    margin: 10px 0;
    border-radius: 6px;
    border: 1px solid #ccc;
}

button {
    width: 100%;
    padding: 10px;
    background: #185a9d;
    color: white;
    border: none;
    border-radius: 6px;
    font-size: 16px;
    cursor: pointer;
}

button:hover {
    background: #0f3d73;
}

a {
    display: block;
    text-align: center;
    margin-top: 15px;
    text-decoration: none;
    color: #333;
}
</style>

<script>
function validate() {
    let marks = document.f.marks.value.trim();
    let top = document.f.top.value.trim();

    if(marks !== "" && isNaN(marks)){
        alert("Marks must be a number");
        return false;
    }

    if(top !== "" && isNaN(top)){
        alert("Top N must be a number");
        return false;
    }

    return true;
}
</script>

</head>

<body>

<div class="container">

<h2>Generate Report</h2>

<form name="f" action="ReportServlet" method="post" onsubmit="return validate()">

<input type="text" name="marks" placeholder="Marks Above (optional)">
<input type="text" name="subject" placeholder="Subject (optional)">
<input type="text" name="top" placeholder="Top N Students (optional)">

<button type="submit">Generate Report</button>

</form>

<a href="index.jsp">⬅ Back to Home</a>

</div>

</body>
</html>