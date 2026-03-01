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

@WebServlet("/PatientPrescriptionsServlet")
public class PatientPrescriptionsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");

        if (user == null || !"PATIENT".equals(user.getRole())) {
            response.sendRedirect("login.jsp?error=Patient+login+required");
            return;
        }

        try {
            List<Prescription> prescriptions = PrescriptionDAO.getPrescriptionsByPatient(user.getId());
            request.setAttribute("prescriptions", prescriptions);
            RequestDispatcher rd = request.getRequestDispatcher("patient-prescriptions.jsp");
            rd.forward(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
