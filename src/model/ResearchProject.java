package model;

import java.sql.Date;

public class ResearchProject {
    private int projectID;
    private int studentID;
    private int staffID;
    private String projectTitle;
    private String researchArea;
    private Date startDate;
    private Date endDate;
    private String status;

    public ResearchProject() {}

    public ResearchProject(int projectID, int studentID, int staffID, String projectTitle,
                           String researchArea, Date startDate, Date endDate, String status) {
        this.projectID = projectID;
        this.studentID = studentID;
        this.staffID = staffID;
        this.projectTitle = projectTitle;
        this.researchArea = researchArea;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public int getProjectID() { return projectID; }
    public void setProjectID(int projectID) { this.projectID = projectID; }

    public int getStudentID() { return studentID; }
    public void setStudentID(int studentID) { this.studentID = studentID; }

    public int getStaffID() { return staffID; }
    public void setStaffID(int staffID) { this.staffID = staffID; }

    public String getProjectTitle() { return projectTitle; }
    public void setProjectTitle(String projectTitle) { this.projectTitle = projectTitle; }

    public String getResearchArea() { return researchArea; }
    public void setResearchArea(String researchArea) { this.researchArea = researchArea; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }

    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "ResearchProject{ID=" + projectID + ", title=" + projectTitle + "}";
    }
}
