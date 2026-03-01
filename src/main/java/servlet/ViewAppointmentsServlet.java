package servlet;

import dao.AppointmentDAO;
import model.Appointment;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/ViewAppointments")
public class ViewAppointmentsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp?error=Please+login");
            return;
        }
        User user = (User) session.getAttribute("user");
        try {
            if ("PATIENT".equalsIgnoreCase(user.getRole())) {
                List<Appointment> list = AppointmentDAO.getAppointmentsByPatient(user.getId());
                request.setAttribute("appointments", list);
                request.getRequestDispatcher("appointments-patient.jsp").forward(request, response);
            } else if ("DOCTOR".equalsIgnoreCase(user.getRole())) {
                List<Appointment> list = AppointmentDAO.getAppointmentsByDoctor(user.getId());
                request.setAttribute("appointments", list);
                request.getRequestDispatcher("appointments-doctor.jsp").forward(request, response);
            } else {
                response.sendRedirect("dashboard.jsp?error=Unauthorized");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("dashboard.jsp?error=Database+error");
        }
    }
}
