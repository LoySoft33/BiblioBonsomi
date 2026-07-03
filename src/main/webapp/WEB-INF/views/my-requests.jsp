<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>BiblioBonsomi - Mes emprunts</title>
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
        <h1>Liste des emprunts</h1>

        <form method="get" action="${pageContext.request.contextPath}/my-requests" class="card">
            <h3>Retrouver mes emprunts</h3>
            <label>Nom complet</label>
            <input type="text" name="nomEtudiant" value="${searchName}">
            <label>Classe</label>
            <input type="text" name="classe" value="${searchClass}">
            <div style="margin-top:16px;">
                <button class="btn secondary" type="submit">Rechercher</button>
                <a class="btn" href="${pageContext.request.contextPath}/my-requests">Voir tout</a>
            </div>
        </form>

        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Étudiant</th>
                <th>Classe</th>
                <th>Livre</th>
                <th>Statut</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${requests}" var="request">
                <tr>
                    <td>${request.id}</td>
                    <td>${request.nomEtudiant}</td>
                    <td>${request.classe}</td>
                    <td>${request.bookTitre}</td>
                    <td>
                        <c:choose>
                            <c:when test="${request.statut eq 'VALIDÉ'}">
                                <span class="badge ok">${request.statut}</span>
                            </c:when>
                            <c:otherwise>
                                <span class="badge wait">${request.statut}</span>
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
