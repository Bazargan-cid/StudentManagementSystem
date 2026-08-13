package model;

public class ScholarshipOfficer extends Staff {
    public ScholarshipOfficer() {}

    public ScholarshipOfficer(int staffID, String userID, String fullName, String email,
                              String password, boolean loginStatus,
                              String phoneNumber, String department) {
        super(staffID, userID, fullName, email, password, loginStatus, phoneNumber, department);
    }
}
