<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registrar Cliente</title>
</head>
<body>

<h2>Registrar Cliente</h2>

<form action="${pageContext.request.contextPath}/cliente" method="post">

    <label>Nombre:</label><br>
    <input type="text" name="nombre"><br><br>

    <label>Correo:</label><br>
    <input type="text" name="correo"><br><br>

    <label>Teléfono:</label><br>
    <input type="text" name="telefono"><br><br>

    <input type="submit" value="Guardar">

