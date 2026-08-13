package dao;

import database.DBConnection;
import model.Course;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    public void addCourse(Course c) {
        String sql = "INSERT INTO Course (courseCode, courseName, creditHour) VALUES (?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getCourseCode());
            ps.setString(2, c.getCourseName());
            ps.setInt(3, c.getCreditHour());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error adding course: " + e.getMessage());
        }
    }

    public List<Course> getAllCourses() {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM Course";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Course(
                    rs.getString("courseCode"),
                    rs.getString("courseName"),
                    rs.getInt("creditHour")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error getting courses: " + e.getMessage());
        }
        return list;
    }

    public Course getCourseByCode(String code) {
        String sql = "SELECT * FROM Course WHERE courseCode = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Course(rs.getString("courseCode"), rs.getString("courseName"), rs.getInt("creditHour"));
            }
        } catch (SQLException e) {
            System.out.println("Error getting course: " + e.getMessage());
        }
        return null;
    }

    public void updateCourse(Course c) {
        String sql = "UPDATE Course SET courseName=?, creditHour=? WHERE courseCode=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getCourseName());
            ps.setInt(2, c.getCreditHour());
            ps.setString(3, c.getCourseCode());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error updating course: " + e.getMessage());
        }
    }

    public void deleteCourse(String code) {
        String sql = "DELETE FROM Course WHERE courseCode = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error deleting course: " + e.getMessage());
        }
    }
}
