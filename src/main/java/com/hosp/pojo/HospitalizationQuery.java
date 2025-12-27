//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.hosp.pojo;

public class HospitalizationQuery {
    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    private String paymentStatus;
    private String pid;
    private String page;

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    private String pname;



    public HospitalizationQuery(String isinsured, String pid, String page) {
    }

    public HospitalizationQuery(String paymentStatus, String pid, String page, String pname) {
        this.paymentStatus=paymentStatus;
        this.pid = pid;
        this.page = page;
        this.pname=pname;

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
