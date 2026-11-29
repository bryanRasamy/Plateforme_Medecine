<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="main.java.modele.*" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fiche du patient</title>
    <link href="/Plateforme_Medecine/assets/bootstrap/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="/Plateforme_Medecine/assets/bootstrap-icons/font/bootstrap-icons.css">
</head>
<body>
<%
    Patient patient = (Patient) request.getAttribute("patient");
    String urlQrcode = (String) request.getAttribute("urlQrcode");
%>
<div class="container mt-5">
    <div class="card text-bg-light mb-3">
        <div class="card-header text-center"><h2>Fiche du patient</h2></div>
        <div class="card-body">
            <% if(patient!=null){ %>
            <div class="row align-items-center">
                <div class="col-12 col-md-4 text-center">
                    <img src="<%= urlQrcode %>" alt="Qrcode du patient" class="img-fluid border rounded" onerror="this.style.display='none'; document.getElementById('qrcodeAbsent').style.display='block';">

                    <div id="qrcodeAbsent" class="text-muted p-4 border rounded" style="display:none;">
                        <i class="bi bi-qr-code fs-1"></i>
                        <p class="mb-0">Qrcode pas encore disponible</p>
                    </div>
                </div>

                <div class="col-12 col-md-8">
                    <table class="table">
                        <tr>
                            <th>Matricule</th>
                            <td><%= patient.getMatricule() %></td>
                        </tr>
                        <tr>
                            <th>CIN</th>
                            <td><%= patient.getCin() %></td>
                        </tr>
                        <tr>
                            <th>Nom</th>
                            <td><%= patient.getNom() %></td>
                        </tr>
                        <tr>
                            <th>Prenom</th>
                            <td><%= patient.getPrenom() %></td>
                        </tr>
                        <tr>
                            <th>Date de naissance</th>
                            <td><%= patient.getDateNaissance()!=null ? new SimpleDateFormat("dd/MM/yyyy").format(patient.getDateNaissance()) : "" %></td>
                        </tr>
                    </table>

                    <a href="/Plateforme_Medecine/patient/modifier?id=<%= patient.getId() %>" class="btn btn-outline-secondary mt-3">
                        Modifier
                    </a>
                    <a href="/Plateforme_Medecine/patient/liste" class="btn btn-outline-danger mt-3">
                        Retour a la liste
                    </a>
                </div>
            </div>
            <% }else{ %>
            <h4><%= request.getAttribute("erreur") %></h4>
            <a href="/Plateforme_Medecine/patient/liste" class="btn btn-danger mt-5">
                Retour a la liste
            </a>
            <% } %>
        </div>
    </div>
</div>
<script src="/Plateforme_Medecine/assets/bootstrap/js/bootstrap.bundle.min.js"></script>
</body>
</html>
