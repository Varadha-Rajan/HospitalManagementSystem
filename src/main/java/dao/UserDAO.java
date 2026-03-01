package dao;

import model.User;
import utils.DBUtil;

import java.sql.*;

public class UserDAO {

    // Register new user
    public static boolean createUser(User u) throws SQLException {
        String sql = "INSERT INTO users (fname,lname,email,contact,password_hash,role,spec) VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getFname());
            ps.setString(2, u.getLname());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getContact());
            ps.setString(5, u.getPasswordHash());
            ps.setString(6, u.getRole());
            ps.setString(7, u.getSpec());
            return ps.executeUpdate() == 1;
        }
    }

    // Find user by email
    public static User findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM users WHERE email = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setId(rs.getInt("id"));
                    u.setFname(rs.getString("fname"));
                    u.setLname(rs.getString("lname"));
                    u.setEmail(rs.getString("email"));
                    u.setContact(rs.getString("contact"));
                    u.setPasswordHash(rs.getString("password_hash"));
                    u.setRole(rs.getString("role"));
                    u.setSpec(rs.getString("spec"));
                    return u;
                }
                return null;
            }
        }
    }

    // Validate login
    public static boolean validateLogin(String email, String passwordHash) throws SQLException {
        User u = findByEmail(email);
        return u != null && u.getPasswordHash().equals(passwordHash);
    }
}
