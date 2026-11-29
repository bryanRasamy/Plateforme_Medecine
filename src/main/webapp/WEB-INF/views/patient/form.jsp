
<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="java.util.List" %>
<%@ page import="main.java.modele.*" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ajouter un patient</title>
    <link href="/Plateforme_Medecine/assets/bootstrap/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="/Plateforme_Medecine/assets/bootstrap-icons/font/bootstrap-icons.css">
</head>
<body>
<div class="row">
    <div class="col-2 col-lg-2 col-sm-2"></div>
    <div class="col-10 col-lg-10 col-sm-10">
        <div class="card text-bg-light w-75 mb-3 ">
            <div class="card-header text-center"><h2>Ajouter un patient</h2></div>
            <div class="card-body">
                <form action="/Plateforme_Medecine/patient" method="post">
                    <div class="form-group mt-4">
                        <label for="">CIN</label>
                        <div class="input-wrapper">
                            <input type="text" class="form-control" name="patient.cin" id="" placeholder="Entrez le CIN">
                        </div>
                    </div>

                    <div class="form-group mt-4">
                        <label for="">Nom</label>
                        <div class="input-wrapper">
                            <input type="text" class="form-control" name="patient.nom" id="" placeholder="Entrez le nom du patient">
                        </div>
                    </div>

                    <div class="form-group mt-4">
                        <label for="">Prenom</label>
                        <div class="input-wrapper">
                            <input type="text" class="form-control" name="patient.prenom" id="" placeholder="Entrez le prenom du patient">
                        </div>
                    </div>

                    <div class="form-group mt-4">
                        <label for="">Date de naissance</label>
                        <div class="input-wrapper">
                            <input type="date" class="form-control" name="patient.dateNaissance" id="" placeholder="Entrez la date de naisaance">
                        </div>
                    </div>

                    <%
                        if(request.getAttribute("erreur")!=null){
                    %>
                    <div class="mt-4">
                        <h4><%= request.getAttribute("erreur") %></h4>
                    </div>
                    <%
                        }
                    %>
                    <button type="submit" class="btn btn-success  mt-5">
                        Ajouter le patient
                    </button>

                    <a href="/Plateforme_Medecine/patient/liste" class="btn btn-danger  mt-5">
                        Annuler
                    </a>
                </form>
            </div>
        </div>
    </div>
</div>
<script src="/Plateforme_Medecine/assets/bootstrap/js/bootstrap.bundle.min.js"></script>
</body>
</html>