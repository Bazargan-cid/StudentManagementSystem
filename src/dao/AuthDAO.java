package dao;

import database.DBConnection;
import model.Student;
import model.Staff;

import java.sql.*;

public class AuthDAO {

    public Object login(String userID, String password) {
        // Cek tabel Student dulu
        String sqlStudent = "SELECT * FROM Student WHERE userID = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlStudent)) {
            ps.setString(1, userID);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    setLoginStatus(userID, true, "Student");
                    return new Student(
                        rs.getInt("studentID"), rs.getString("userID"),
                        rs.getString("fullName"), rs.getString("email"),
                        rs.getString("password"), rs.getBoolean("loginStatus"),
                        rs.getString("phoneNumber"), rs.getInt("intakeYear"),
                        rs.getDouble("cgpa"), rs.getString("program"),
                        rs.getBoolean("scholarshipStatus"), rs.getString("scholarshipName")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error checking student login: " + e.getMessage());
        }

        // Kalau tidak ketemu di Student, cek tabel Staff
        String sqlStaff = "SELECT * FROM Staff WHERE userID = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlStaff)) {
            ps.setString(1, userID);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    setLoginStatus(userID, true, "Staff");
                    return new Staff(
                        rs.getInt("staffID"), rs.getString("userID"),
                        rs.getString("fullName"), rs.getString("email"),
                        rs.getString("password"), rs.getBoolean("loginStatus"),
                        rs.getString("phoneNumber"), rs.getString("department")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error checking staff login: " + e.getMessage());
        }

        return null; // login gagal
    }

    public void logout(String userID) {
        // Coba update di Student dulu, lalu Staff
        setLoginStatus(userID, false, "Student");
        setLoginStatus(userID, false, "Staff");
    }

    private void setLoginStatus(String userID, boolean status, String table) {
        String sql = "UPDATE " + table + " SET loginStatus = ? WHERE userID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, status);
            ps.setString(2, userID);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error updating loginStatus: " + e.getMessage());
        }
    }

    public String getRole(String userID) {
        String sqlStudent = "SELECT 1 FROM Student WHERE userID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlStudent)) {
            ps.setString(1, userID);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return "STUDENT";
            }
        } catch (SQLException e) {
            System.out.println("Error getting role: " + e.getMessage());
        }

        String sqlStaff = "SELECT 1 FROM Staff WHERE userID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlStaff)) {
            ps.setString(1, userID);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return "STAFF";
            }
        } catch (SQLException e) {
            System.out.println("Error getting role: " + e.getMessage());
        }

        return null;
    }
}
