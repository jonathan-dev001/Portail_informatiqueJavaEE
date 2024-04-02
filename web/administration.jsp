<%@ page import="com.model.entities.Utilisateur" %>
<%@ page import="com.model.dao.ApplicationImplDao" %>
<%@ page import="com.model.entities.Document" %>
<%@ page import="com.model.service.ApplicationService" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Administration</title>
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>

    <style>
    .sidebar {
        background-color: black;
        color: black;
        position: fixed;
        top: 0;
        bottom: 0;
        left: 0;
        z-index: 100;
        padding: 48px 0 0;
        box-shadow: inset -1px 0 0 rgba(0, 0, 0, .9);
    }
</style>

</head>
<body style="background: url('images/ImageAdmin.jpg') center fixed; background-size: cover;">
    
                   <jsp:include page="header.jsp"/>


                   <nav class="navbar navbar-expand-lg navbar-light bg-light">
    <div class="container-fluid">
        <a class="navbar-brand" href="#">Utilisateurs</a>
        <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarSupportedContent"
                aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
    </div>
</nav>

<div class="container-fluid">
    <div class="row">
        <nav class="col-md-2 d-none d-md-block  bg-dark sidebar">
            <div class="sidebar-sticky">
                <ul class="nav flex-column">
                    <li class="nav-item">
                        <a class="nav-link" href="administration.jsp">Utilisateurs</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="document.jsp">Documents</a>
                    </li>
                </ul>
            </div>
        </nav>

        <main role="main" class="col-md-9 ml-sm-auto col-lg-10 px-4">
            <div class="container mt-5">
                <h2>Administration</h2>

                <table class="table">
                    <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nom</th>
                        <th>Prénom</th>
                        <th>Email</th>
                        <th>Mot De Passe</th>
                        <th>Action</th>
                    </tr>
                    </thead>
                    <tbody>
                    <%-- Afficher les utilisateurs récupérés à partir du service --%>
                    <%
                        ApplicationService service = new ApplicationService(new ApplicationImplDao());
                        List<Utilisateur> utilisateurs = service.afficherLesUtilisateurs();

                        if (utilisateurs != null && !utilisateurs.isEmpty()) {
                            for (Utilisateur utilisateur : utilisateurs) {
                    %>
                    <tr>
                        <td><%= utilisateur.getId() %></td>
                        <td><%= utilisateur.getNom() %></td>
                        <td><%= utilisateur.getPrenom() %></td>
                        <td><%= utilisateur.getEmail() %></td>
                        <td><%= utilisateur.getMotDePasse() %></td>
                        <td class="p-3 px-5 flex justify-end">
                            <form action="administrationController" method="post">
                                <input type="hidden" name="id" value="<%= utilisateur.getId() %>">
                                <button type="button" class="mr-3 text-sm btn-warning hover:bg-blue-700 text-white py-1 px-2 rounded focus:outline-none focus:shadow-outline" onclick="showEditForm('<%= utilisateur.getId() %>')">Modifier</button>
                                <button type="submit" name="action" class="mr-3 text-sm btn btn-danger hover:bg-red-700 text-white py-1 px-2 rounded focus:outline-none focus:shadow-outline" value="delete">Supprimer</button>
                            </form>
                        </td>
                    </tr>
                    <%
                            }
                        } else {
                    %>
                    <tr>
                        <td colspan="6">Aucun utilisateur trouvé.</td>
                    </tr>
                    <%
                        }
                    %>
                    </tbody>
                </table>
            </div>
        </main>
    </div>
</div>

<!-- Modal -->
<div class="modal fade" id="editModal" tabindex="-1" role="dialog" aria-labelledby="editModalLabel" aria-hidden="true">
    <div class="modal-dialog" role="document">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title" id="editModalLabel">Modifier l'utilisateur</h5>
                <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                    <span aria-hidden="true">&times;</span>
                </button>
            </div>
            <div class="modal-body">
                <form id="editForm" action="administrationController" method="post">
                    <input type="hidden" name="id" id="editUserId">
                    <div class="form-group">
                        <label for="editEmail" style="color: black">Nouveau Email</label>
                        <input type="email" class="form-control" id="editEmail" name="email">
                    </div>
                    <div class="form-group">
                        <label for="editPassword" style="color: black">Nouveau Mot de Passe</label>
                        <input type="password" class="form-control" id="editPassword" name="password">
                    </div>
                    <button type="submit" name="action" value="update" class="btn btn-primary">Modifier</button>
                </form>
            </div>
        </div>
    </div>
</div>


<script>
    function showEditForm(userId) {
        $('#editUserId').val(userId);
        $('#editModal').modal('show');
    }
</script>

</body>
</html>
