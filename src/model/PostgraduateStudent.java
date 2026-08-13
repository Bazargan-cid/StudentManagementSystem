package model;

public class PostgraduateStudent extends Student {
    private String researchTopic;
    private String thesisStatus;

    public PostgraduateStudent() {}

    public PostgraduateStudent(int studentID, String userID, String fullName, String email,
                               String password, boolean loginStatus, String phoneNumber,
                               int intakeYear, double cgpa, String program,
                               boolean scholarshipStatus, String scholarshipName,
                               String researchTopic, String thesisStatus) {
        super(studentID, userID, fullName, email, password, loginStatus, phoneNumber,
              intakeYear, cgpa, program, scholarshipStatus, scholarshipName);
        this.researchTopic = researchTopic;
        this.thesisStatus = thesisStatus;
    }

    public String getResearchTopic() { return researchTopic; }
    public void setResearchTopic(String researchTopic) { this.researchTopic = researchTopic; }

    public String getThesisStatus() { return thesisStatus; }
    public void setThesisStatus(String thesisStatus) { this.thesisStatus = thesisStatus; }
}
