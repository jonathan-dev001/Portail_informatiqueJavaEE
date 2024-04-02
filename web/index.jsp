<%-- 
    Document   : index
    Created on : 17 févr. 2024, 18 h 26 min 21 s
    Author     : jonat
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Accueil</title>
        <link rel="stylesheet" href="css\style.css"/>
    </head>
    <body style="background: url('images/imageAcceuil.jpg') center fixed; background-size: cover;">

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
                        <a id="publication" href="publication.jsp">Projets Étudiants</a>
                        <a id="soumission" href="soumission.jsp">Soumettre Projet</a>
                    </c:otherwise>
                </c:choose>
            </nav>

            <marquee><h1><span class="auto-typing"></span></h1></marquee>
        </header>

        <script src="https://cdn.jsdelivr.net/npm/typed.js@2.0.12"></script>
        <script>
            <% 
            String messageBienvenue = (String) session.getAttribute("message");
            if (messageBienvenue != null) {
            %>
            let prenom = "<c:out value='${sessionScope["utilisateur"].prenom}' />";
            let nom = "<c:out value='${sessionScope["utilisateur"].nom}' />";

            let typed = new Typed(".auto-typing", {
                strings: ["Bonjour <%=messageBienvenue %>"],
                typeSpeed: 100,
                backSpeed: 100,
                loop: true,
                fadeOut: true,
                fadeOutClass: "type-fade-out",
                fadeOutDelay: 500
            });
            <% } else { %>
            let typed = new Typed(".auto-typing", {
                strings: ["Bienvenue dans le portail informatique!"],
                typeSpeed: 100,
                backSpeed: 100,
                loop: true,
                fadeOut: true,
                fadeOutClass: "type-fade-out",
                fadeOutDelay: 500
            });
            <% } %>
        </script>



        <section class="content-section" id="section1">
            <h2>Programmation</h2>
            <p>Dans la conception de systèmes informatiques, la programmation est la clef du développement informatique qui se réfère aux logiciels (software en anglais) et aux matériels (hardware en anglais). En d’autres termes, la programmation implique le codage et l’écriture de langages informatiques. Le plus souvent, les développeurs sont des professionnels qui conçoivent ces programmes informatiques et ont des compétences  solides pour la maîtrise des langages informatiques comme le PHP, Javascript, HTML, CSS, etc. De plus, les agences sont des entreprises composées de développeurs et de programmeurs experts dans ces domaines.</p>
            <div class="video-container">
                <iframe width="300" height="200" src="https://www.youtube.com/embed/4-h1DEJ2K3o" frameborder="0" allowfullscreen></iframe>
                <iframe width="300" height="200" src="https://www.youtube.com/embed/fKQI6E3gjxE" frameborder="0" allowfullscreen></iframe>
                <iframe width="300" height="200" src="https://www.youtube.com/embed/QBrJp_Sd-7M" frameborder="0" allowfullscreen></iframe>
                <iframe width="300" height="200" src="https://www.youtube.com/embed/Oybe_KfOMhQ" frameborder="0" allowfullscreen></iframe>
            </div>
        </section>

        <section class="content-section" id="section2">
            <h2>Reseaux</h2>
            <p>La réseautique comprend la construction, la conception et l'utilisation d'un réseau, notamment les aspects matériels (câblage, concentrateur, pont, commutateur, routeur, etc.), la sélection et l'utilisation de protocoles de télécommunication et de logiciels permettant d'utiliser et gérer le réseau, et la mise en oeuvre de procédures et de règles de fonctionnement relatives au réseau.</p>
            <div class="video-container">
                <iframe width="300" height="200" src="https://www.youtube.com/embed/ohWGpdl37EY" frameborder="0" allowfullscreen></iframe>
                <iframe width="300" height="200" src="https://www.youtube.com/embed/_JuY79L8_qA" frameborder="0" allowfullscreen></iframe>
                <iframe width="300" height="200" src="https://www.youtube.com/embed/z0406rZQWfU" frameborder="0" allowfullscreen></iframe>
                <iframe width="300" height="200" src="https://www.youtube.com/embed/_D4bObLSyjE" frameborder="0" allowfullscreen></iframe>
            </div>
        </section>

        <section class="content-section" id="section3">
            <h2>Cybersecurité</h2>
            <p>La cybersécurité est la pratique qui consiste à protéger les systèmes critiques et les informations sensibles contre les attaques numériques. Également appelées sécurité des technologies de l'information (IT), les mesures de cybersécurité visent à lutter contre les menaces qui pèsent sur les systèmes et les applications en réseau, qu'elles proviennent de l'intérieur ou de l'extérieur d'une entreprise.</p>
            <div class="video-container">
                <iframe width="300" height="200" src="https://www.youtube.com/embed/uoogZrxncqY" frameborder="0" allowfullscreen></iframe>
                <iframe width="300" height="200" src="https://www.youtube.com/embed/hXyoRm1kkhE" frameborder="0" allowfullscreen></iframe>
                <iframe width="300" height="200" src="https://www.youtube.com/embed/jYjeeXFAvXQ" frameborder="0" allowfullscreen></iframe>
                <iframe width="300" height="200" src="https://www.youtube.com/embed/c3hBiJKFKQM" frameborder="0" allowfullscreen></iframe>
            </div>
        </section>

        <footer>
            <p>&copy; 2024 Portail Informatique. Tous droits réservés.</p>
        </footer>

    </body>
</html>
