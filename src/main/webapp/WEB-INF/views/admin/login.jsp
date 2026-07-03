<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Admin - BiblioBonsomi</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<main>
    <div class="card" style="max-width:480px;margin:80px auto;">
        <h1>Connexion administrateur</h1>
        <p class="small">Accès réservé à l’administration de Bonsomi.</p>
        <c:if test="${not empty error}">
            <div class="msg err">${error}</div>
        </c:if>
        <form method="post" action="${pageContext.request.contextPath}/admin/login">
            <label>ID</label>
            <input type="text" name="id" required>
            <label>Mot de passe</label>
            <input type="password" name="password" required>
            <div style="margin-top:16px;">
                <button class="btn" type="submit">Se connecter</button>
            </div>
        </form>
    </div>
</main>
</body>
</html>
