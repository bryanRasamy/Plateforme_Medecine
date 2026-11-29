
<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.Vector" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulaire</title>
</head>
<body>
    <h1>Formulaire</h1>
    <h3>${user}</h3>

    <form action="/Test_framework/afficher" method="post" enctype="multipart/form-data">
        <label for="">Nom:</label>
        <input type="text" name="nom" id="">

        <label for="">Prenom:</label>
        <input type="text" name="prenom" id="">

        <label for="">Age:</label>
        <input type="number" name="age" id="">

        <label for="">matiere</label>
        <input type="text" name="note.nom" id="">

        <label for="">moyenne</label>
        <input type="number" name="note.moyenne" id="">

        <label for="">image</label>
        <input type="file" name="fichier" id="">

        <input type="submit" value="Valider">
    </form>
</body>
</html>