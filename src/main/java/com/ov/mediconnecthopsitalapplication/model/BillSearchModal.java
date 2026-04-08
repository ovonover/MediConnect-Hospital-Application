package com.ov.mediconnecthopsitalapplication.model;

public class BillSearchModal {
    int BillID;
    String PatientID;
    String BillDate;
    double BillAmount;
    String ModeOfPayment;

    public BillSearchModal(int billID, String patientID, String billDate, double billAmount, String modeOfPayment) {
        BillID = billID;
        PatientID = patientID;
        BillDate = billDate;
        BillAmount = billAmount;
        ModeOfPayment = modeOfPayment;
    }

    public int getBillID() {
        return BillID;
    }

    public void setBillID(int billID) {
        BillID = billID;
    }

    public String getPatientID() {
        return PatientID;
    }

    public void setPatientID(String patientID) {
        PatientID = patientID;
    }

    public String getBillDate() {
        return BillDate;
    }

    public void setBillDate(String billDate) {
        BillDate = billDate;
    }

    public double getBillAmount() {
        return BillAmount;
    }

    public void setBillAmount(double billAmount) {
        BillAmount = billAmount;
    }

    public String getModeOfPayment() {
        return ModeOfPayment;
    }

    public void setModeOfPayment(String modeOfPayment) {
        ModeOfPayment = modeOfPayment;
    }
}
