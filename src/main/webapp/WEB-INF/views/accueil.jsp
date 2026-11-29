<%@ page import="main.java.modele.Utilisateur" %>
<%@ page contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Accueil</title>
    <link href="/Plateforme_Medecine/assets/bootstrap/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="/Plateforme_Medecine/assets/bootstrap-icons/font/bootstrap-icons.css">
</head>
<body>
<div class="row">
    <div class="col-2 col-lg-2 col-sm-2"></div>
    <div class="col-10 col-lg-10 col-sm-10">
        <div class="card text-bg-light w-75 mb-3 ">
            <%
                if(request.getAttribute("erreur")==null){
                    Utilisateur utilisateur = (Utilisateur) request.getAttribute("utilisateur");
            %>
            <div class="card-header text-center"><h2>Bienvenue <%= utilisateur.getPseudo() %></h2></div>
            <div class="card-body">
                <%
                    if (utilisateur.getRole().getSigle().equals("MD")){
                %>
                <div class="row">
                    <a href="/Plateforme_Medecine/patient/liste" class="btn btn-outline-secondary mt-4">Liste des patients</a>
                </div>
                <div class="row">
                    <a href="/Plateforme_Medecine/patient/form" class="btn btn-outline-secondary mt-4">Ajouter un patient</a>
                </div>
                <div class="row">
                    <a href="/Plateforme_Medecine/logout" class="btn btn-outline-secondary mt-4">Se deconnecter</a>
                </div>
                <%
                    }
                %>
            </div>
            <%
                }else{
            %>
            <div class="mt-4">
                <h4><%= request.getAttribute("erreur") %></h4>
            </div>
            <%
                }
            %>
        </div>
    </div>
</div>
<script src="/Plateforme_Medecine/assets/bootstrap/js/bootstrap.bundle.min.js"></script>
</body>
</html>