package com.emergency.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import com.emergency.user.EmergencyContact;
import com.emergency.user.User;

public class JdbcManager {
    private final String jdbcUrl;
    private final String username;
    private final String password;

    public JdbcManager(String jdbcUrl, String username, String password) {
        this.jdbcUrl = jdbcUrl;
        this.username = username;
        this.password = password;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(jdbcUrl, username, password);
    }

    public void createTablesIfNotExist() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS users ("
                + "user_id VARCHAR(50) PRIMARY KEY, "
                + "full_name VARCHAR(100), "
                + "phone VARCHAR(20), "
                + "city VARCHAR(50))";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        }
    }

    public void insertUser(User user) throws SQLException {
        String sql = "INSERT INTO users (user_id, full_name, phone, city) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user.getUserId());
            pstmt.setString(2, user.getFullName());
            pstmt.setString(3, user.getPhoneNumber());
            pstmt.setString(4, user.getCity());
            pstmt.executeUpdate();
        }
    }

    public List<User> fetchAllUsers() throws SQLException {
        List<User> list = new ArrayList<>();
        String sql = "SELECT user_id, full_name, phone, city FROM users";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                list.add(new User(
                        rs.getString("user_id"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("city"),
                        new EmergencyContact("N/A", "N/A", "0000000")));
            }
        }
        return list;
    }

    public void updateUserCity(String userId, String newCity) throws SQLException {
        String sql = "UPDATE users SET city = ? WHERE user_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, newCity);
            pstmt.setString(2, userId);
            pstmt.executeUpdate();
        }
    }

    public void deleteUser(String userId) throws SQLException {
        String sql = "DELETE FROM users WHERE user_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, userId);
            pstmt.executeUpdate();
        }
    }
}
