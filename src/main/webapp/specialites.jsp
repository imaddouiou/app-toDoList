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
  	<div><h2>Liste des Specialitess</h2></div>
    <div class="card-header text-bg-primary"><a href="Ajoute.do" style="color:black">+ Ajouter un specialite</a></div>
    <div class="card-body">

		<table class="table table-striped">
					 <thead>
		            <tr>
		                <th>ID</th>
		                <th>Nom</th>
		                <th>Description</th>
		                <th>Actions</th>
		            </tr>
		        </thead>
		        <tbody>
		            <c:if test="${empty specialites}">
		                <tr><td colspan="3">Aucune spécialité trouvée</td></tr>
		            </c:if>
		
		            <c:forEach items="${specialites}" var="s">
		                <tr>
		                    <td>${s.id}</td>
		                    <td>${s.nom}</td>
		                    <td>${s.description}</td>
					        <td><a href="modifier.do?id=${s.id}" class="btn btn-warning btn-sm">Modifier</a></td>
					        <td><a onclick="return confirm('Êtes-vous sûr de vouloir supprimer ?');" href="supprimer.do?id=${s.id}" class="btn btn-danger btn-sm">Supprimer</a></td>
		                  
		                </tr>
		            </c:forEach>
		        </tbody>
		</table>
    </div>
  </div>
</div>
</body>
</html>
