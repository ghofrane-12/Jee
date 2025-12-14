<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard Enchères</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body {
            background-color:#f8f9fa;
            font-family: 'Poppins', sans-serif;
        }
        .sidebar {
            width: 250px;
            background: #eef1f7;
            height: 100vh;
            padding: 20px;
            position: fixed;
        }
        .content {
            padding: 30px; 
            margin: auto;
            display: flex;
            flex-direction: column;
            min-height: 100vh;

        }
        h5{
            font-weight: bold;
        }
        .card {
            border-radius: 5px;
            padding: 20px;
            text-align: center;
            background: white;
        }
        .card i {
            color: #6c5ce7;
            margin-bottom: 10px;
        }
        .table-icons {
            cursor: pointer;
            margin: 0 8px;
        }
        .nav-link.active {
            background-color: #dfe4ea;
            border-radius: 10px;
        }
        .pagination .page-link {
            border-radius: 10px;
        }
        .navbar {
            background: #212529;
            padding: 10px;
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
        }
        .rech {
            max-width: 500px;
        }
        
        .icon-circle i {
            font-size: 24px;
            color: black;
        }
        .text-start {
            flex-grow: 1;  
        }
        .side{
            height: 100%;
            width: 12rem;
        }
        .btn2{
            display: none; 
        }
        .custom-border {
        border-bottom: none;
        border-top: none;
        border-right:1px solid #ddd;
        border-left: 1px solid #ddd;
    }
    thead tr th{
        font-size: 1rem;
    }
    .sbar{
        background-color: #000dff20;
    }
@media (max-width: 768px) {
    .sidebar {
        width: 80px;
        text-align: center;
        padding: 10px 0;
    }
    
    .sidebar .nav-link {
        justify-content: center;
        padding: 10px 0;
    }

    .sidebar i {
        font-size: 20px;
    }
    .btn1 {
        display: none; 
    }
    .side{
            height: 100%;
            width: 5rem;
            padding-left:20px ;
        }
    .btn2{
            display: flex; 
        }


    .custom-border {
        border-right: none;
        border-left: none;
        border-bottom:1px solid #ddd;
        border-top: 1px solid #ddd;
    }
    .n1{
        display: none;
    }

}



    </style>
</head>
<body>

    <nav class="navbar n1 navbar-expand-lg navbar-dark px-3">
        <div class="container-fluid d-none d-md-flex align-items-center">
        <a class="navbar-brand" href="#">Chkoun Yzid</a>
            <div class="d-flex flex-grow-1 justify-content-center">
                <div class="input-group rech">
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
                            <input type="text" class="form-control" id="searchInput" placeholder="Search">
                            <button class="btn btn-light" type="submit">
                                <i class="bi bi-search"></i>
                            </button>
                        </div>
                    </div>
                    <div class="col-1">
                     <button class="btn text-white" data-bs-toggle="modal" data-bs-target="#profilModal">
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
    <div class="d-flex">
        <div class="sbar">
            <div class="side p-3 ">
                <p class="mt-3 mb-0 d-none d-md-block">Menu</p>
                <ul class="nav flex-column mt-2">
                    <li class="nav-item">
                        <a href="#" class="nav-link active d-flex align-items-center">
                            <i class="bi bi-house-door"></i>
                            <span class="ms-2 d-none d-md-inline">Tableau de bord</span>
                        </a>
                    </li>
                    <li class="nav-item">
                        <a href="#" class="nav-link d-flex align-items-center">
                            <i class="bi bi-person"></i>
                            <span class="ms-2 d-none d-md-inline">Profil</span>
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link d-flex align-items-center" data-bs-toggle="collapse" href="#collapseCategories" role="button" aria-expanded="false" aria-controls="collapseCategories">
                        <i class="bi bi-tags-fill fs-5"></i>
                        <span class="ms-2 d-none d-md-inline">Catégories</span>
                        </a>
                        <div class="collapse ps-4" id="collapseCategories">
                     <ul class="list-unstyled">	                     
                     <c:forEach var="ca" items="${requestScope.cat}">
					     <li><a class="nav-link" href="Controller?MyBtn=filtreCategorie&categorie=${ca.nomCategorie}">${ca.nomCategorie}</a></li>
						    </c:forEach>
					</ul>

                        </div>
                    </li>
                    
                    <li class="nav-item">
                        <a class="nav-link d-flex align-items-center" data-bs-toggle="collapse" href="#collapseStatut" role="button" aria-expanded="false" aria-controls="collapseStatut">
                        <i class="bi bi-check2-square fs-5"></i>
                        <span class="ms-2 d-none d-md-inline">Statut</span>
                        </a>
                        <div class="collapse ps-4" id="collapseStatut">
                        <ul class="list-unstyled">                  
                         <c:forEach var="statut" items="${requestScope.Statutlist}">
					     <li><a class="nav-link" href="Controller?MyBtn=filtreStaut&statut=${statut.type}">${statut.type}</a></li>
						    </c:forEach>
                       
                        </ul>
                        </div>
                    </li>
                    <li class="nav-item">
                        <a href="#" class="nav-link d-flex align-items-center">
                            <i class="bi bi-gear"></i>
                            <span class="ms-2 d-none d-md-inline">Paramètres</span>
                        </a>
                    </li>
                    <li class="nav-item">
                        <a href="#" class="nav-link d-flex align-items-center">
                            <i class="bi bi-box-arrow-right"></i>
                            <span class="ms-2 d-none d-md-inline">Déconnexion</span>
                        </a>
                    </li>
                </ul>
            </div>
        </div>
  
        <div class="content ">
              	<c:if test="${not empty msg}">
    <div class="alert alert-danger alert-dismissible fade show mt-3" role="alert">
        ${msg}
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
</c:if>
            <div class="card border-1 mb-3">
                <div class="row text-center align-items-center">
                    <div class="col-md-4 d-flex align-items-center">
                        <div class="icon-circle me-3">
                            <i class="bi bi-pie-chart-fill"></i>
                        </div>
                        <div class="text-start">
                            <p class="text-primary mb-1">Nombre total des articles en vente</p>
                            <h4 class="fw-bold">100</h4>
                        </div>
                    </div>
                    <div class="col-md-4 d-flex align-items-center custom-border">
                        <div class="icon-circle me-3">
                            <i class="bi bi-currency-dollar"></i>
                        </div>
                        <div class="text-start">
                            <p class="text-primary  mb-1">Acheteurs</p>
                            <h4 class="fw-bold">1,893</h4>
                        </div>
                    </div>
                    <div class="col-md-4 d-flex align-items-center">
                        <div class="icon-circle me-3">
                            <i class="bi bi-bar-chart-fill"></i>
                        </div>
                        <div class="text-start">
                            <p class="text-primary  mb-1">Nombre des offres reçues</p>
                            <h4 class="fw-bold">189</h4>
                        </div>
                    </div>
                </div>
            </div>
            
                    <div class="card p-4">
                        <h5 class="d-flex align-items-start mt-0">Toutes les encheres</h5>

                        <div class="d-flex flex-column flex-md-row justify-content-between mb-3">

                            <div class="text-start w-50 mb-3 mb-md-0">
                            <form action="Controller" method="post">
                                <button class="btn btn1 mt-2" type="submit" name="myBtn" value="ajouter">
                                    <i class="bi bi-plus-circle text-primary me-3"></i>
                                    <span >Ajouter enchere</span>
                                </button> </form>
                                                            
                            </div>
                            <div class="d-flex flex-column flex-md-row align-items-center w-100">
                                <div class="input-group me-3 mb-3 mb-md-0">
                                    <input class="form-control search-bar" type="search" placeholder="Rechercher" aria-label="Rechercher">
                                    <button class="btn btn-outline-secondary" type="submit"><i class="bi bi-search text-secondary"></i></button>
                                </div>
                                <div class="d-flex w-50 mt-2 mt-md-0">
                                    <form action="Controller" method="post">
                                    <button class="btn btn2 mt-2"  type="submit" name="myBtn" value="ajouter">
                                        <i class="bi bi-plus-circle me-3"></i>
                                    </button> </form>
                                    <select class="form-select w-100 w-md-auto" style="max-width: 150px;">
                                        <option selected>Trier par</option>
                                        <option>Prix</option>
                                        <option>Nom</option>
                                    </select>
                                    
                                </div>
                            </div>
                        </div>
                        
                        
                        
                    
                    
            <div class="card-table d-none d-md-block">
                <table class="table table-borderless">
                    <thead>
                        <tr>
                            <th>Id</th>
                            <th>Nom</th>
                            <th>Catégorie</th>
                            <th>Prix départ</th>
                            <th>Prix actuel</th>
                            <th>Id acheteur</th>
                            <th>Date début</th>
                            <th>Date fin</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                            <c:forEach var="enchere" items="${requestScope.Encherelist}">
                         <tr>
								    <td>${enchere.idEnchere}</td>
								    <td>${enchere.getProduit().getNom()}</td>								    
								    <td>${enchere.getProduit().getCategorie().nomCategorie}</td>								    
								    <td>${enchere.getProduit().getPrixDepart()}</td>								    
								    <td>${enchere.getPrixActuel()}</td>
								    <td>${enchere.getCompte().idCompte}</td>
								    <td>${enchere.dateDebut}</td>
								    <td>${enchere.dateFin}</td>
								    <td>
								    <a href="Controller?id=${enchere.idEnchere}&MyBtn=voir" class="btn">
                                        <i class="bi bi-eye table-icons text-primary"></i>
									</a>
									<a href="Controller?id=${enchere.idEnchere}&MyBtn=modif" class="btn">
									    <i class="bi bi-arrow-repeat text-success"></i>
									</a> 
									<a href="Controller?id=${enchere.idEnchere}&MyBtn=supp" class="btn">
									<i class="bi bi-trash table-icons text-danger"></i>
									</a>                                
                            </td>
                        </tr>
						</c:forEach>
                            
                    </tbody>
                </table>
            </div>
                <div class="row d-block d-md-none">
                   <c:forEach var="enchere" items="${requestScope.Encherelist}">
                    <div class="col-12 mb-3">
                        <div class="card">
                            <div class="card-body">
                                <h5 class="card-title">${enchere.idEnchere}:${enchere.getProduit().getNom()}</h5>
                                <p class="card-text">Catégorie: ${enchere.getProduit().getCategorie().nomCategorie}</p>
                                <p class="card-text">Prix départ: ${enchere.getProduit().getPrixDepart()}€</p>
                                <p class="card-text">Prix actuel: ${enchere.getPrixActuel()}€</p>
                                <p class="card-text">Acheteur: ${enchere.getCompte().idCompte}</p>
                                <p class="card-text">Dates: ${enchere.dateDebut} - ${enchere.dateFin}</p>
									<a href="Controller?id=${enchere.idEnchere}&MyBtn=voir" class="btn">
                                        <i class="bi bi-eye table-icons text-primary"></i>
									</a>                                
									<a href="Controller?id=${enchere.idEnchere}&myBtn=modif" class="btn">
									    <i class="bi bi-arrow-repeat text-success"></i>
									</a>
                               
                                <a href="Controller?id=${enchere.idEnchere}&MyBtn=supp" class="btn">
									<i class="bi bi-trash table-icons text-danger"></i>
									</a>
                            </div>
                        </div>
                        <br>	
                        </c:forEach>
                    </div>
                </div>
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
    
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
setTimeout(() => {
    const alert = document.querySelector('.alert');
    if (alert) {
        alert.classList.remove('show');
        alert.classList.add('hide');
    }
}, 5000); // 5000 ms = 5 secondes
</script>
</body>
</html>
