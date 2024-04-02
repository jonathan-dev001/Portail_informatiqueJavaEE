$(document).ready(function () {

    $("form").validate({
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
        errorElement: "em",
        submitHandler: function (form) {
            // La fonction à exécuter lorsque le formulaire est soumis avec succès
            alert("Formulaire soumis avec succès!");
            // Ajoutez ici le code pour traiter l'envoi du formulaire (par exemple, AJAX).
        }
    });

    // Désactiver le bouton submit au chargement de la page
    $('button[type="submit"]').prop('disabled', true);

    // La méthode on() attache un ou plusieurs gestionnaires d'événements
    // pour les éléments sélectionnés
    // ici on va désactiver le bouton submit si le formulaire
    // n'est pas valide
    $('input').on('blur', function () {
        // Vérifie si le formulaire est valide
        if ($(this).closest('form').valid()) {
            // Activer le bouton submit : ajoutez la propriété disabled à false
            $(this).closest('form').find('button[type="submit"]').prop('disabled', false);
        } else {
            // Désactiver le bouton submit : met la propriété disabled à true
            $(this).closest('form').find('button[type="submit"]').prop('disabled', true);
        }
    });
    
});
