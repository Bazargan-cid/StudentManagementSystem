package model;

public class UndergraduateStudent extends Student {
    private int yearLevel;

    public UndergraduateStudent() {}

    public UndergraduateStudent(int studentID, String userID, String fullName, String email,
                                String password, boolean loginStatus, String phoneNumber,
                                int intakeYear, double cgpa, String program,
                                boolean scholarshipStatus, String scholarshipName, int yearLevel) {
        super(studentID, userID, fullName, email, password, loginStatus, phoneNumber,
              intakeYear, cgpa, program, scholarshipStatus, scholarshipName);
        this.yearLevel = yearLevel;
    }

    public int getYearLevel() { return yearLevel; }
    public void setYearLevel(int yearLevel) { this.yearLevel = yearLevel; }
}
