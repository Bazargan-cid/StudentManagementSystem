package dao;

import database.DBConnection;
import model.ResearchProject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResearchProjectDAO {

    public void addProject(ResearchProject p) {
        String sql = "INSERT INTO ResearchProject (studentID, staffID, projectTitle, researchArea, startDate, endDate, status) VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getStudentID());
            ps.setInt(2, p.getStaffID());
            ps.setString(3, p.getProjectTitle());
            ps.setString(4, p.getResearchArea());
            ps.setDate(5, p.getStartDate());
            ps.setDate(6, p.getEndDate());
            ps.setString(7, p.getStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error adding project: " + e.getMessage());
        }
    }

    public List<ResearchProject> getAllProjects() {
        List<ResearchProject> list = new ArrayList<>();
        String sql = "SELECT * FROM ResearchProject";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new ResearchProject(
                    rs.getInt("projectID"), rs.getInt("studentID"),
                    rs.getInt("staffID"), rs.getString("projectTitle"),
                    rs.getString("researchArea"), rs.getDate("startDate"),
                    rs.getDate("endDate"), rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error getting projects: " + e.getMessage());
        }
        return list;
    }

    public ResearchProject getProjectByID(int id) {
        String sql = "SELECT * FROM ResearchProject WHERE projectID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new ResearchProject(
                        rs.getInt("projectID"), rs.getInt("studentID"),
                        rs.getInt("staffID"), rs.getString("projectTitle"),
                        rs.getString("researchArea"), rs.getDate("startDate"),
                        rs.getDate("endDate"), rs.getString("status")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error getting project: " + e.getMessage());
        }
        return null;
    }

    public void updateProject(ResearchProject p) {
        String sql = "UPDATE ResearchProject SET studentID=?, staffID=?, projectTitle=?, researchArea=?, startDate=?, endDate=?, status=? WHERE projectID=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getStudentID());
            ps.setInt(2, p.getStaffID());
            ps.setString(3, p.getProjectTitle());
            ps.setString(4, p.getResearchArea());
            ps.setDate(5, p.getStartDate());
            ps.setDate(6, p.getEndDate());
            ps.setString(7, p.getStatus());
            ps.setInt(8, p.getProjectID());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error updating project: " + e.getMessage());
        }
    }

    public void deleteProject(int id) {
        String sql = "DELETE FROM ResearchProject WHERE projectID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error deleting project: " + e.getMessage());
        }
    }
}
