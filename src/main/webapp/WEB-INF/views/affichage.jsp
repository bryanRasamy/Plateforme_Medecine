
<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.io.File" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Affichage</title>
</head>
<body>
    <% if(request.getAttribute("etudiant")!=null) {%>
        <h3>${etudiant}</h3>
        <p>${nom}</p>
        <img src="${pageContext.request.contextPath}/uploads/${fichier.name}" alt="image">
    <% }else{%>
        <h2><%= request.getAttribute("erreur") %></h2>
    <% } %>
</body>
</html>