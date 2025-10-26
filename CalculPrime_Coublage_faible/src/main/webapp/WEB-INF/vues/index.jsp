<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title> Index </title>
</head>
<body>  
<h2 align="center">calculer prime</h2>  
        <form action="<%=request.getContextPath()%>/calculer.php" method="post">
                <p align="center">ID d'employe :<input type="number"id="id_employe"name="id_employe"/>
            <input type="submit" value="Calculer "></p>
        </form>
</form>
</body>
</html>