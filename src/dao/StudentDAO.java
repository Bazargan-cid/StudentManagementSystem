package dao;

import database.DBConnection;
import model.Student;
import model.UndergraduateStudent;
import model.PostgraduateStudent;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public void addUndergraduate(UndergraduateStudent s) {
        String sql1 = "INSERT INTO Student (userID, fullName, email, password, loginStatus, phoneNumber, intakeYear, cgpa, program, scholarshipStatus, scholarshipName) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        String sql2 = "INSERT INTO UndergraduateStudent (studentID, yearLevel) VALUES (?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps1 = conn.prepareStatement(sql1, Statement.RETURN_GENERATED_KEYS)) {
            ps1.setString(1, s.getUserID());
            ps1.setString(2, s.getFullName());
            ps1.setString(3, s.getEmail());
            ps1.setString(4, s.getPassword());
            ps1.setBoolean(5, s.isLoginStatus());
            ps1.setString(6, s.getPhoneNumber());
            ps1.setInt(7, s.getIntakeYear());
            ps1.setDouble(8, s.getCgpa());
            ps1.setString(9, s.getProgram());
            ps1.setBoolean(10, s.isScholarshipStatus());
            ps1.setString(11, s.getScholarshipName());
            ps1.executeUpdate();
            try (ResultSet rs = ps1.getGeneratedKeys()) {
                if (rs.next()) {
                    try (PreparedStatement ps2 = conn.prepareStatement(sql2)) {
                        ps2.setInt(1, rs.getInt(1));
                        ps2.setInt(2, s.getYearLevel());
                        ps2.executeUpdate();
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error adding undergraduate: " + e.getMessage());
        }
    }

    public void addPostgraduate(PostgraduateStudent s) {
        String sql1 = "INSERT INTO Student (userID, fullName, email, password, loginStatus, phoneNumber, intakeYear, cgpa, program, scholarshipStatus, scholarshipName) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        String sql2 = "INSERT INTO PostgraduateStudent (studentID, researchTopic, thesisStatus) VALUES (?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps1 = conn.prepareStatement(sql1, Statement.RETURN_GENERATED_KEYS)) {
            ps1.setString(1, s.getUserID());
            ps1.setString(2, s.getFullName());
            ps1.setString(3, s.getEmail());
            ps1.setString(4, s.getPassword());
            ps1.setBoolean(5, s.isLoginStatus());
            ps1.setString(6, s.getPhoneNumber());
            ps1.setInt(7, s.getIntakeYear());
            ps1.setDouble(8, s.getCgpa());
            ps1.setString(9, s.getProgram());
            ps1.setBoolean(10, s.isScholarshipStatus());
            ps1.setString(11, s.getScholarshipName());
            ps1.executeUpdate();
            try (ResultSet rs = ps1.getGeneratedKeys()) {
                if (rs.next()) {
                    try (PreparedStatement ps2 = conn.prepareStatement(sql2)) {
                        ps2.setInt(1, rs.getInt(1));
                        ps2.setString(2, s.getResearchTopic());
                        ps2.setString(3, s.getThesisStatus());
                        ps2.executeUpdate();
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error adding postgraduate: " + e.getMessage());
        }
    }

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM Student";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Student(
                    rs.getInt("studentID"), rs.getString("userID"),
                    rs.getString("fullName"), rs.getString("email"),
                    rs.getString("password"), rs.getBoolean("loginStatus"),
                    rs.getString("phoneNumber"), rs.getInt("intakeYear"),
                    rs.getDouble("cgpa"), rs.getString("program"),
                    rs.getBoolean("scholarshipStatus"), rs.getString("scholarshipName")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error getting students: " + e.getMessage());
        }
        return list;
    }

    public Student getStudentByID(int id) {
        String sql = "SELECT * FROM Student WHERE studentID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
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
            System.out.println("Error getting student: " + e.getMessage());
        }
        return null;
    }

    public void updateStudent(Student s) {
        String sql = "UPDATE Student SET userID=?, fullName=?, email=?, password=?, loginStatus=?, phoneNumber=?, intakeYear=?, cgpa=?, program=?, scholarshipStatus=?, scholarshipName=? WHERE studentID=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getUserID());
            ps.setString(2, s.getFullName());
            ps.setString(3, s.getEmail());
            ps.setString(4, s.getPassword());
            ps.setBoolean(5, s.isLoginStatus());
            ps.setString(6, s.getPhoneNumber());
            ps.setInt(7, s.getIntakeYear());
            ps.setDouble(8, s.getCgpa());
            ps.setString(9, s.getProgram());
            ps.setBoolean(10, s.isScholarshipStatus());
            ps.setString(11, s.getScholarshipName());
            ps.setInt(12, s.getStudentID());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error updating student: " + e.getMessage());
        }
    }

    public void deleteStudent(int id) {
        String sql = "DELETE FROM Student WHERE studentID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error deleting student: " + e.getMessage());
        }
    }
}
