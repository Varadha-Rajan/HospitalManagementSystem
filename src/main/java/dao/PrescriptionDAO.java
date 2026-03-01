package dao;

import model.Prescription;
import utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionDAO {

    // Insert prescription
    public static boolean createPrescription(Prescription p) throws SQLException {
        String sql = "INSERT INTO prescriptions (appointment_id, doctor_id, patient_id, medicines, notes, created_at) " +
                     "VALUES (?, ?, ?, ?, ?, NOW())";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getAppointmentId());
            ps.setInt(2, p.getDoctorId());
            ps.setInt(3, p.getPatientId());
            ps.setString(4, p.getMedicines());
            ps.setString(5, p.getNotes());
            return ps.executeUpdate() == 1;
        }
    }

    // Get prescriptions by doctor
    public static List<Prescription> getPrescriptionsByDoctor(int doctorId) throws SQLException {
        List<Prescription> list = new ArrayList<>();
        String sql = "SELECT * FROM prescriptions WHERE doctor_id = ? ORDER BY created_at DESC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, doctorId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Prescription p = new Prescription();
                    p.setId(rs.getInt("id"));
                    p.setAppointmentId(rs.getInt("appointment_id"));
                    p.setDoctorId(rs.getInt("doctor_id"));
                    p.setPatientId(rs.getInt("patient_id"));
                    p.setMedicines(rs.getString("medicines"));
                    p.setNotes(rs.getString("notes"));
                    p.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                    list.add(p);
                }
            }
        }
        return list;
    }

    // Get prescriptions by patient
    public static List<Prescription> getPrescriptionsByPatient(int patientId) throws SQLException {
        List<Prescription> list = new ArrayList<>();
        String sql = "SELECT * FROM prescriptions WHERE patient_id = ? ORDER BY created_at DESC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, patientId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Prescription p = new Prescription();
                    p.setId(rs.getInt("id"));
                    p.setAppointmentId(rs.getInt("appointment_id"));
                    p.setDoctorId(rs.getInt("doctor_id"));
                    p.setPatientId(rs.getInt("patient_id"));
                    p.setMedicines(rs.getString("medicines"));
                    p.setNotes(rs.getString("notes"));
                    p.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                    list.add(p);
                }
            }
        }
        return list;
    }
}
