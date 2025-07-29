<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String mensaje = (String) request.getAttribute("mensaje");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Resultado</title>
</head>
<body>
<h2>Resultado de la operación</h2>
<p><strong><%= mensaje != null ? mensaje : "No hay mensaje." %></strong></p>
<a href="index.html">Volver al inicio</a>
</body>
</html>
