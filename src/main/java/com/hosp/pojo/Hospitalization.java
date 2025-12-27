package com.hosp.pojo;

public class Hospitalization {
    private Integer hospitalizationId;
    private Integer patientId;
    private String roomNumber;
    private String cost;
    private String paymentStatus;
    private String isInsured;
    private String hospitalizationStatus;

    public Hospitalization(String cost, String hospitalizationStatus, String isInsured, Integer patientId, String paymentStatus, String roomNumber) {
        this.cost = cost;
        this.hospitalizationStatus = hospitalizationStatus;
        this.isInsured = isInsured;
        this.patientId = patientId;
        this.paymentStatus = paymentStatus;
        this.roomNumber = roomNumber;
    }
    public Hospitalization(Integer id, String roomNumber, String cost, String paymentStatus, String isInsured, String hosStatus) {
    }

    public Hospitalization() {
    }

    public Patients getPatients() {
        return patients;
    }

    public void setPatients(Patients patients) {
        this.patients = patients;
    }

    private Patients patients;

    public Integer getHospitalizationId() {
        return hospitalizationId;
    }

    public void setHospitalizationId(Integer hospitalizationId) {
        this.hospitalizationId = hospitalizationId;
    }

    public Integer getPatientId() {
        return patientId;
    }

    public void setPatientId(Integer patientId) {
        this.patientId = patientId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getCost() {
        return cost;
    }

    public void setCost(String cost) {
        this.cost = cost;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getIsInsured() {
        return isInsured;
    }

    public void setIsInsured(String isInsured) {
        this.isInsured = isInsured;
    }

    public String getHospitalizationStatus() {
        return hospitalizationStatus;
    }

    public void setHospitalizationStatus(String hospitalizationStatus) {
        this.hospitalizationStatus = hospitalizationStatus;
    }

    @Override
    public String toString() {
        return "Hospitalization{" +
                "cost='" + cost + '\'' +
                ", hospitalizationId=" + hospitalizationId +
                ", patientId=" + patientId +
                ", roomNumber='" + roomNumber + '\'' +
                ", paymentStatus='" + paymentStatus + '\'' +
                ", isInsured='" + isInsured + '\'' +
                ", hospitalizationStatus='" + hospitalizationStatus + '\'' +
                ", patients=" + patients +
                '}';
    }
}
