<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>BiblioBonsomi - Emprunt</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<header>
    <nav>
        <a href="${pageContext.request.contextPath}/home">Accueil</a>
        <a href="${pageContext.request.contextPath}/books">Livres</a>
        <a href="${pageContext.request.contextPath}/my-requests">Mes emprunts</a>
    </nav>
</header>
<main>
    <div class="card">
        <h1>Demande d’emprunt</h1>
        <c:if test="${not empty message}">
            <div class="msg ${messageType}">${message}</div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/borrow">
            <label>Nom complet</label>
            <input type="text" name="nomEtudiant" required>

            <label>Classe</label>
            <input type="text" name="classe" required placeholder="Ex : 3e Scientifique">

            <label>Livre choisi</label>
            <select name="bookId" required>
                <c:forEach items="${books}" var="book">
                    <option value="${book.id}" <c:if test="${selectedBookId == book.id}">selected</c:if>>${book.titre}</option>
                </c:forEach>
            </select>

            <div style="margin-top:16px;">
                <button class="btn" type="submit">Soumettre la demande</button>
            </div>
        </form>
    </div>
</main>
</body>
</html>
