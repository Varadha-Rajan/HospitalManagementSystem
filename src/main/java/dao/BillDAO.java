package dao;

import java.sql.*;
import utils.DBUtil;

public class BillDAO {

    public static boolean createBill(int patientId, int doctorId, int appointmentId, double totalAmount) throws SQLException {
        String sql = "INSERT INTO bills(patient_id, doctor_id, appointment_id, total_amount) VALUES (?,?,?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, patientId);
            ps.setInt(2, doctorId);
            ps.setInt(3, appointmentId);
            ps.setDouble(4, totalAmount);
            return ps.executeUpdate() == 1;
        }
    }

    // ⚠️ Resource leak warning if you keep this version
    public static ResultSet getBillsByPatient(int patientId) throws SQLException {
        String sql = "SELECT * FROM bills WHERE patient_id = ?";
        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, patientId);
        return ps.executeQuery();
        // ⚠️ Caller MUST close ResultSet, PreparedStatement, and Connection
    }
}
