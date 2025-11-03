<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<title>Test Bootstrap</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body style="background:black">
<%@include file="header.jsp" %>
<div class="container col-md-8 offset-md-2 col-xs-12">
  <div class="card mb-3 mx-auto" style="max-width: 500px;">
    <div class="card-header text-bg-primary">Ajoute une nouvelle specialite</div>
    <div class="card-body">
		<form action="SaveSpecialite.do" method="post">
			<div class="form-group">
				<label class="control-label">Nom :</label>
				<input type="text" name="nom" class="form-control"  required="required" >
				<span></span>
			</div>
			
			<div class="form-group">
				<label class="control-label">Description</label>
				<input type="text" name="description" class="form-control">
				<span></span>
			</div>
			
			
			<div>
				<button type="submit" class="btn btn-primary">+Ajouter</button>
			</div>
		</form>
		<a href="index.do">Retour a la liste </a>
    </div>
  </div>
</div>
</body>
</html>
