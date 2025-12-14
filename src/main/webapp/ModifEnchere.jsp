<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
    <title>Ajouter un produit</title>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        .product-add-card {
            width: 100%;
            max-width: 500px;
            margin: auto;
            border-radius: 10px;
        }


        .card-head {
            font-weight: bold;
        }

        .form-label {
            font-weight: 500;
        }

        .btn {
            border-radius: 20px;
        }

        .img-container {
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100%;
        }

        @media (max-width: 768px) {
            .product-add-card {
                width: 90%; 
                max-width: 100%;
            }

            .btn {
                width: 100%;
                margin-bottom: 5px;
            }
        }
    </style>
</head>
<body class="d-flex justify-content-center align-items-center min-vh-100 bg-light">
    <div class="card shadow-sm product-add-card p-3">
        <div class="card-body">
            <form action="Controller" method="post" enctype="multipart/form-data">
                <h5 class="text-center card-head">Modifier Enchere</h5>
                <div class="row flex-column flex-md-row">
                  <input type="hidden" name="enchereId" value="${requestScope.bid.idEnchere}" />
                    <div class="col-12 col-md-7">
                        <div class="mb-3">
                            <label for="product-name" class="form-label">Nom du produit</label>
                            <input type="text" class="form-control" id="product-name" name="nom" placeholder="Entrez le nom du produit" value="${requestScope.bid.getProduit().nom}" required>
                        </div>
                        <div class="mb-3">
                            <label for="starting-price" class="form-label">Prix de depart</label>
                            <input type="text" class="form-control" id="starting-price" name="prix_depart" placeholder="Mettre le montant" value="${requestScope.bid.getProduit().prixDepart}" required>
                        </div>
                        <div class="mb-3">
                            <label for="category" class="form-label">Categorie</label>
                         <select class="form-select" id="category" name="categorieId" required>
						    <option disabled>Choisir une catégorie</option>
						    
						    <c:forEach var="ca" items="${requestScope.cat}">
						         <c:if test="${ca.idCategorie==requestScope.bid.getProduit().getCategorie().idCategorie}">
								<option value="${ca.idCategorie}" selected>${ca.nomCategorie}</option> 
								</c:if>
							 <c:if test="${ca.idCategorie!=requestScope.bid.getProduit().getCategorie().idCategorie}">
								<option value="${ca.idCategorie}" >${ca.nomCategorie}</option> 
								</c:if>
						    </c:forEach>
						  
						</select>
                        </div>
                    </div>
                    <div class="col-12 col-md-5 text-center mt-3 mt-md-0">
                        <div class="img-container">
<img src="${empty bid.getProduit().image 
    ? 'https://media.istockphoto.com/id/1248723171/vector/camera-photo-upload-icon-on-isolated-white-background-eps-10-vector.jpg?s=612x612&w=0&k=20&c=e-OBJ2jbB-W_vfEwNCip4PW4DqhHGXYMtC3K_mzOac0=' 
    : 'images/'}${bid.getProduit().image}" 
id="preview-img" class="img-fluid" alt="image" style="cursor: pointer;" onclick="triggerFileInput()">
                        </div>
                          <input type="file" id="img-input" name="image" accept="image/*" style="display: none;" onchange="previewImage(event)">
                    </div>
                </div>

                <div class="mb-3">
                    <label for="description" class="form-label">Description du produit</label>
                    <textarea class="form-control" id="description" name="description" rows="4" placeholder="Decrivez le produit" required>${requestScope.bid.getProduit().description}</textarea>
                </div>
				<div id="auction-dates">
                <div class="row" >
                    <div class="col-12 col-md-6">
                        <label for="dateStart" class="form-label">Date debut</label>
                        <input type="date" class="form-control" id="dateStart" name="dateStart" value="${requestScope.bid.dateDebut}">
                    </div>
                    <div class="col-12 col-md-6">
                        <label for="dateEnd" class="form-label">Date fin</label>
                        <input type="date" class="form-control" id="dateEnd" name="dateEnd" value="${requestScope.bid.dateFin}" >
                    </div>
                </div></div>

                <div class="d-flex flex-column flex-md-row justify-content-between mt-3">
					<button type="submit" class="btn btn-primary" name="myBtn" value="modifier">Modifier enchere</button>
                    <button type="reset" class="btn btn-primary">Annuler </button>
                </div>
            </form>
        <c:out value="${requestScope.msg}"></c:out>
        </div>
    </div>
      <script>
      function triggerFileInput() {
    	    document.getElementById('img-input').click();
    	  }

    	  function previewImage(event) {
    	    const file = event.target.files[0];
    	    if (file) {
    	      const reader = new FileReader();
    	      reader.onload = function(e) {
    	        document.getElementById('preview-img').src = e.target.result;
    	      }
    	      reader.readAsDataURL(file);
    	    }
    	  }
    	    
    			document.addEventListener("DOMContentLoaded", function() {
    			    const btnCreate = document.querySelector('button[name="myBtn"][value="create"]');
    			    const dateStart = document.getElementById("dateStart");
    			    const dateEnd = document.getElementById("dateEnd");
    			
    			    btnCreate.addEventListener("click", function(event) {
    			        if (!dateStart.value || !dateEnd.value) {
    			            event.preventDefault();
    			            alert("Veuillez remplir les deux dates pour créer une enchère.");
    			        }
    			    });
    			});
    	
  </script>
</body>
</html>
