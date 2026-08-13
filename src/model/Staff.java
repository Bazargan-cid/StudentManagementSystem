package model;

public class Staff {
    private int staffID;
    private String userID;
    private String fullName;
    private String email;
    private String password;
    private boolean loginStatus;
    private String phoneNumber;
    private String department;

    public Staff() {}

    public Staff(int staffID, String userID, String fullName, String email,
                 String password, boolean loginStatus, String phoneNumber, String department) {
        this.staffID = staffID;
        this.userID = userID;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.loginStatus = loginStatus;
        this.phoneNumber = phoneNumber;
        this.department = department;
    }

    public int getStaffID() { return staffID; }
    public void setStaffID(int staffID) { this.staffID = staffID; }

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

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    @Override
    public String toString() {
        return "Staff{ID=" + staffID + ", name=" + fullName + ", email=" + email + "}";
    }
}
