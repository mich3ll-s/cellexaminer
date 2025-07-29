package servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/ResultadoServlet")
public class ResultadoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String mensaje = request.getParameter("mensaje");
        request.setAttribute("mensaje", mensaje);
        request.getRequestDispatcher("/web/resultado.jsp").forward(request, response);
    }
}
