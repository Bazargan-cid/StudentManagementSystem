package model;

public class Administrator extends Staff {
    private String position;

    public Administrator() {}

    public Administrator(int staffID, String userID, String fullName, String email,
                         String password, boolean loginStatus, String phoneNumber,
                         String department, String position) {
        super(staffID, userID, fullName, email, password, loginStatus, phoneNumber, department);
        this.position = position;
    }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
}
