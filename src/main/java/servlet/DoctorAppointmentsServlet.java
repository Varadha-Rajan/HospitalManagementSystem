package servlet;

import model.User;
import utils.DBUtil;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/DoctorAppointmentsServlet")
public class DoctorAppointmentsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get user session
        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");

        // Redirect if user is not logged in or not a doctor
        if (user == null || !"DOCTOR".equals(user.getRole())) {
            response.sendRedirect("login.jsp?error=Doctor+login+required");
            return;
        }

        List<String[]> appointments = new ArrayList<>();

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                 "SELECT a.id, a.appointment_date, a.appointment_time, a.notes, " +
                 "u.fname, u.lname, u.id AS patientId " +
                 "FROM appointments a " +
                 "JOIN users u ON a.patient_id = u.id " +
                 "WHERE a.doctor_id = ? " +
                 "ORDER BY a.appointment_date DESC, a.appointment_time DESC"
             )) {

            ps.setInt(1, user.getId());

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    appointments.add(new String[]{
                        rs.getString("id"),                         // Appointment ID
                        rs.getString("patientId"),                 // Patient ID
                        rs.getString("fname") + " " + rs.getString("lname"), // Full Name
                        rs.getString("appointment_date"),          // Date
                        rs.getString("appointment_time"),          // Time
                        rs.getString("notes")                      // Notes
                    });
                }
            }

        } catch (SQLException e) {
            throw new ServletException("Database error while retrieving appointments", e);
        }

        // Set attribute and forward to JSP
        request.setAttribute("appointments", appointments);
        RequestDispatcher rd = request.getRequestDispatcher("doctor-appointments.jsp");
        rd.forward(request, response);
    }
}
