<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin - Livres</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<header>
    <nav>
        <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/books">Livres</a>
        <a href="${pageContext.request.contextPath}/admin/requests">Demandes</a>
        <a href="${pageContext.request.contextPath}/admin/logout">Déconnexion</a>
    </nav>
</header>
<main>
    <div class="card">
        <h1>Gestion des livres</h1>
        <form method="post" action="${pageContext.request.contextPath}/admin/books" class="card">
            <label>Nouveau livre</label>
            <input type="text" name="titre" required>
            <div style="margin-top:16px;">
                <button class="btn" type="submit">Ajouter</button>
            </div>
        </form>

        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Titre</th>
                <th>Disponible</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${books}" var="book">
                <tr>
                    <td>${book.id}</td>
                    <td>${book.titre}</td>
                    <td>
                        <c:choose>
                            <c:when test="${book.disponible}">
                                <span class="badge ok">OUI</span>
                            </c:when>
                            <c:otherwise>
                                <span class="badge bad">NON</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</main>
</body>
</html>
