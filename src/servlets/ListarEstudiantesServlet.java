package servlets;

import dao.EstudianteDAO;
import model.Estudiante;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/ListarEstudiantesServlet")
public class ListarEstudiantesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        EstudianteDAO dao = new EstudianteDAO();
        List<Estudiante> estudiantes = dao.listarEstudiantes();

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Lista de Estudiantes</title></head><body>");
        out.println("<h2>Lista de Estudiantes Registrados</h2>");
        out.println("<table border='1'>");
        out.println(
                "<tr><th>Nombre</th><th>Apellido</th><th>Tipo Doc</th><th>Documento</th><th>Teléfono</th><th>Correo</th><th>Grado</th></tr>");

        for (Estudiante est : estudiantes) {
            out.println("<tr>");
            out.println("<td>" + est.getNombre() + "</td>");
            out.println("<td>" + est.getApellido() + "</td>");
            out.println("<td>" + est.getTipoDocumento() + "</td>");
            out.println("<td>" + est.getDocumento() + "</td>");
            out.println("<td>" + est.getTelefono() + "</td>");
            out.println("<td>" + est.getCorreo() + "</td>");
            out.println("<td>" + est.getGrado() + "</td>");
            out.println("</tr>");
        }

        out.println("</table>");
        out.println("</body></html>");
    }
}
