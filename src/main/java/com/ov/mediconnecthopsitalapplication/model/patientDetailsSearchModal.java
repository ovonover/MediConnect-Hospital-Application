package com.ov.mediconnecthopsitalapplication.model;

public class patientDetailsSearchModal {
    String PatientDetailsID;
    String DoctorID;
    String PatientID;
    String Ailment;
    String Description;
    int CheckupVisitNumber;
    int ConsFees;
    int OtherExpenses;

    public patientDetailsSearchModal(String patientDetailsID, String doctorID, String patientID, String ailment, String description, int checkupVisitNumber, int consFees, int otherExpenses) {
        PatientDetailsID = patientDetailsID;
        DoctorID = doctorID;
        PatientID = patientID;
        Ailment = ailment;
        Description = description;
        CheckupVisitNumber = checkupVisitNumber;
        ConsFees = consFees;
        OtherExpenses = otherExpenses;
    }

    public String getPatientDetailsID() {
        return PatientDetailsID;
    }

    public void setPatientDetailsID(String patientDetailsID) {
        PatientDetailsID = patientDetailsID;
    }

    public String getDoctorID() {
        return DoctorID;
    }

    public void setDoctorID(String doctorID) {
        DoctorID = doctorID;
    }

    public String getPatientID() {
        return PatientID;
    }

    public void setPatientID(String patientID) {
        PatientID = patientID;
    }

    public String getAilment() {
        return Ailment;
    }

    public void setAilment(String ailment) {
        Ailment = ailment;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public int getCheckupVisitNumber() {
        return CheckupVisitNumber;
    }

    public void setCheckupVisitNumber(int checkupVisitNumber) {
        CheckupVisitNumber = checkupVisitNumber;
    }

    public int getConsFees() {
        return ConsFees;
    }

    public void setConsFees(int consFees) {
        ConsFees = consFees;
    }

    public int getOtherExpenses() {
        return OtherExpenses;
    }

    public void setOtherExpenses(int otherExpenses) {
        OtherExpenses = otherExpenses;
    }
}
