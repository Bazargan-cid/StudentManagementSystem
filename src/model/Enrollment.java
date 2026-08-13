package model;

import java.sql.Date;

public class Enrollment {
    private int enrollmentID;
    private int studentID;
    private String courseCode;
    private Date enrollmentDate;

    public Enrollment() {}

    public Enrollment(int enrollmentID, int studentID, String courseCode, Date enrollmentDate) {
        this.enrollmentID = enrollmentID;
        this.studentID = studentID;
        this.courseCode = courseCode;
        this.enrollmentDate = enrollmentDate;
    }

    public int getEnrollmentID() { return enrollmentID; }
    public void setEnrollmentID(int enrollmentID) { this.enrollmentID = enrollmentID; }

    public int getStudentID() { return studentID; }
    public void setStudentID(int studentID) { this.studentID = studentID; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public Date getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(Date enrollmentDate) { this.enrollmentDate = enrollmentDate; }

    @Override
    public String toString() {
        return "Enrollment{ID=" + enrollmentID + ", studentID=" + studentID + ", course=" + courseCode + "}";
    }
}
