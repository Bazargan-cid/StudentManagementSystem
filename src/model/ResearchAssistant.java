package model;

public class ResearchAssistant extends Staff {
    private String researchArea;

    public ResearchAssistant() {}

    public ResearchAssistant(int staffID, String userID, String fullName, String email,
                             String password, boolean loginStatus, String phoneNumber,
                             String department, String researchArea) {
        super(staffID, userID, fullName, email, password, loginStatus, phoneNumber, department);
        this.researchArea = researchArea;
    }

    public String getResearchArea() { return researchArea; }
    public void setResearchArea(String researchArea) { this.researchArea = researchArea; }
}
