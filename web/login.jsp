<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Connexion</title>
        <link rel="stylesheet" href="css/style.css"/>
        <script src="js/formValidation.js"></script>
    </head>

    <body class="login-page" style="background: url('images/imageConnexion.jpg') center fixed; background-size: cover;">
        <header>
            <nav>
                <a id="accueil" href="index.jsp">Accueil</a>
                <a id="connexion" href="login.jsp">Connexion</a>
                <a id="inscription" href="inscription.jsp">Inscription</a>
                    <a id="publication" href="publication.jsp">Projet Étudiants</a>

            </nav>
        </header>
        <h1>Connexion</h1>
        <form id="loginForm" action="connexionController" method="get" class="inscription-form">


            <div class="form-group">
                <input name="email" id="email" type="email" required placeholder="Veuillez saisir une adresse courriel">
            </div>
            <div class="form-group">
                <input id="password" type="password" name="password" required placeholder="Veuillez saisir un mot de passe">
            </div>

            <button type="submit">Se Connecter</button>

            <p>Vous n'avez pas encore de compte ? <a href="inscription.jsp">Inscrivez-vous ici</a>.</p>
        </form>

    </body>
</html>
