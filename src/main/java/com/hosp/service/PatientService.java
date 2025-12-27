package com.hosp.service;

import com.github.pagehelper.PageInfo;
import com.hosp.pojo.Appointments;
import com.hosp.pojo.Hospitalization;
import com.hosp.pojo.Patients;

import java.util.List;

/**
 * @author Chandery
 * @version 1.0
 * @description: 用户业务层
 * @date 2024/7/16 15:27
 */
public interface PatientService {
    Patients getPatientByIdc(String idcard);
    Patients getPatientByphone(String phone);
    Integer addPatient(Patients patient);
    Patients FindPatient(String idcard, String pwd);
    Integer submitAppointment(Appointments app, String did);
    Patients findPatientByphone(String phone);

    Patients getPatientByIdCard(String idCardNumber) ;

    Patients login(String phone, String password);

    boolean updateAvatar(Patients patient);

    List<Hospitalization> getHospitalizationById(String pid);

    List<Appointments> getAppointmentListById(int pid);

    PageInfo getPrescriptions(String page, int pid);

    boolean payFor(String ppid,String cost);

    int getBalance(String ppid);

    boolean verifyPwd(String pid, String mpass);

    boolean updatePwd(String pid, String newpass);

    boolean updateBalance(String balance,String patientId);
    boolean sendMessage(String phone, String code);
}
