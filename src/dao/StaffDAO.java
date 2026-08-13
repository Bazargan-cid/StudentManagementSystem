package dao;

import database.DBConnection;
import model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StaffDAO {

    private int insertStaff(Staff s, Connection conn) throws SQLException {
        String sql = "INSERT INTO Staff (userID, fullName, email, password, loginStatus, phoneNumber, department) VALUES (?,?,?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, s.getUserID());
            ps.setString(2, s.getFullName());
            ps.setString(3, s.getEmail());
            ps.setString(4, s.getPassword());
            ps.setBoolean(5, s.isLoginStatus());
            ps.setString(6, s.getPhoneNumber());
            ps.setString(7, s.getDepartment());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    s.setStaffID(id);
                    return id;
                }
            }
        }
        return -1;
    }

    public void addLecturer(Lecturer l) {
        try (Connection conn = DBConnection.getConnection()) {
            insertStaff(l, conn);
            try (PreparedStatement ps = conn.prepareStatement("INSERT INTO Lecturer (staffID, specialization) VALUES (?,?)")) {
                ps.setInt(1, l.getStaffID());
                ps.setString(2, l.getSpecialization());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("Error adding lecturer: " + e.getMessage());
        }
    }

    public void addAdministrator(Administrator a) {
        try (Connection conn = DBConnection.getConnection()) {
            insertStaff(a, conn);
            try (PreparedStatement ps = conn.prepareStatement("INSERT INTO Administrator (staffID, position) VALUES (?,?)")) {
                ps.setInt(1, a.getStaffID());
                ps.setString(2, a.getPosition());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("Error adding administrator: " + e.getMessage());
        }
    }

    public void addResearchAssistant(ResearchAssistant r) {
        try (Connection conn = DBConnection.getConnection()) {
            insertStaff(r, conn);
            try (PreparedStatement ps = conn.prepareStatement("INSERT INTO ResearchAssistant (staffID, researchArea) VALUES (?,?)")) {
                ps.setInt(1, r.getStaffID());
                ps.setString(2, r.getResearchArea());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("Error adding research assistant: " + e.getMessage());
        }
    }

    public void addScholarshipOfficer(ScholarshipOfficer so) {
        try (Connection conn = DBConnection.getConnection()) {
            insertStaff(so, conn);
            try (PreparedStatement ps = conn.prepareStatement("INSERT INTO ScholarshipOfficer (staffID) VALUES (?)")) {
                ps.setInt(1, so.getStaffID());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("Error adding scholarship officer: " + e.getMessage());
        }
    }

    public List<Staff> getAllStaff() {
        List<Staff> list = new ArrayList<>();
        String sql = "SELECT * FROM Staff";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Staff(
                    rs.getInt("staffID"), rs.getString("userID"),
                    rs.getString("fullName"), rs.getString("email"),
                    rs.getString("password"), rs.getBoolean("loginStatus"),
                    rs.getString("phoneNumber"), rs.getString("department")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error getting staff: " + e.getMessage());
        }
        return list;
    }

    public Staff getStaffByID(int id) {
        String sql = "SELECT * FROM Staff WHERE staffID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Staff(
                        rs.getInt("staffID"), rs.getString("userID"),
                        rs.getString("fullName"), rs.getString("email"),
                        rs.getString("password"), rs.getBoolean("loginStatus"),
                        rs.getString("phoneNumber"), rs.getString("department")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error getting staff: " + e.getMessage());
        }
        return null;
    }

    public void updateStaff(Staff s) {
        String sql = "UPDATE Staff SET userID=?, fullName=?, email=?, password=?, loginStatus=?, phoneNumber=?, department=? WHERE staffID=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getUserID());
            ps.setString(2, s.getFullName());
            ps.setString(3, s.getEmail());
            ps.setString(4, s.getPassword());
            ps.setBoolean(5, s.isLoginStatus());
            ps.setString(6, s.getPhoneNumber());
            ps.setString(7, s.getDepartment());
            ps.setInt(8, s.getStaffID());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error updating staff: " + e.getMessage());
        }
    }

    public void deleteStaff(int id) {
        String sql = "DELETE FROM Staff WHERE staffID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error deleting staff: " + e.getMessage());
        }
    }
}
