<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="java.util.List" %>
<%@ page import="main.java.modele.*" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste des patients</title>
    <link href="/Plateforme_Medecine/assets/bootstrap/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="/Plateforme_Medecine/assets/bootstrap-icons/font/bootstrap-icons.css">
</head>
<body>
<h2>Liste de patient:</h2>
<% if(request.getAttribute("listePatients")!=null) {%>
<table class="table table-striped">
    <tr>
        <th>Matricule</th>
        <th>CIN</th>
        <th>Nom</th>
        <th>Prenom</th>
        <th>Date de naissance</th>
        <th></th>
        <th></th>
        <th></th>
    </tr>
    <%
        List<Patient> listePatients= (List<Patient>) request.getAttribute("listePatients");

        for(Patient lp: listePatients){
    %>
    <tr>
        <td id="numcheque<%= lp.getId() %>"><%= lp.getMatricule() %></td>
        <td><%= lp.getCin() %></td>
        <td><%= lp.getNom() %></td>
        <td><%= lp.getPrenom() %></td>
        <td><%= lp.getDateNaissance() %></td>
        <td>
            <a href="/Plateforme_Medecine/patient/fiche/<%= lp.getId() %>">Fiche</a>
        </td>
        <td>
            <a href="/Plateforme_Medecine/patient/modifier?id=<%= lp.getId() %>">Modifier</a>
        </td>
        <td>
            <a href="#" onclick="pop_up(<%= lp.getId() %>)">Supprimer</a>
        </td>
    </tr>
    <%
        }
    %>
</table>
<div class="row">
    <div class="col-2 col-lg-2 col-sm-2">
        <a href="/Plateforme_Medecine/patient/form" class="btn btn-outline-secondary mt-4">Ajouter un patient</a>
    </div>
    <div class="col-3 col-lg-3 col-sm-3">
        <a href="/Plateforme_Medecine/accueil" class="btn btn-outline-danger  mt-4">
            Retour au menu
        </a>
    </div>
</div>
<% }else{%>
<h2><%= request.getAttribute("erreur") %></h2>
<% } %>
<!-- Pop up de confirmation de suppression -->
<div class="modal fade" id="popUpSuppression" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">Supprimer le patient</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Fermer"></button>
            </div>
            <div class="modal-body">
                Voulez-vous vraiment supprimer le patient <strong id="matriculeSuppression"></strong> ?
            </div>
            <div class="modal-footer">
                <form action="/Plateforme_Medecine/patient/supprimer" method="post">
                    <input type="hidden" name="id" id="idSuppression">
                    <button type="button" class="btn btn-outline-secondary" data-bs-dismiss="modal">Annuler</button>
                    <button type="submit" class="btn btn-danger">Supprimer</button>
                </form>
            </div>
        </div>
    </div>
</div>
<script src="/Plateforme_Medecine/assets/bootstrap/js/bootstrap.bundle.min.js"></script>
<script>
    function pop_up(id){
        document.getElementById("idSuppression").value = id;
        document.getElementById("matriculeSuppression").textContent = document.getElementById("numcheque"+id).textContent;

        new bootstrap.Modal(document.getElementById("popUpSuppression")).show();
    }
</script>
</body>
</html>