
<%@ page contentType="text/html; charset=UTF-8"%>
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
            <div class="card-header text-center"><h2>Login</h2></div>
            <div class="card-body">
                <form action="/Plateforme_Medecine/login" method="post">
                    <div class="form-group mt-4">
                        <label for="">User</label>
                        <div class="input-wrapper">
                            <input type="text" class="form-control" name="utilisateur.pseudo" id="" placeholder="pseudo">
                        </div>
                    </div>

                    <div class="form-group mt-4">
                        <label for="">Mot de passe</label>
                        <div class="input-wrapper">
                            <input type="password" class="form-control" name="utilisateur.password" id="" placeholder="Entrez le mot de passe">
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
                        Se connecter
                    </button>
                </form>
            </div>
        </div>
    </div>
</div>
<script src="/Plateforme_Medecine/assets/bootstrap/js/bootstrap.bundle.min.js"></script>
</body>
</html>