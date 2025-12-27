package com.hosp.pojo;

public class Prescription {
    private Integer prescriptionId;
    private Integer patientId;
    private Integer doctorId;
    private String  treatmentDate;
    private String  treatment ;
    private String  treatmentDescription;
    private String  treatmentPlan;
    private String  treatmentAdvice;
    private Integer cost;
    private String status;
    private Patients patient;
    private Doctors doctor;

    public Prescription(Integer integer, Integer integer1, String treatmentdesc, String treatmentplan, String treatmentadvice, Integer integer2) {
        this.patientId = integer;
        this.doctorId = integer1;
        this.treatmentDescription = treatmentdesc;
        this.treatmentPlan = treatmentplan;
        this.treatmentAdvice = treatmentadvice;
        this.cost = integer2;
    }

    public Doctors getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctors doctor) {
        this.doctor = doctor;
    }


    public Patients getPatient() {
        return patient;
    }

    public void setPatient(Patients patient) {
        this.patient = patient;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Prescription(Integer prescriptionId, Integer patientId, Integer doctorId, String treatment , String treatmentDescription, String treatmentPlan, String treatmentAdvice, Integer cost, Departments departments, Doctors doctors, Patients patients) {
        this.prescriptionId = prescriptionId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.treatment  = treatment ;
        this.treatmentDescription = treatmentDescription;
        this.treatmentPlan = treatmentPlan;
        this.treatmentAdvice = treatmentAdvice;
        this.cost = cost;
        this.departments = departments;
        this.doctors = doctors;
        this.patients = patients;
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

    public Integer getCost() {
        return cost;
    }

    public void setCost(Integer cost) {
        this.cost = cost;
    }

    public Prescription() {
    }

    public Prescription(Integer patientId, Integer doctorId, String treatmentDate, String treatmentDescription, String treatmentPlan, String treatmentAdvice, Integer cost) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.treatmentDate = treatmentDate;
        this.treatmentDescription = treatmentDescription;
        this.treatmentPlan = treatmentPlan;
        this.treatmentAdvice = treatmentAdvice;
        this.cost = cost;
    }

    public Integer getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(Integer prescriptionId) {
        this.prescriptionId = prescriptionId;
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

    public String getTreatmentDate() {
        return treatmentDate;
    }

    public void setTreatmentDate(String treatmentDate) {
        this.treatmentDate = treatmentDate;
    }

    public String getTreatment () {
        return treatment ;
    }

    public void setTreatment (String treatment ) {
        this.treatment  = treatment ;
    }

    public String getTreatmentDescription() {
        return treatmentDescription;
    }

    public void setTreatmentDescription(String treatmentDescription) {
        this.treatmentDescription = treatmentDescription;
    }

    public String getTreatmentPlan() {
        return treatmentPlan;
    }

    public void setTreatmentPlan(String treatmentPlan) {
        this.treatmentPlan = treatmentPlan;
    }

    public String getTreatmentAdvice() {
        return treatmentAdvice;
    }

    public void setTreatmentAdvice(String treatmentAdvice) {
        this.treatmentAdvice = treatmentAdvice;
    }

    @Override
    public String toString() {
        return "Prescription{" +
                "prescriptionId=" + prescriptionId +
                ", patientId=" + patientId +
                ", doctorId=" + doctorId +
                ", treatmentDate='" + treatmentDate + '\'' +
                ", treatment ='" + treatment  + '\'' +
                ", treatmentDescription='" + treatmentDescription + '\'' +
                ", treatmentPlan='" + treatmentPlan + '\'' +
                ", treatmentAdvice='" + treatmentAdvice + '\'' +
                '}';
    }
}
