package servlets;

import dao.EstudianteDAO;
import model.Estudiante;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/RegistroServlet")
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Obtener datos del formulario
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String tipoDocumento = request.getParameter("tipo_documento");
        String documento = request.getParameter("documento");
        String telefono = request.getParameter("telefono");
        String correo = request.getParameter("correo");
        String grado = request.getParameter("grado");

        // 2. Crear objeto Estudiante
        Estudiante estudiante = new Estudiante(nombre, apellido, tipoDocumento, documento, telefono, correo, grado);

        // 3. Guardar con DAO
        EstudianteDAO dao = new EstudianteDAO();
        boolean exito = dao.registrarEstudiante(estudiante);

        // 4. Redirigir según resultado
        if (exito) {
            response.sendRedirect("web/registro_exitoso.html"); // Puedes crear esta página
        } else {
            response.sendRedirect("web/registro_error.html"); // Y esta también
        }
    }
}
