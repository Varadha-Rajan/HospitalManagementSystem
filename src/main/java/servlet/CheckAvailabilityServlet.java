package servlet;

import dao.AppointmentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

@WebServlet("/CheckAvailability")
public class CheckAvailabilityServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String doctorIdStr = request.getParameter("doctorId");
        String dateStr = request.getParameter("date");
        String timeStr = request.getParameter("time");

        response.setContentType("application/json;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            // Parse request parameters
            int doctorId = Integer.parseInt(doctorIdStr);
            LocalDate date = LocalDate.parse(dateStr);
            LocalTime time = LocalTime.parse(timeStr);

            // Convert to java.sql.Date and java.sql.Time
            java.sql.Date sqlDate = java.sql.Date.valueOf(date);
            java.sql.Time sqlTime = java.sql.Time.valueOf(time);

            // Check availability
            boolean available = AppointmentDAO.isSlotAvailable(doctorId, sqlDate, sqlTime);

            // Return result as JSON
            out.print("{\"available\":" + available + "}");
        } catch (Exception e) {
            response.setContentType("application/json");
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().print("{\"error\":\"Invalid parameters or server error.\"}");
            e.printStackTrace(); // Optional: for server-side debugging
        }
    }
}
