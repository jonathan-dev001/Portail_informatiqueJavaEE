<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Inscription</title>
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/css/bootstrap.min.css">
    <link rel="stylesheet" href="css\style.css"/>
    <style>
        .error-message {
            color: red;
        }
    </style>
</head>
<body style="background: url('images/imageInscription.jpg') center fixed; background-size: cover;">
<header>
    <nav>
        <a id="accueil" href="index.jsp">Accueil</a>
        <a id="connexion" href="login.jsp">Connexion</a>
        <a id="inscription" href="inscription.jsp">Inscription</a>
        <a id="publication" href="publication.jsp">Projet Étudiants</a>
    </nav>
</header>

<h1>Inscription</h1>
<form id="signupForm" action="inscriptionController" method="post" class="inscription-form">

    <div class="form-group">
        <input id="nom" type="text" name="nom" autocomplete="off" required placeholder="Veuillez saisir votre nom">
        <div class="error-message"></div> <!-- Message d'erreur pour le champ Nom -->
    </div>
    <div class="form-group">
        <input id="prenom" type="text" name="prenom" autocomplete="off" required placeholder="Veuillez saisir un prénom">
        <div class="error-message"></div> <!-- Message d'erreur pour le champ Prénom -->
    </div>
    <div class="form-group">
        <input name="email" id="email" type="email" autocomplete="off" required placeholder="Veuillez saisir une adresse courriel">
        <div class="error-message"></div> <!-- Message d'erreur pour le champ Adresse courriel -->
    </div>
    <div class="form-group">
        <input id="password" type="password" name="password" autocomplete="off" required placeholder="Veuillez saisir un mot de passe">
        <div class="error-message"></div> <!-- Message d'erreur pour le champ Mot de passe -->
    </div>
    <div class="form-group">
        <input type="password" id="confirm_password1" name="confirm_password" autocomplete="off" required placeholder="Confirmez votre mot de passe" />
        <div class="error-message"></div> <!-- Message d'erreur pour le champ Confirmer le mot de passe -->
    </div>
    <div class="form-group">
        <label for="role">Choisissez votre rôle :</label>
        <select id="role" name="role" autocomplete="off" required>
            <option value="">Sélectionnez un rôle</option>
            <option value="Professeur">Professeur</option>
            <option value="Etudiant">Élève</option>
        </select>
        <div class="error-message"></div> <!-- Message d'erreur pour le champ Rôle -->
    </div>

    <button type="submit" id='submitBtn'>S'inscrire</button>
    <p>Vous avez déjà un compte ? <a href="login.jsp">Connectez-vous ici</a>.</p>
</form>

<jsp:include page="footer.jsp"/>

<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script src="https://cdn.jsdelivr.net/jquery.validation/1.14.0/jquery.validate.min.js"></script>
<script>
    $(document).ready(function () {
        $("#signupForm").validate({
            errorPlacement: function (error, element) {
                error.appendTo(element.parent().find('.error-message'));
            },
            rules: {
                prenom: "required",
                nom: "required",
                email: {
                    required: true,
                    email: true
                },
                password: {
                    required: true,
                    minlength: 5
                },
                confirm_password: {
                    required: true,
                    minlength: 5,
                    equalTo: "#password"
                }
            },
            messages: {
                prenom: "Veuillez saisir votre prénom",
                nom: "Veuillez saisir votre nom",
                email: {
                    required: "Veuillez saisir votre adresse courriel",
                    email: "Veuillez saisir une adresse courriel valide"
                },
                password: {
                    required: "Veuillez saisir votre mot de passe",
                    minlength: "Votre mot de passe doit contenir au moins 5 caractères"
                },
                confirm_password: {
                    required: "Veuillez saisir la confirmation du mot de passe",
                    minlength: "Votre confirmation de mot de passe doit contenir au moins 5 caractères",
                    equalTo: "La confirmation du mot de passe doit être identique au mot de passe"
                }
            },
            errorElement: "em"
        });
    });
</script>

</body>
</html>
