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
<div class="container col-md-10 offset-md-1 mt-4">
  <div class="card mb-3 mx-auto" style="max-width: 500px;">
  	<div><h2>Modifier une specialite</h2></div>
    <div class="card-header text-bg-primary"><a href="Ajoute.do" style="color:black">+ Ajouter un specialite</a></div>
    <div class="card-body">

	<form action="SauvegarderModification.do" method="post">
				
				<input type="hidden" name="id" value="${specialite.id}" />
	
				<div class="form-group">
					<label class="control-label">Nom :</label>
					<input type="text" name="nom" class="form-control" value="${specialite.nom}"  required="required" >
					<span></span>
				</div>
				
				<div class="form-group">
					<label class="control-label">Description</label>
					<input type="text" name="description" value="${specialite.description}" class="form-control">
					<span></span>
				</div>
				
				
				<div>
					<button type="submit" class="btn btn-primary">Modifier</button>
				</div>
		</form>
		<a href="index.do">Retour a la liste </a>
    </div>
  </div>
</div>
</body>
</html>
