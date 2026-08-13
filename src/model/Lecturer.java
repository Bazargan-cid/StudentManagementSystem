package model;

public class Lecturer extends Staff {
    private String specialization;

    public Lecturer() {}

    public Lecturer(int staffID, String userID, String fullName, String email,
                    String password, boolean loginStatus, String phoneNumber,
                    String department, String specialization) {
        super(staffID, userID, fullName, email, password, loginStatus, phoneNumber, department);
        this.specialization = specialization;
    }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
}
