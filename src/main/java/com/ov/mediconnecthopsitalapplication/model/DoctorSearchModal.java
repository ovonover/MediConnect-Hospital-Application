package com.ov.mediconnecthopsitalapplication.model;

public class DoctorSearchModal {
    String DoctorID;
    String Name;
    String Specialization;
    int PhoneNo;
    String EmailID;

    public DoctorSearchModal(String doctorID, String name, String specialization, int phoneNo, String emailID) {
        DoctorID = doctorID;
        Name = name;
        Specialization = specialization;
        PhoneNo = phoneNo;
        EmailID = emailID;
    }

    public String getDoctorID() {
        return DoctorID;
    }

    public void setDoctorID(String doctorID) {
        DoctorID = doctorID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getSpecialization() {
        return Specialization;
    }

    public void setSpecialization(String specialization) {
        Specialization = specialization;
    }

    public int getPhoneNo() {
        return PhoneNo;
    }

    public void setPhoneNo(int phoneNo) {
        PhoneNo = phoneNo;
    }

    public String getEmailID() {
        return EmailID;
    }

    public void setEmailID(String emailID) {
        EmailID = emailID;
    }
}
