package servlet;

import dao.PrescriptionDAO;
import model.Prescription;
import model.User;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/DoctorPrescriptionsServlet")
public class DoctorPrescriptionsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");

        if (user == null || !"DOCTOR".equals(user.getRole())) {
            response.sendRedirect("login.jsp?error=Doctor+login+required");
            return;
        }

        try {
            List<Prescription> prescriptions = PrescriptionDAO.getPrescriptionsByDoctor(user.getId());
            request.setAttribute("prescriptions", prescriptions);
            RequestDispatcher rd = request.getRequestDispatcher("doctor-prescriptions.jsp");
            rd.forward(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    // Handle new prescription POST
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");

        if (user == null || !"DOCTOR".equals(user.getRole())) {
            response.sendRedirect("login.jsp?error=Doctor+login+required");
            return;
        }

        try {
            int appointmentId = Integer.parseInt(request.getParameter("appointmentId"));
            int patientId = Integer.parseInt(request.getParameter("patientId"));
            String medicines = request.getParameter("medicines");
            String notes = request.getParameter("notes");

            Prescription p = new Prescription();
            p.setAppointmentId(appointmentId);
            p.setDoctorId(user.getId());
            p.setPatientId(patientId);
            p.setMedicines(medicines);
            p.setNotes(notes);

            PrescriptionDAO.createPrescription(p);

            response.sendRedirect("DoctorPrescriptionsServlet");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
