package servlet;

import dao.AppointmentDAO;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/CancelAppointment")
public class CancelAppointmentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp?error=Please+login");
            return;
        }
        User user = (User) session.getAttribute("user");
        try {
            int appointmentId = Integer.parseInt(request.getParameter("appointmentId"));
            // Optional: you can verify actor is either patient or doctor associated with the appointment before cancelling
            boolean ok = AppointmentDAO.cancelAppointment(appointmentId, user.getId());
            if (ok) {
                response.sendRedirect("ViewAppointments?msg=Cancelled");
            } else {
                response.sendRedirect("ViewAppointments?error=Unable+to+cancel");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("ViewAppointments?error=Invalid+id");
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("ViewAppointments?error=Database+error");
        }
    }
}
