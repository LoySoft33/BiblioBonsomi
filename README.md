# BiblioBonsomi

Application web Spring MVC pour la gestion des emprunts de livres de l’école Bonsomi.

## Stack
- Java 17
- Spring MVC 6
- Apache Tomcat 10.1
- MySQL via XAMPP
- JSP + JSTL

## Base de données
1. Démarrer XAMPP et MySQL.
2. Créer la base `bibliobonsomi`.
3. Exécuter `src/main/resources/schema.sql`.

## Accès
- Étudiant : `http://localhost:8080/BiblioBonsomi/`
- Admin : `http://localhost:8080/BiblioBonsomi/admin/login`

Identifiants admin :
- ID : `Bonsomi`
- Mot de passe : `BiblioBonsomi`

## Remarque
Le projet utilise `jakarta.*` car Tomcat 10.1 est basé sur Jakarta Servlet 6.
