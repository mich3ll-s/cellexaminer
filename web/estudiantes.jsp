<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Estudiante" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Lista de Estudiantes</title>
</head>
<body>
    <h1>Estudiantes Registrados</h1>
    <table border="1">
        <tr>
            <th>ID</th><th>Nombre</th><th>Apellido</th><th>Tipo Doc</th><th>Documento</th><th>Teléfono</th><th>Correo</th><th>Grado</th>
        </tr>
        <%
            List<Estudiante> lista = (List<Estudiante>) request.getAttribute("listaEstudiantes");
            for (Estudiante e : lista) {
        %>
        <tr>
            <td><%= e.getId() %></td>
            <td><%= e.getNombre() %></td>
            <td><%= e.getApellido() %></td>
            <td><%= e.getTipoDocumento() %></td>
            <td><%= e.getDocumento() %></td>
            <td><%= e.getTelefono() %></td>
            <td><%= e.getCorreo() %></td>
            <td><%= e.getGrado() %></td>
        </tr>
        <% } %>
    </table>
</body>
</html>
