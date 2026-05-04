<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login page</title>
<style>
    body{ text-align: center; }
</style>
</head>
<body>
    <c:if test="${not empty error}">
        <p style="color:red;">${error}</p>
    </c:if>
    <h2>Login to your app</h2>
    <form action="${pageContext.request.contextPath}/login" method="post">
        <div>Email: <input type="email" name="email" value="${param.email}"></div>
        <div>Password: <input type="password" name="password"></div>
        <button type="submit">login</button>
    </form>
    <a href="${pageContext.request.contextPath}/register">Register if you have an account</a>
</body>
</html>