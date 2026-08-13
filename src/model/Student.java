package model;

public class Student {
    private int studentID;
    private String userID;
    private String fullName;
    private String email;
    private String password;
    private boolean loginStatus;
    private String phoneNumber;
    private int intakeYear;
    private double cgpa;
    private String program;
    private boolean scholarshipStatus;
    private String scholarshipName;

    public Student() {}

    public Student(int studentID, String userID, String fullName, String email,
                   String password, boolean loginStatus, String phoneNumber,
                   int intakeYear, double cgpa, String program,
                   boolean scholarshipStatus, String scholarshipName) {
        this.studentID = studentID;
        this.userID = userID;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.loginStatus = loginStatus;
        this.phoneNumber = phoneNumber;
        this.intakeYear = intakeYear;
        this.cgpa = cgpa;
        this.program = program;
        this.scholarshipStatus = scholarshipStatus;
        this.scholarshipName = scholarshipName;
    }

    public int getStudentID() { return studentID; }
    public void setStudentID(int studentID) { this.studentID = studentID; }

    public String getUserID() { return userID; }
    public void setUserID(String userID) { this.userID = userID; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean isLoginStatus() { return loginStatus; }
    public void setLoginStatus(boolean loginStatus) { this.loginStatus = loginStatus; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public int getIntakeYear() { return intakeYear; }
    public void setIntakeYear(int intakeYear) { this.intakeYear = intakeYear; }

    public double getCgpa() { return cgpa; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }

    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }

    public boolean isScholarshipStatus() { return scholarshipStatus; }
    public void setScholarshipStatus(boolean scholarshipStatus) { this.scholarshipStatus = scholarshipStatus; }

    public String getScholarshipName() { return scholarshipName; }
    public void setScholarshipName(String scholarshipName) { this.scholarshipName = scholarshipName; }

    @Override
    public String toString() {
        return "Student{ID=" + studentID + ", name=" + fullName + ", email=" + email + "}";
    }
}
