<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register page</title>
<style>
    body{ text-align: center; }
</style>
</head>
<body>
    <c:if test="${not empty error}">
        <p style="color:red;">${error}</p>
    </c:if>
    <h2>Create an account</h2>
    <form action="${pageContext.request.contextPath}/register" method="post">
        <div>Nom: <input type="text" name="nom" value="${param.nom}"></div>
        <div>Prenom: <input type="text" name="prenom" value="${param.prenom}"></div>
        <div>Role: 
            <select name="role">
                <option value="USER">Utilisateur</option>
                <option value="ADMIN">Administrateur</option>
            </select>
        </div>
        <div>Email: <input type="email" name="email" value="${param.email}"></div>
        <div>Password: <input type="password" name="password"></div>
        <button type="submit">create account</button>
    </form>
    <a href="${pageContext.request.contextPath}/login">Login</a>
</body>
</html>