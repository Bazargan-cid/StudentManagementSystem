package dao;

import database.DBConnection;
import model.Enrollment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {

    public void addEnrollment(Enrollment e) {
        String sql = "INSERT INTO Enrollment (studentID, courseCode, enrollmentDate) VALUES (?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, e.getStudentID());
            ps.setString(2, e.getCourseCode());
            ps.setDate(3, e.getEnrollmentDate());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error adding enrollment: " + ex.getMessage());
        }
    }

    public List<Enrollment> getAllEnrollments() {
        List<Enrollment> list = new ArrayList<>();
        String sql = "SELECT * FROM Enrollment";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Enrollment(
                    rs.getInt("enrollmentID"), rs.getInt("studentID"),
                    rs.getString("courseCode"), rs.getDate("enrollmentDate")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error getting enrollments: " + e.getMessage());
        }
        return list;
    }

    public List<Enrollment> getEnrollmentsByStudent(int studentID) {
        List<Enrollment> list = new ArrayList<>();
        String sql = "SELECT * FROM Enrollment WHERE studentID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentID);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Enrollment(
                        rs.getInt("enrollmentID"), rs.getInt("studentID"),
                        rs.getString("courseCode"), rs.getDate("enrollmentDate")
                    ));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error getting enrollments: " + e.getMessage());
        }
        return list;
    }

    public void deleteEnrollment(int enrollmentID) {
        String sql = "DELETE FROM Enrollment WHERE enrollmentID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, enrollmentID);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error deleting enrollment: " + e.getMessage());
        }
    }
}
