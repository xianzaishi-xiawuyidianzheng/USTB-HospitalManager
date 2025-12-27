package com.hosp.service;

import com.github.pagehelper.PageInfo;
import com.hosp.pojo.Patients;
import com.hosp.pojo.Prescription;
import com.hosp.pojo.PrescriptionQuery;

public interface PrescriptionService {


    boolean addPrescription(Prescription prescription);

    Prescription getPrescription(String date, String pid, String did);

    Patients getPatientById(String pid);

    PageInfo getPrescriptionListPage(PrescriptionQuery prescriptionQuery);

    boolean changeStatus(String psid);
}
