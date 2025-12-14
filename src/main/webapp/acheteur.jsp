<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Liste des Enchères</title>
 <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
 <style>
        body {
            background-color: #f8f9fa;
        }
        .select-large {
		    width: 200px; 
		}
        .navbar {
            background-color: #212529;
            padding: 10px;
        }
        .navbar-brand {
            color: white;
            font-weight: bold;
        }
        .navbar input {
            width: 300px;
        }
        .navbar .btn {
            margin: 0 5px;
        }
        .navbar .nav-item .btn {
            border-radius: 5px;
            font-weight: bold;
        }
        .navbar-secondary {
            background-color: #0056b3;
            padding: 10px;
        }
        .navbar-secondary .btn {
            color: white;
            font-weight: bold;
        }
        .btn-category {
            background-color: #f0ad4e;
            color: white;
        }
        .btn-status {
            background-color: #007bff;
            color: white;
        }
        .table {
            border-radius: 5px;
        }
        .table th {
            background-color: #343a40;
            color: white;
        }
        .status {
            color: orange;
        }
        .btn-bid {
            background-color: #007bff;
            color: white;
        }
        .btn-desc {
            background-color: #ffa500;
            color: white;
        }
        .t-text-color{
            color: #343a40 !important;
            width:16% !important;
        }
        div.container{
            margin-top: 7%;
        }
        .rech{
            width:50% !important;
        }
        @media (max-width: 772px) { 
            .navbar-nav .nav-item {
            margin: 0 2rem;}
            .rech{
            width:80% !important;
        }
        }@media (max-width: 230px) { 
            .rech{
                width:40% !important;}
            .btn-bid{
                height: 20%;
                width:40%;
            }
            .btn-desc{
                height: 20%;
                width:40%;
            }
        }
        .s{
            font-style: normal !important;
        }

    </style>
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark px-3">
        <div class="container-fluid d-none d-md-flex align-items-center">
        <a class="navbar-brand" href="#">Chkoun Yzid</a>
            <div class="d-flex flex-grow-1 justify-content-center">
                <div class="input-group rech w-75 w-md-50">
                    <input type="text" class="form-control" placeholder="Search">
                    <button class="btn btn-light" type="submit">
                      <i class="bi bi-search"></i>
                    </button>
                  </div>
            </div>
            <div class="d-flex">
                <button class="btn text-white" data-bs-toggle="modal" data-bs-target="#profilModal">
                    <i class="bi bi-person"></i> Profil
                </button>
                <button class="btn text-white">
                    <i class="bi bi-bell"></i> Notifications
                </button>
            </div>
        </div>
        </nav>
        <nav class="navbar navbar-expand-lg navbar-dark px-3">
            <div class="container-fluid d-md-none d-flex align-items-center justify-content-between">
                    <div class="offset-1 col-9">
                        <div class="input-group rech">
                            <input type="text" class="form-control" placeholder="Search">
                            <button class="btn btn-light" type="submit">
                                <i class="bi bi-search"></i>
                            </button>
                        </div>
                    </div>
                    <div class="col-1">
                            <button class="btn text-white">
                                <i class="bi bi-person"></i>
                            </button>
                        </div>
                        <div class="col-1">
                            <button class="btn text-white">
                                <i class="bi bi-bell"></i> 
                            </button>
                        </div>
                            
                    
                </div>
            </nav>
    <div class="row">
    
    <nav class="navbar navbar-secondary">
        <div class="container-fluid d-none d-md-flex align-items-center">
            <button class="btn btn-light t-text-color mx-3">
                <i class="bi bi-arrow-left me-2"></i><span class="s">Accueil</span>
            </button>
            <div class="nav-item mx-3">
            <form action="Controller" method="get">
  <input type="hidden" name="MyBtn" value="filtreCategories" />
                         <select class="form-select select-large" id="category" name="categorie" onchange="this.form.submit()" aria-label="Sélectionner une categorie">
						    <option disabled}>Catégorie</option>
						    
						     <c:forEach var="ca" items="${requestScope.cat}">
      <option value="${ca.nomCategorie}">${ca.nomCategorie}</option>
    </c:forEach>
						</select>
						</form>

						  
              
            </div>

            
            <div class="nav-item mx-3">
                        <form action="Controller" method="get">
            
				  <input type="hidden" name="MyBtn" value="filtreStauts" />
				  <select class="form-select select-large" name="statut" onchange="this.form.submit()">
				    <option selected disabled>Statut</option>
    <c:forEach var="statut" items="${requestScope.Statutlist}">
      <option value="${statut.type}">${statut.type}</option>
    </c:forEach>
				  </select>
</form>
            </div>
            <button class="btn btn-light t-text-color mx-3">
                <i class="bi bi-question-circle me-2"></i><span class="s">Aide</span>
            </button>
        </div>
    
        <div class="container-fluid d-md-none d-flex justify-content-around py-2">
            <button class="btn btn-light t-text-color">
                <i class="bi bi-arrow-left"></i>
            </button>
                <button class="btn btn-light t-text-color">
                <i class="bi bi-list"></i>
            </button>
            <button class="btn btn-light t-text-color ">
                <i class="bi bi-funnel"></i>
            </button>    
            <button class="btn btn-light t-text-color">
                <i class="bi bi-question-circle"></i>
            </button>
        </div>
    </nav>
</div>
    
     
    <div class="d-flex align-items-center justify-content-center ">
    <div class="container">
        <div class="row align-items-center">
            <div class="col-md-6">
                <h3 class="fw-bold">Liste des enchères</h3>
            </div>
            <div class="col-md-6 text-md-end">
                <select class="form-select">
                    <option selected>Trier par</option>
                    <option value="1">Prix</option>
                </select>
            </div>
        </div>
        
        <div class="container mt-3">
            <div class="row d-none d-md-block">
                <table class="table table-bordered">
                    <thead>
                        <tr>
                            <th>Nom</th>
                            <th>Image</th>
                            <th>Prix Départ</th>
                            <th>Date Enchère</th>
                            <th>Statut</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="enchere" items="${requestScope.Encherelist}">
                         <tr>
								    
								    <td>${enchere.getProduit().getNom()}</td>								    
								    <td><img src="https://${enchere.getProduit().getImage()}" alt="image" class="img-fluid"></td>								    
								    <td>${enchere.getProduit().getPrixDepart()}</td>								    
								    <td>Début: ${enchere.dateDebut}<br>
								        Fin: ${enchere.dateFin}</td>
								    <td class="status">${enchere.getStatut().type}</td>
								    
								<td>
								<form action="Controller" method="post">
									<a href="Controller?iden=${enchere.idEnchere}&idcompte=${sessionScope.us.getCompte().idCompte}&MyBtn=bid" class="btn btn-bid">Enchérir</a>
                                <button class="btn btn-desc">Description</button></form>
                            </td>
                        </tr>
						</c:forEach>
                    </tbody>
                </table>
            </div>
            <div class="row d-md-none">
                <div class="col-12">
                    <div class="card mt-2">
                        <img src="https://via.placeholder.com/100" class="card-img-top" alt="Kia">
                        <div class="card-body">
                            <h5 class="card-title">Kia</h5>
                            <p class="card-text"><strong>Prix Départ:</strong> 80 000 DT</p>
                            <p class="card-text"><strong>Période:</strong> 09/04/2025 - 10/04/2025</p>
                            <p class="card-text status">En attente</p>
                            <button class="btn btn-bid">Enchérir</button>
                            <button class="btn btn-desc">Description</button>
                        </div>
                    </div> 
                </div>
            </div>
        </div>
        
      
        <nav>
            <ul class="pagination justify-content-end mt-4">
                <li class="page-item"><a class="page-link" href="#">&laquo;</a></li>
                <li class="page-item active"><a class="page-link" href="#">1</a></li>
                <li class="page-item"><a class="page-link" href="#">2</a></li>
                <li class="page-item"><a class="page-link" href="#">3</a></li>
                <li class="page-item"><a class="page-link" href="#">...</a></li>
                <li class="page-item"><a class="page-link" href="#">10</a></li>
                <li class="page-item"><a class="page-link" href="#">&raquo;</a></li>
            </ul>
        </nav>
    </div>
</div>
            <div class="modal fade" id="profilModal" tabindex="-1" aria-labelledby="profilModalLabel" aria-hidden="true">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="profilModalLabel">Mon Profil</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <!-- Profil information from session -->
                    <p>Nom : ${sessionScope.us.nom}</p>
                    <p>Prénom : ${sessionScope.us.prenom}</p>
                    <p>Telephone : ${sessionScope.us.telephone}</p>
                    <p>Ville : ${sessionScope.us.ville}</p>
                
            </div>
        </div>
    </div>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html> 
 
