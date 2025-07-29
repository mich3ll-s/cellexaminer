package servlets;

import dao.EstudianteDAO;
import model.Estudiante;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/ActualizarEstudiante")
public class ActualizarEstudiante extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String tipoDocumento = request.getParameter("tipo_documento");
        String documento = request.getParameter("documento");
        String telefono = request.getParameter("telefono");
        String correo = request.getParameter("correo");
        String grado = request.getParameter("grado");

        Estudiante estudiante = new Estudiante(nombre, apellido, tipoDocumento, documento, telefono, correo, grado);

        EstudianteDAO dao = new EstudianteDAO();
        boolean actualizado = dao.actualizarEstudiante(estudiante);

        if (actualizado) {
            response.sendRedirect("ListarEstudiantesServlet");
        } else {
            response.sendRedirect("web/error_actualizar.html");
        }
    }
}
