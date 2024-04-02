<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Soumettre un fichier ou une vidéo</title>
    <!-- Bootstrap CSS -->
    <link href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    
    
</head>
<body>
<jsp:include page="header.jsp"/>

<div class="container">
    <h1 class="text-center mb-4" style="color: black;" >Soumettre votre projet</h1>
    <form action="soumission" method="post" enctype="multipart/form-data">
        <div class="form-group">
            <label for="fichier" style="color: black;">Choisir un fichier (format mp4)</label>
            <input type="file" class="form-control-file" id="fichier" name="fichier">
        </div>
        <div class="form-group">
            <label for="description" style="color: black;">Description du projet</label>
            <textarea class="form-control" id="description" name="description" rows="3"></textarea>
        </div>
        <button type="submit" class="btn btn-primary" id="boutonSoumettre">Soumettre</button>
    </form>
    <div id="reponse"></div>
</div>

<!-- Bootstrap JS -->
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
<jsp:include page="footer.jsp"/>

</body>
</html>
