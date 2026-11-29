
<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="main.java.modele.*" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Modifier un patient</title>
    <link href="/Plateforme_Medecine/assets/bootstrap/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="/Plateforme_Medecine/assets/bootstrap-icons/font/bootstrap-icons.css">
</head>
<body>
<%
    Patient patient = (Patient) request.getAttribute("patient");
%>
<div class="row">
    <div class="col-2 col-lg-2 col-sm-2"></div>
    <div class="col-10 col-lg-10 col-sm-10">
        <div class="card text-bg-light w-75 mb-3 ">
            <div class="card-header text-center"><h2>Modifier un patient</h2></div>
            <div class="card-body">
                <% if(patient!=null){ %>
                <form action="/Plateforme_Medecine/patient/modifier" method="post">
                    <input type="hidden" name="patient.id" value="<%= patient.getId() %>">

                    <div class="form-group mt-4">
                        <label for="">Matricule</label>
                        <div class="input-wrapper">
                            <input type="text" class="form-control" value="<%= patient.getMatricule() %>" disabled>
                        </div>
                    </div>

                    <div class="form-group mt-4">
                        <label for="">CIN</label>
                        <div class="input-wrapper">
                            <input type="text" class="form-control" name="patient.cin" id="" value="<%= patient.getCin() %>" placeholder="Entrez le CIN">
                        </div>
                    </div>

                    <div class="form-group mt-4">
                        <label for="">Nom</label>
                        <div class="input-wrapper">
                            <input type="text" class="form-control" name="patient.nom" id="" value="<%= patient.getNom() %>" placeholder="Entrez le nom du patient">
                        </div>
                    </div>

                    <div class="form-group mt-4">
                        <label for="">Prenom</label>
                        <div class="input-wrapper">
                            <input type="text" class="form-control" name="patient.prenom" id="" value="<%= patient.getPrenom() %>" placeholder="Entrez le prenom du patient">
                        </div>
                    </div>

                    <div class="form-group mt-4">
                        <label for="">Date de naissance</label>
                        <div class="input-wrapper">
                            <input type="date" class="form-control" name="patient.dateNaissance" id=""
                                   value="<%= patient.getDateNaissance()!=null ? new SimpleDateFormat("yyyy-MM-dd").format(patient.getDateNaissance()) : "" %>">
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
                        Modifier le patient
                    </button>

                    <a href="/Plateforme_Medecine/patient/liste" class="btn btn-danger  mt-5">
                        Annuler
                    </a>
                </form>
                <% }else{ %>
                <h4><%= request.getAttribute("erreur") %></h4>
                <a href="/Plateforme_Medecine/patient/liste" class="btn btn-danger  mt-5">
                    Retour a la liste
                </a>
                <% } %>
            </div>
        </div>
    </div>
</div>
<script src="/Plateforme_Medecine/assets/bootstrap/js/bootstrap.bundle.min.js"></script>
</body>
</html>
