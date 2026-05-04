<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome</title>
<style>
    body{ text-align: center; }
    .btn { display: block; color: #ffffff; margin: 0 auto 30px auto; padding: 15px 20px; width: 150px; text-decoration: none; }
    .login { background-color: #337ab7; }
    .register { background-color: #5cb85c; }
</style>
</head>
<body>
    <h2>Welcome to TP6</h2>
    <a href="${pageContext.request.contextPath}/login" class="btn login">Login</a>
    <a href="${pageContext.request.contextPath}/register" class="btn register">Register</a>
</body>
</html>