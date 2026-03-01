package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Appointment;
import utils.DBUtil;

public class AppointmentDAO {

    // ✅ Check slot availability
    public static boolean isSlotAvailable(int doctorId, Date date, Time time) throws SQLException {
        String sql = "SELECT COUNT(*) FROM appointments WHERE doctor_id=? AND appointment_date=? AND appointment_time=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, doctorId);
            ps.setDate(2, date);
            ps.setTime(3, time);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) == 0;
                }
            }
        }
        return false;
    }

    // ✅ Create appointment
    public static boolean createAppointment(Appointment a) throws SQLException {
        String sql = "INSERT INTO appointments (doctor_id, patient_id, appointment_date, appointment_time, notes) VALUES (?,?,?,?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getDoctorId());
            ps.setInt(2, a.getPatientId());
            ps.setDate(3, a.getDate());
            ps.setTime(4, a.getTime());
            ps.setString(5, a.getNotes());
            return ps.executeUpdate() == 1;
        }
    }

    // ✅ Cancel appointment
    public static boolean cancelAppointment(int appointmentId, int userId) throws SQLException {
        String sql = "DELETE FROM appointments WHERE id=? AND (patient_id=? OR doctor_id=?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, appointmentId);
            ps.setInt(2, userId);
            ps.setInt(3, userId);
            return ps.executeUpdate() > 0;
        }
    }

    // ✅ Get appointments by patient
    public static List<Appointment> getAppointmentsByPatient(int patientId) throws SQLException {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT * FROM appointments WHERE patient_id=? ORDER BY appointment_date DESC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, patientId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Appointment a = new Appointment();
                    a.setId(rs.getInt("id"));
                    a.setDoctorId(rs.getInt("doctor_id"));
                    a.setPatientId(rs.getInt("patient_id"));
                    a.setDate(rs.getDate("appointment_date"));
                    a.setTime(rs.getTime("appointment_time"));
                    a.setNotes(rs.getString("notes"));
                    list.add(a);
                }
            }
        }
        return list;
    }

    // ✅ Get appointments by doctor
    public static List<Appointment> getAppointmentsByDoctor(int doctorId) throws SQLException {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT * FROM appointments WHERE doctor_id=? ORDER BY appointment_date DESC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, doctorId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Appointment a = new Appointment();
                    a.setId(rs.getInt("id"));
                    a.setDoctorId(rs.getInt("doctor_id"));
                    a.setPatientId(rs.getInt("patient_id"));
                    a.setDate(rs.getDate("appointment_date"));
                    a.setTime(rs.getTime("appointment_time"));
                    a.setNotes(rs.getString("notes"));
                    list.add(a);
                }
            }
        }
        return list;
    }
}
