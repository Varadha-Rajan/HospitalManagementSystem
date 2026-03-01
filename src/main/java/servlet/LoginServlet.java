package servlet;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;
import utils.PasswordUtil;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String passHash = PasswordUtil.hash(password);

        try {
            if (UserDAO.validateLogin(email, passHash)) {
                User user = UserDAO.findByEmail(email);
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                // Role based redirect
                String role = user.getRole();
                if ("ADMIN".equals(role)) {
                    response.sendRedirect("admin-dashboard.jsp");
                } else if ("DOCTOR".equals(role)) {
                    response.sendRedirect("doctor-dashboard.jsp");
                } else {
                    response.sendRedirect("dashboard.jsp");
                }
            } else {
                response.sendRedirect("login.jsp?error=Invalid+credentials");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            response.sendRedirect("login.jsp?error=" + java.net.URLEncoder.encode(ex.getMessage(), "UTF-8"));
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("login.jsp");
    }
}
