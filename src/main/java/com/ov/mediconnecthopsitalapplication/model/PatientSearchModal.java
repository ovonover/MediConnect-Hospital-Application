package com.ov.mediconnecthopsitalapplication.model;

public class PatientSearchModal {
    String PatientID;
    String Name;
    String Address;
    char Gender;
    int Age;
    String BloodGroup;
    double Weight;
    double Height;

    public PatientSearchModal(String patientID, String name, String address, char gender, int age, String bloodGroup, double weight, double height) {
        PatientID = patientID;
        Name = name;
        Address = address;
        Gender = gender;
        Age = age;
        BloodGroup = bloodGroup;
        Weight = weight;
        Height = height;
    }

    public String getPatientID() {
        return PatientID;
    }

    public void setPatientID(String patientID) {
        PatientID = patientID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public char getGender() {
        return Gender;
    }

    public void setGender(char gender) {
        Gender = gender;
    }

    public int getAge() {
        return Age;
    }

    public void setAge(int age) {
        Age = age;
    }

    public String getBloodGroup() {
        return BloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        BloodGroup = bloodGroup;
    }

    public double getWeight() {
        return Weight;
    }

    public void setWeight(double weight) {
        Weight = weight;
    }

    public double getHeight() {
        return Height;
    }

    public void setHeight(double height) {
        Height = height;
    }
}
