<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Accueil</title>
        <link rel="stylesheet" href="css\style.css"/>
    </head>

    <header>
        <nav>
            <a id="accueil" href="index.jsp">Accueil</a>

            <c:choose>
                <c:when test="${empty sessionScope['utilisateur']}">
                    <a id="connexion" href="login.jsp">Connexion</a>
                    <a id="inscription" href="inscription.jsp">Inscription</a>
                    <a id="publication" href="publication.jsp">Projets Étudiants</a>

                </c:when>
                <c:otherwise>
                    <a id="deconnexion" href="deconnexionController">Déconnexion</a>
                    <a id="profile" href="profile.jsp">Profile</a>
                    <a id="communication" href="communication.jsp">Communication</a>
                    <a id="publication" href="publication.jsp">Projet Étudiants</a>
                    <a id="soumission" href="soumission.jsp">Soumettre Projet</a>
                </c:otherwise>
            </c:choose>
        </nav>

        <marquee><h1><span class="auto-typing"></span></h1></marquee>
    </header>
</html>
