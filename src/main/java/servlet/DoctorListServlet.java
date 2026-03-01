package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.User;
import utils.DBUtil;

@WebServlet("/Doctors")
public class DoctorListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<User> doctors = new ArrayList<>();
        String sql = "SELECT id, fname, lname, spec FROM users WHERE role = 'DOCTOR'";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                User d = new User();
                d.setId(rs.getInt("id"));
                d.setFname(rs.getString("fname"));
                d.setLname(rs.getString("lname"));
                d.setSpec(rs.getString("spec"));
                doctors.add(d);
            }
            request.setAttribute("doctors", doctors);
            request.getRequestDispatcher("book-appointment.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("dashboard.jsp?error=Unable+to+load+doctors");
        }
    }
}
