package servlet;

import dao.BillDAO;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.User;
import utils.PDFUtil;



import java.io.File;
import java.io.IOException;

@WebServlet("/BillServlet")
public class BillServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            HttpSession session = req.getSession();
            User doctor = (User) session.getAttribute("user");

            int doctorId = doctor.getId();
            int appointmentId = Integer.parseInt(req.getParameter("appointmentId"));
            int patientId = Integer.parseInt(req.getParameter("patientId"));
            double amount = Double.parseDouble(req.getParameter("amount"));

            // Save in DB
            BillDAO.createBill(patientId, doctorId, appointmentId, amount);

            // Generate PDF
            String filePath = getServletContext().getRealPath("/") + "bills/";
            File dir = new File(filePath);
            if (!dir.exists()) dir.mkdirs();

            String pdfFile = filePath + "bill_" + System.currentTimeMillis() + ".pdf";
            PDFUtil.generateBillPDF(pdfFile, "Patient ID: " + patientId, "Doctor ID: " + doctorId, amount);

            // Redirect
            resp.sendRedirect("doctor-dashboard.jsp?msg=Bill+generated");

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("doctor-dashboard.jsp?error=Bill+failed");
        }
    }
}
