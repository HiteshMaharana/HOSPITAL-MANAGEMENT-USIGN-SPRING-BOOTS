<html>
<body>
<h2>Hello World!</h2>
</body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Library Management System</title>

<style>

body{
    font-family: Arial;
    background:#f4f4f4;
    text-align:center;
    margin-top:100px;
}

.container{
    background:white;
    width:400px;
    margin:auto;
    padding:30px;
    border-radius:10px;
    box-shadow:0px 0px 10px gray;
}

h1{
    margin-bottom:30px;
}

a{
    display:block;
    padding:12px;
    margin:10px;
    text-decoration:none;
    background:#007bff;
    color:white;
    border-radius:5px;
}

a:hover{
    background:#0056b3;
}

</style>

</head>
<body>

<div class="container">

<h1>📚 Library Management System</h1>

<a href="login.jsp">User Login</a>

<a href="login.jsp">Admin Login</a>

<a href="login.jsp">Super Admin Login</a>

<a href="book">View Books</a>

</div>

</body>
</html>