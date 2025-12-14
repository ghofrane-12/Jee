<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Votre enchère</title>
 <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        .auction-card {
            width: 350px;
            height: 350px;
            margin: auto;
            padding: 35px;
            border-radius: 12px;
            border: 2px solid #0033cc;
            background-color: #f8fbff;
            box-shadow: 3px 3px 10px rgba(0, 0, 0, 0.1);
        }
        .timer {
            font-size: 14px;
        }
        .btn-auction {
            background-color: #0057ff;
            border: none;
            color: white;
            width: 90%;
            padding: 10px;
            border-radius: 25px;
        }
        .btn-auction:hover {
            background-color: #0044cc;
        }
        @media (max-width:600px) { 
          .btn-auction {
            background-color: #0057ff;
            border: none;
            color: white;
            width: 100%;
            padding: 5px;
            border-radius: 25px;
            font-size: 15px;
        }
        }
    </style>
</head>
<body>

<div class="container-fluid d-flex justify-content-center align-items-center vh-100">
    <div class="card auction-card text-center">
    <form action="Controller" method="post">
        <h5 class="fw-bold">Votre enchère</h5>
        <div class="row">        
          <p class="mt-3 p-0">Votre dernière enchère : <span class="offset-md-2 text-success fw-bold">1000000D</span></p>
        </div>
                <input type="hidden" name="ide" value="${requestScope.idEn}" />
                <input type="hidden" name="idc" value="${requestScope.idC}" />
        
        <div class="row">
          <input type="text" class="form-control mt-3 mb-3" name="montant" placeholder="Entrez votre montant">
        </div>

        <div class="row">
          <div class="col-md-6 offset-md-6"><span class="mt-3 timer">Temps restant :</span>
           <br> <span class="timer text-danger"> 2:13  <i class="bi bi-stopwatch"></i>

            </span></div>
        </div>
        <div class="row">
          <div class="col-6 mt-3">
            <button type="submit" name="myBtn" value="encherir" class="btn btn-auction">Enchérir</button>
        </div>
        <div class="col-6 mt-3">
          <button class="btn btn-auction">Annuler</button>
        </div>
        </div>
        </form><c:out value="${requestScope.msg}"></c:out>
         
    </div>
</div>
<!--<script>
  function updateCountdown() {
      $(".countdown").each(function () {
          let endTime = new Date($(this).data("time")).getTime();
          let now = new Date().getTime();
          let timeLeft = endTime - now;
          
          if (timeLeft > 0) {
              let hours = Math.floor(timeLeft / (1000 * 60 * 60));
              let minutes = Math.floor((timeLeft % (1000 * 60 * 60)) / (1000 * 60));
              let seconds = Math.floor((timeLeft % (1000 * 60)) / 1000);
              $(this).text(`${hours}h ${minutes}m ${seconds}s`);
          } else {
              $(this).text("Terminé");
          }
      });
  }
  
  setInterval(updateCountdown, 1000);
  updateCountdown();
</script>-->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
