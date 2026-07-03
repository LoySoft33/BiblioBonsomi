<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin - Demandes</title>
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
        <h1>Demandes d’emprunt</h1>
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Étudiant</th>
                <th>Classe</th>
                <th>Livre</th>
                <th>Statut</th>
                <th>Action</th>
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
                    <td class="actions">
                        <c:if test="${request.statut ne 'VALIDÉ'}">
                            <form method="post" action="${pageContext.request.contextPath}/admin/requests/${request.id}/validate">
                                <button class="btn success" type="submit">Valider</button>
                            </form>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</main>
</body>
</html>
