<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulaire d'inscription</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
    <style>
    .card {
    position: relative;
    top: 8%;
    }
    .carte {
    width: 500px; 
    min-height: 455px;
    max-height: 100vh;
    border: 0;
}

    @media (max-width: 768px) {
        .carte {
            height: 100%; 
            min-height: auto; 
        }
    }



    </style>
</head>
<body class="bg-light" >
    <div class="text-center st">
        <h1>Chkoun yzid</h1>
    </div>
    <div class="bg-light d-flex justify-content-center ">
    <div class=" carte shadow card ">
        <div class="card-header bg-white">
            <h3 class="text-center fs-5">Creer un compte</h3>

        </div>
        <div class="card-body bg-white ">
            <form action="Controller" method="post" class="was-validated">
                <div class="container-fluid">
                    <div class="row">
                        <div class="col-md-6 mb-2  p-1">
                            <label for="nom" class="form-label fs-6">Nom</label> 
                            <input type="text" id="nom" class="form-control form-control-sm" required placeholder="Nom" name="nom">
                            <div class="invalid-feedback">Champ obligatoire</div>
                        </div>
                        <div class="col-md-6 mb-2  p-1">
                            <label for="prenom" class="form-label fs-6">Prenom</label> 
                            <input type="text" id="prenom" class="form-control form-control-sm" required placeholder="Prenom" name="prenom">
                            <div class="invalid-feedback">Champ obligatoire</div>
                        </div>
                    </div>
                    <div class="row mt-2">
                        <div class="col-md-6  p-1">
                            <label for="em" class="form-label fs-6">Email</label>  
                            <input type="email" id="em" class="form-control form-control-sm" required placeholder="Email" name="email">
                            <div class="invalid-feedback">Champ obligatoire</div>
                        </div>
                        <div class="col-md-6  p-1">
                            <label for="pwd" class="form-label fs-6">Mot de passe</label>  
                            <input type="password" id="pwd" class="form-control form-control-sm" required placeholder="Mot de passe" name="password">
                            <div class="invalid-feedback">Champ obligatoire</div>
                        </div>
                    </div>

                    <div class="row mt-2">
                        <div class="col-md-6 p-1">
                            <label for="ville" class="form-label fs-6">Ville</label> 
                            <input type="text" id="ville" class="form-control form-control-sm" name="ville">
                        </div>
                        <div class="col-md-4 p-1">
                            <label for="Pays" class="form-label fs-6">Pays</label>
                            <input type="text" id="Pays" class="form-control form-control-sm" name="pays">
                        </div>
                        <div class="col-md-2 p-1">
                           <label for="code_postal" class="form-label fs-6">CodePostal</label>
                           <input type="text" id="code_postal" class="form-control form-control-sm" name="codep">
                        </div>
                    </div>

                    <div class="row mt-2">
                        <div class="col-md-6 input-group input-group-sm">
                            <span class="input-group-text">+216</span>
                            <input type="text" class="form-control" name="num" pattern="[0-9]{2}[0-9]{3}[0-9]{3}" placeholder="22222222">
                            <i class="input-group-text bi bi-telephone"></i>
                        </div>
                    </div>

                    <div class="col-md form-check mt-2 text-center">
                        <input type="checkbox" id="ch" class="form-check-input" name="check" required>  
                        <label for="ch" class="form-check-label fs-6">Je suis d'accord pour etre un acheteur dans "chkoun yzid".</label>
                        <div class="invalid-feedback">
                            <p>Cochez cette case pour continuer.</p>
                        </div>
                    </div>

                    <div class="col-md form-check form-switch text-start">
                        <input type="checkbox" class="form-check-input" name="sw">
                        <label class="form-check-label fs-6">Notification par email</label>
                    </div>
                    <div class="row mt-2">
                        <div class="col-md-6">
                            <div class="text-center mt-2">
								<button type="submit" class="btn btn-primary btn-sm w-100" name="myBtn" value="Creer">Creer</button>
                            </div>
                        </div>
                        <div class="col-md-6">
                            <div class="text-center mt-2">
                                <button type="reset" class="btn btn-primary btn-sm w-100" name="myBtn" value="Annuler">Annuler</button>
                            </div>
                        </div>
                    </div>
                    <div class="row mt-2"><a href="#" class="text-center mt-2 text-decoration-none">Vous avez deja  un compte ?</a></div>
                </div>
            </form>
            
        </div>
    </div>

</div>
            <div class="bg-light d-flex justify-content-center ">
                <c:if test="${not empty msg}">
    	<p style="color: red;">${msg}</p>
    	</c:if></div>
        
</body>
</html>