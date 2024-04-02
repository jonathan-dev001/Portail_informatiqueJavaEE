<%@ page import="com.model.entities.Document" %>
<%@ page import="com.model.entities.Utilisateur" %>

<%@ page import="java.util.List" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Page Profile</title>
        <link rel="stylesheet" href="css\style.css"/>


        <link rel="stylesheet" href="css\profile.css">

        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.12.1/css/all.min.css">
    </head>
    <jsp:include page="header.jsp"/>

    <%
// Récupérer l'utilisateur depuis la session
Utilisateur utilisateur = (Utilisateur) session.getAttribute("utilisateur");
List<Document> documents = (List<Document>) request.getAttribute("documents");
    %>


    <body style="background: url('images/ImageAdmin.jpg') center fixed; background-size: cover;">



        <div class="sidenav">
            <div class="profile">
                <img src="images/th.jfif" alt="" width="100" height="100">
                <div class="nom">
                    <td><c:out value="${utilisateur.nom}" /></td>
                </div>
                <div class="prenom">
                    <c:out value="${sessionScope.utilisateur.prenom}" />
                </div>
            </div>
        </div>

        <div class="main" style="overflow-y: auto; max-height: 400px;">
            <h2>Mon Profil</h2>
            <div class="card">
                <div class="card-body">
                    <table>
                        <tbody>
                            <tr>
                                <td>Id</td>
                                <td>:</td>
                                <td><c:out value="${sessionScope.utilisateur.id}" /></td>
                            </tr>
                            <tr>
                                <td>Nom</td>
                                <td>:</td>
                                <td><c:out value="${sessionScope.utilisateur.nom}" /></td>
                            </tr>
                            <tr>
                                <td>Prénom</td>
                                <td>:</td>
                                <td><c:out value="${sessionScope.utilisateur.prenom}" /></td>
                            </tr>
                            <tr>
                                <td>Email</td>
                                <td>:</td>
                                <td><c:out value="${sessionScope.utilisateur.email}" /></td>
                            </tr>
                            <tr>
                                <td>Mot de Passe</td>
                                <td>:</td>
                                <td><c:out value="${sessionScope.utilisateur.motDePasse}" /></td>
                            </tr>
                            <tr>
                                <td>Role</td>
                                <td>:</td>
                                <td><c:out value="${utilisateur.role.nom}" /></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <div class="main" >
                <h2>Documents</h2>
                <div class="card">
                    <div class="card-body">
                        <table>
                            <thead>
                                <tr>
                                    <th>Titre</th>
                                    <th>Chemin</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="document" items="${documents}">
                                    <tr>
                                        <td>${document.titre}</td>
                                        <td>${document.chemin}</td>
                                        <!-- Autres colonnes si nécessaire -->
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>

        <jsp:include page="footer.jsp"/>
    </body>

</html>
