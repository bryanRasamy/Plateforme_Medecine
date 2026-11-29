
<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.Vector" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste</title>
</head>
<body>
    <% if(request.getAttribute("liste")!=null) {%>
        <table>
            <tr>
                <th>Nom</th>
            </tr> 
            <% 
                Vector<String> liste= (Vector<String>) request.getAttribute("liste");

                for(String lc: liste){
            %>
                <tr>
                    <td><%= lc %></td>
                </tr>
            <%
                }
            %>
        </table>
    <% }else{%>
        <h2><%= request.getAttribute("erreur") %></h2>
    <% } %>
</body>
</html>