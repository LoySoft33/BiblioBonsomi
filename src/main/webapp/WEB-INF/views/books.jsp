<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>BiblioBonsomi - Livres</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<header>
    <nav>
        <a href="${pageContext.request.contextPath}/home">Accueil</a>
        <a href="${pageContext.request.contextPath}/books">Livres</a>
        <a href="${pageContext.request.contextPath}/borrow">Emprunter</a>
        <a href="${pageContext.request.contextPath}/my-requests">Mes emprunts</a>
    </nav>
</header>
<main>
    <div class="card">
        <h1>Livres disponibles</h1>
        <div class="grid">
            <c:forEach items="${books}" var="book">
                <div class="card">
                    <h3>${book.titre}</h3>
                    <p class="small">Livre disponible pour emprunt.</p>
                    <a class="btn" href="${pageContext.request.contextPath}/borrow?bookId=${book.id}">Emprunter</a>
                </div>
            </c:forEach>
        </div>
        <c:if test="${empty books}">
            <p>Aucun livre disponible pour le moment.</p>
        </c:if>
    </div>
</main>
</body>
</html>
