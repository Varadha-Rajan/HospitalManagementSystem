package servlet;

import dao.UserDAO;
import model.User;
import utils.PasswordUtil;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String fname = request.getParameter("fname");
        String lname = request.getParameter("lname");
        String email = request.getParameter("email");
        String contact = request.getParameter("contact");
        String password = request.getParameter("password");
        String role = request.getParameter("role");
        String spec = request.getParameter("spec");

        if (role == null || role.isEmpty()) role = "PATIENT";
        String hash = PasswordUtil.hash(password);

        User u = new User();
        u.setFname(fname);
        u.setLname(lname);
        u.setEmail(email);
        u.setContact(contact);
        u.setPasswordHash(hash);
        u.setRole(role.toUpperCase());
        u.setSpec(spec);

        try {
            boolean ok = UserDAO.createUser(u);
            if (ok) {
                response.sendRedirect("login.jsp?msg=Registered+successfully");
            } else {
                response.sendRedirect("register.jsp?error=Unable+to+register");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("register.jsp?error=Database+error");
        }
    }
}
