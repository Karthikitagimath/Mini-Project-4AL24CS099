<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Add Marks</title>

<style>
body {
    font-family: Arial;
    background: #f2f2f2;
}

.form-box {
    width: 350px;
    margin: 80px auto;
    padding: 25px;
    background: white;
    border-radius: 10px;
    box-shadow: 0 0 10px gray;
}

input {
    width: 100%;
    padding: 8px;
    margin: 8px 0;
}

button {
    width: 100%;
    padding: 10px;
    background: #4CAF50;
    color: white;
    border: none;
}

a {
    display: block;
    text-align: center;
    margin-top: 10px;
}
</style>

<script>
function validate() {
    let id = document.f.id.value.trim();
    let marks = document.f.marks.value.trim();

    if(isNaN(id) || isNaN(marks)){
        alert("ID & Marks must be numbers");
        return false;
    }

    if(marks < 0 || marks > 100){
        alert("Marks must be 0-100");
        return false;
    }

    return true;
}
</script>

</head>

<body>

<div class="form-box">
<h2>Add Student Marks</h2>

<form name="f" action="AddMarkServlet" method="post" onsubmit="return validate()">

<input type="text" name="id" placeholder="Student ID" required>
<input type="text" name="name" placeholder="Name" required>
<input type="text" name="subject" placeholder="Subject" required>
<input type="text" name="marks" placeholder="Marks" required>
<input type="date" name="date" required>

<button type="submit">Add Marks</button>

</form>

<a href="index.jsp">Back</a>
</div>

</body>
</html>