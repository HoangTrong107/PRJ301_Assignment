package controller;

import dao.EmployeeDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/search") // GET /search
public class SearchServlet extends HttpServlet {
    private final EmployeeDAO dao = new EmployeeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        Integer mode = null;
        try {
            String m = req.getParameter("mode");
            if (m != null && !m.isEmpty()) mode = Integer.parseInt(m);
        } catch (NumberFormatException ignored) {}

        try {
            req.setAttribute("data", dao.searchByName(name, mode));
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
        }
        req.getRequestDispatcher("/view/search.jsp").forward(req, resp);
    }
}
