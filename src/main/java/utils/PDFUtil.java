package utils;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;

public class PDFUtil {
    public static void generateBillPDF(String filename, String patientName, String doctorName, double amount) throws Exception {
        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(filename));
        document.open();

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
        Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 12);

        document.add(new Paragraph("Hospital Management System", titleFont));
        document.add(new Paragraph(" "));
        document.add(new Paragraph("Patient: " + patientName, normalFont));
        document.add(new Paragraph("Doctor: " + doctorName, normalFont));
        document.add(new Paragraph("Amount: ₹" + amount, normalFont));
        document.add(new Paragraph("Date: " + new java.util.Date(), normalFont));

        document.close();
    }
}
