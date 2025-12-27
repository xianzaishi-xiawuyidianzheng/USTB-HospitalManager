//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.hosp.pojo;

public class PrescriptionQuery {
    private String did;
    private String pid;
    private String page;
    private String ptid;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    private String date;

    public PrescriptionQuery() {
    }

    public PrescriptionQuery(String did, String pid, String page, String ptid, String date) {
        this.did = did;
        this.pid = pid;
        this.page = page;
        this.ptid = ptid;
        this.date = date;
    }

    public String getPtid() {
        return ptid;
    }

    public void setPtid(String ptid) {
        this.ptid = ptid;
    }

    public String getDid() {
        return this.did;
    }

    public void setDid(String did) {
        this.did = did;
    }

    public String getPid() {
        return this.pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getPage() {
        return this.page;
    }

    public void setPage(String page) {
        this.page = page;
    }
}
