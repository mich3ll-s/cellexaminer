<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Estudiante" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <title>Lista de Estudiantes</title>
    <style>
        table {
            width: 80%;
            margin: auto;
            border-collapse: collapse;
            margin-top: 30px;
        }
        th, td {
            border: 1px solid #444;
            padding: 10px;
            text-align: center;
        }
        th {
            background-color: #9fe0f6;
        }
    </style>
</head>
<body>
    <h2 style="text-align: center;">Lista de Estudiantes Registrados</h2>
    <table>
        <thead>
        <tr>
            <th>Nombre</th>
            <th>Apellido</th>
            <th>Tipo Doc.</th>
            <th>Documento</th>
            <th>Teléfono</th>
            <th>Correo</th>
            <th>Grado</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<Estudiante> estudiantes = (List<Estudiante>) request.getAttribute("estudiantes");
            if (estudiantes != null && !estudiantes.isEmpty()) {
                for (Estudiante est : estudiantes) {
        %>
        <tr>
            <td><%= est.getNombre() %></td>
            <td><%= est.getApellido() %></td>
            <td><%= est.getTipoDocumento() %></td>
            <td><%= est.getDocumento() %></td>
            <td><%= est.getTelefono() %></td>
            <td><%= est.getCorreo() %></td>
            <td><%= est.getGrado() %></td>
        </tr>
        <%
                }
            } else {
        %>
        <tr>
            <td colspan="7">No hay estudiantes registrados.</td>
        </tr>
        <%
            }
        %>
        </tbody>
    </table>
</body>
</html>
