<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Estudiante" %>
<%
    Estudiante estudiante = (Estudiante) request.getAttribute("estudiante");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Editar Estudiante</title>
</head>
<body>
<h2>Editar Estudiante</h2>
<form action="ActualizarEstudiante" method="post">
    <input type="hidden" name="documento" value="<%= estudiante.getDocumento() %>">

    <label>Nombre:</label>
    <input type="text" name="nombre" value="<%= estudiante.getNombre() %>"><br>

    <label>Apellido:</label>
    <input type="text" name="apellido" value="<%= estudiante.getApellido() %>"><br>

    <label>Tipo Documento:</label>
    <input type="text" name="tipo_documento" value="<%= estudiante.getTipoDocumento() %>"><br>

    <label>Teléfono:</label>
    <input type="text" name="telefono" value="<%= estudiante.getTelefono() %>"><br>

    <label>Correo:</label>
    <input type="email" name="correo" value="<%= estudiante.getCorreo() %>"><br>

    <label>Grado:</label>
    <input type="text" name="grado" value="<%= estudiante.getGrado() %>"><br>

    <input type="submit" value="Actualizar">
</form>
</body>
</html>
