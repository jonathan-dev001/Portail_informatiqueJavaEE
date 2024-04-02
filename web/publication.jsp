<%@ page import="com.model.service.ApplicationService" %>
<%@ page import="com.model.dao.ApplicationImplDao" %>
<%@ page import="com.model.entities.Projet" %>
<%@ page import="java.util.List" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Projet</title>
        <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="css\publication.css"/>

    </head>

    <jsp:include page="header.jsp"/>

    <body style="background: url('images/imageConnexion.jpg') center fixed; background-size: cover;">
        <div class="container mt-5">
            <h2>Projet de nos étudiants</h2>
            <br>
            <br>
            <br>
            <br>
            <br>
            <div id="carouselExampleControls" class="carousel slide" data-ride="carousel">
                <div class="carousel-inner">
                    <%-- Afficher les vidéos récupérées à partir du service --%>
                    <%
                        ApplicationService service = new ApplicationService(new ApplicationImplDao());
                        List<Projet> projets = service.afficherLesProjets();

                        int i = 0;
                        if (projets != null && !projets.isEmpty()) {
                            for (Projet projet : projets) {
                    %>
                    <div class="carousel-item<%= (i == 0) ? " active" : "" %>">
                        <div class="row">
                            <div class="col-md-6">
                                <video width="320" height="240" controls>
                                    <source src="<%= projet.getChemin() %>" type="video/mp4">
                                    Votre navigateur ne prend pas en charge le tag vidéo.
                                </video>
                            </div>
                            <div class="col-md-4">
                                <p class="description"><%= projet.getDescription() %></p>
                            </div>
                        </div>
                    </div>
                    <%
                                i++;
                            }
                        } else {
                    %>
                    <div class="carousel-item active">
                        <div class="col-md-12">
                            <p>Aucun projet trouvé.</p>
                        </div>
                    </div>
                    <% } %>
                </div>
                <a class="carousel-control-prev" href="#carouselExampleControls" role="button" data-slide="prev">
                    <span class="carousel-control-prev-icon" aria-hidden="true"></span>
                    <span class="sr-only">Précédent</span>
                </a>
                <a class="carousel-control-next" href="#carouselExampleControls" role="button" data-slide="next">
                    <span class="carousel-control-next-icon" aria-hidden="true"></span>
                    <span class="sr-only">Suivant</span>
                </a>
            </div>
        </div>

        <jsp:include page="footer.jsp"/>

        <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.16.1/umd/popper.min.js"></script>
        <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>

    </body>
</html>
