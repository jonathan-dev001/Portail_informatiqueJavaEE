<%@ page import="com.model.entities.Utilisateur" %>
<%@ page import="com.model.service.ApplicationService" %>
<%@ page import="com.model.dao.ApplicationImplDao" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Communication</title>
        <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
        
    </head>
           <jsp:include page="header.jsp"/>

    <body style="background: url('images/ImageAdmin.jpg') center fixed; background-size: cover;">
        <div class="container mt-5">
            <h2>Communication</h2>

            <table class="table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nom</th>
                        <th>Prénom</th>
                        <th>Email</th>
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
                        <td>
                            <form action="GestionDocumentController" method="post" enctype="multipart/form-data">
                                <input type="hidden" name="destinataireId" value="<%= utilisateur.getId() %>">
                                <div class="form-group">
                                    <input type="file" name="fichier" class="form-control-file">
                                    <input type="text" name="titre" placeholder="Titre du document" class="form-control">
                                    <textarea name="description" placeholder="Description du document" class="form-control"></textarea>
                                </div>
                                <button type="submit" class="btn btn-primary">Envoyer</button>
                            </form>

                        </td>
                    </tr>
                    <% 
                            }
                        } else { 
                    %>
                    <tr>
                        <td colspan="5">Aucun utilisateur trouvé.</td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </div>

                    <jsp:include page="footer.jsp"/>

    </body>
</html>
