package servlets;

import dao.EstudianteDAO;
import model.Estudiante;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/EditarEstudiante")
public class EditarEstudiante extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String documento = request.getParameter("documento");

        EstudianteDAO dao = new EstudianteDAO();
        Estudiante estudiante = dao.obtenerEstudiantePorDocumento(documento);

        request.setAttribute("estudiante", estudiante);
        request.getRequestDispatcher("/web/editar_estudiante.jsp").forward(request, response);
    }
}
