<%@ page import="com.model.entities.Document" %>
<%@ page import="com.model.service.ApplicationService" %>
<%@ page import="com.model.dao.ApplicationImplDao" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Administration</title>
    <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .sidebar {
            position: fixed;
            top: 0;
            bottom: 0;
            left: 0;
            z-index: 100;
            padding: 48px 0 0;
            box-shadow: inset -1px 0 0 rgba(0, 0, 0, .1);
        }
    </style>
</head>
<body>
    
    <jsp:include page="header.jsp"/>


<nav class="navbar navbar-expand-lg navbar-light bg-light">
    <div class="container-fluid">
        <a class="navbar-brand" href="#">Administration</a>
        <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarSupportedContent"
                aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
    </div>
</nav>

<div class="container-fluid">
    <div class="row">
        <nav class="col-md-2 d-none d-md-block bg-dark sidebar">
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
                <h2>Documents</h2>

                <table class="table">
                    <thead>
                    <tr>
                        <th>ID</th>
                        <th>Titre</th>
                        <th>Description</th>
                        <th>Chemin</th>
                        <th>Type</th>
                        <th>Date d'envoi</th>
                        <th>Action</th>
                    </tr>
                    </thead>
                    <tbody>
                    <%-- Afficher les documents récupérés à partir du service --%>
                    <%
                        ApplicationService service = new ApplicationService(new ApplicationImplDao());
                        List<Document> documents = service.afficherLesDocuments();

                        if (documents != null && !documents.isEmpty()) {
                            for (Document document : documents) {
                    %>
                    <tr>
                        <td><%= document.getId() %></td>
                        <td><%= document.getTitre() %></td>
                        <td><%= document.getDescription() %></td>
                        <td><%= document.getChemin() %></td>
                        <td><%= document.getType() %></td>
                        <td><%= document.getDateDenvoie() %></td>
                        <td class="p-3 px-5 flex justify-end">
                            <button type="button"
                                    class="mr-3 text-sm btn-warning hover:bg-blue-700 text-white py-1 px-2 rounded focus:outline-none focus:shadow-outline">Modifier</button>
                            <button type="button"
                                    class="mr-3 text-sm btn btn-danger hover:bg-red-700 text-white py-1 px-2 rounded focus:outline-none focus:shadow-outline">Supprimer</button>
                        </td>
                    </tr>
                    <%
                            }
                        } else {
                    %>
                    <tr>
                        <td colspan="7">Aucun document trouvé.</td>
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
<jsp:include page="footer.jsp"/>

</body>
</html>
