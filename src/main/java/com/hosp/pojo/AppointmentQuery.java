package com.hosp.pojo;

public class AppointmentQuery {
    private String page;//页数
    private String did;//医生id
    private String date;
    private String time;
    private String patientName;


    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPage() {
        return page;
    }

    public void setPage(String page) {
        this.page = page;
    }

    public String getDid() {
        return did;
    }

    public void setDid(String did) {
        this.did = did;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "AppointmentQuery{" +
                "page='" + page + '\'' +
                ", did='" + did + '\'' +
                ", date='" + date + '\'' +
                ", time='" + time + '\'' +
                ", patientName='" + patientName + '\'' +
                '}';
    }
}
