package com.hosp.pojo;

public class Consultation {
    private Integer consultationId;
    private Integer patientId;
    private Integer doctorId;
    private String consultationTime;
    private String isHospitalRegistered;
    private String isHospitalized;
    private String medicalAdviceCase;

    public Integer getConsultationId() {
        return consultationId;
    }

    public void setConsultationId(Integer consultationId) {
        this.consultationId = consultationId;
    }

    public String getConsultationTime() {
        return consultationTime;
    }

    public void setConsultationTime(String consultationTime) {
        this.consultationTime = consultationTime;
    }

    public Departments getDepartments() {
        return departments;
    }

    public void setDepartments(Departments departments) {
        this.departments = departments;
    }

    public Doctors getDoctors() {
        return doctors;
    }

    public void setDoctors(Doctors doctors) {
        this.doctors = doctors;
    }

    public Patients getPatients() {
        return patients;
    }

    public void setPatients(Patients patients) {
        this.patients = patients;
    }

    private Departments departments;
    private Doctors doctors;
    private Patients patients;

    public Integer getconsultationId() {
        return consultationId;
    }

    public void setconsultationId(Integer consultationId) {
        this.consultationId = consultationId;
    }

    public Integer getPatientId() {
        return patientId;
    }

    public void setPatientId(Integer patientId) {
        this.patientId = patientId;
    }

    public Integer getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Integer doctorId) {
        this.doctorId = doctorId;
    }

    public String getconsultationTime() {
        return consultationTime;
    }

    public void setconsultationTime(String consultationTime) {
        this.consultationTime = consultationTime;
    }

    public String getIsHospitalRegistered() {
        return isHospitalRegistered;
    }

    public void setIsHospitalRegistered(String isHospitalRegistered) {
        this.isHospitalRegistered = isHospitalRegistered;
    }

    public String getIsHospitalized() {
        return isHospitalized;
    }

    public void setIsHospitalized(String isHospitalized) {
        this.isHospitalized = isHospitalized;
    }

    public String getMedicalAdviceCase() {
        return medicalAdviceCase;
    }

    public void setMedicalAdviceCase(String medicalAdviceCase) {
        this.medicalAdviceCase = medicalAdviceCase;
    }
}
