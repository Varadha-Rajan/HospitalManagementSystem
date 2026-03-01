package servlet;

import dao.AppointmentDAO;
import model.Appointment;
import model.User;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.sql.SQLException;

@WebServlet("/BookAppointmentServlet")
public class BookAppointmentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");

        if (user == null || !"PATIENT".equals(user.getRole())) {
            response.sendRedirect("login.jsp?error=Patient+login+required");
            return;
        }

        try {
            int doctorId = Integer.parseInt(request.getParameter("doctorId"));

            // ✅ Get parameters with matching names from JSP
            String dateStr = request.getParameter("date");
            String timeStr = request.getParameter("time");

            // ✅ Ensure valid input
            if (dateStr == null || timeStr == null || dateStr.isEmpty() || timeStr.isEmpty()) {
                response.sendRedirect("book-appointment.jsp?error=Invalid+date+or+time");
                return;
            }

            Date date = Date.valueOf(dateStr); // yyyy-MM-dd
            Time time = Time.valueOf(timeStr + ":00"); // HH:mm:ss
            String notes = request.getParameter("notes");

            // ✅ Check if slot is available
            if (!AppointmentDAO.isSlotAvailable(doctorId, date, time)) {
                response.sendRedirect("book-appointment.jsp?error=Slot+already+taken");
                return;
            }

            // ✅ Create appointment
            Appointment a = new Appointment();
            a.setDoctorId(doctorId);
            a.setPatientId(user.getId());
            a.setDate(date);
            a.setTime(time);
            a.setNotes(notes);

            if (AppointmentDAO.createAppointment(a)) {
                response.sendRedirect("appointments-patient.jsp?msg=Appointment+booked");
            } else {
                response.sendRedirect("book-appointment.jsp?error=Booking+failed");
            }
        } catch (NumberFormatException | SQLException e) {
            throw new ServletException("Error processing appointment: " + e.getMessage(), e);
        }
    }
}
