package com.ov.mediconnecthopsitalapplication.model;

public class StaffSearchModal {
    String StaffID;
    String StaffName;
    String Password;

    public StaffSearchModal(String staffID, String staffName, String password) {
        StaffID = staffID;
        StaffName = staffName;
        Password = password;
    }

    public String getStaffID() {
        return StaffID;
    }

    public void setStaffID(String staffID) {
        StaffID = staffID;
    }

    public String getStaffName() {
        return StaffName;
    }

    public void setStaffName(String staffName) {
        StaffName = staffName;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }
}
