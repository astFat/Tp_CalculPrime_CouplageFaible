<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Resultat</title>
</head>
<body>
<h2 align="center">Bienvenue ${pm.nom} ${pm.prenom}</h2>
<p align="center">La prime : <font color = "blue">${pm.prime}</font><br>
</p>
<a href="<%=request.getContextPath()%>/acceuil.php">Retour</a>        
</body>
</html>
