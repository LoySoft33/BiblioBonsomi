<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard - BiblioBonsomi</title>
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
    <div class="grid">
        <div class="card"><h2>${booksCount}</h2><p>Livres au total</p></div>
        <div class="card"><h2>${availableCount}</h2><p>Livres disponibles</p></div>
        <div class="card"><h2>${requestsCount}</h2><p>Demandes d’emprunt</p></div>
    </div>
</main>
</body>
</html>
