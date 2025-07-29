package servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import util.ConexionBD;

public class EliminarEstudianteServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String documento = request.getParameter("documento");

        try (Connection conn = ConexionBD.obtenerConexion()) {
            String sql = "DELETE FROM estudiantes WHERE documento = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, documento);
            stmt.executeUpdate();

            response.sendRedirect("ListarEstudiantesServlet");

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error al eliminar estudiante");
        }
    }
}
