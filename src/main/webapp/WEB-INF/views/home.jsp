<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>BiblioBonsomi - Accueil</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<header>
    <nav>
        <a href="${pageContext.request.contextPath}/home">Accueil</a>
        <a href="${pageContext.request.contextPath}/books">Livres</a>
        <a href="${pageContext.request.contextPath}/borrow">Emprunter</a>
        <a href="${pageContext.request.contextPath}/my-requests">Mes emprunts</a>
        <a href="${pageContext.request.contextPath}/admin/login">Admin</a>
    </nav>
</header>
<main>
    <div class="card">
        <h1>Bienvenue dans BiblioBonsomi</h1>
        <p class="small">Gestion des livres et des emprunts de l’école Bonsomi.</p>
        <p>
            <a class="btn" href="${pageContext.request.contextPath}/books">Voir les livres disponibles</a>
        </p>
    </div>
</main>
</body>
</html>
