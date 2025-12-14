<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <title>Formulaire d'authentification</title>
  <style>
body {
  font-family: Arial, sans-serif;
  background-color: #f4f4f4;
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  margin: 0;
}

.auth-container {
  background-color: #fff;
  padding: 30px;
  border-radius: 8px;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
  width: 100%;
  max-width: 400px;
}

.auth-form {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

h2 {
  text-align: center;
  font-size: 24px;
  color: #333;
}

.input-group {
  display: flex;
  flex-direction: column;
}

label {
  margin-bottom: 5px;
  font-size: 14px;
  color: #555;
}

input {
  padding: 10px;
  border: 1px solid #ccc;
  border-radius: 5px;
  font-size: 16px;
}

.submit-btn {
  width: 100%; 
  padding: 12px;
  background-color: #123CB3;
  color: white;
  border: none;
  border-radius: 5px;
  font-size: 85%;
  cursor: pointer;
}

.submit-btn:hover {
  background-color: #0D45E4;
}

.row {
  display: flex;
  gap: 15px;
}

.col-6 {
  flex: 1;
}
.alert{
 position: fixed;
    top: 20px;
    left: 50%;
    transform: translateX(-50%);
    z-index: 1050;
    width: 90%;
    max-width: 500px;
}

.forgot-password {
  text-align: center;
}

.forgot-password a {
  text-decoration: none;
  color: #0D45E4;
  font-size: 14px;
}

.forgot-password a:hover {
  text-decoration: underline;
}

  </style>
</head>
<body>
	<c:if test="${not empty msg}">
    <div class="alert alert-danger alert-dismissible fade show mt-3" role="alert">
        ${msg}
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
</c:if>
  <div class="auth-container">
  
    <form action="Controller" class="auth-form">
      <h2>Connexion</h2>
      
      <div class="input-group">
        <label for="email">Email</label>
        <input type="email" id="email" name="email" required placeholder="Entrez votre email">
      </div>
      
      <div class="input-group">
        <label for="password">Mot de passe</label>
        <input type="password" id="password" name="password" required placeholder="Entrez votre mot de passe">
      </div>
      <div class="row">
        <div class="col-6">
          <button type="submit" name="MyBtn" value="connect" class="submit-btn">Se connecter</button>
        </div>
        <div class="col-6">
          <button type="reset" class="submit-btn">Annuler</button> 
        </div>
      </div>
      <div class="forgot-password">
        <a href="#">Mot de passe oubliee ?</a>
      </div>
    </form>
		   
		
	

    
		
</div>
<script>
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
