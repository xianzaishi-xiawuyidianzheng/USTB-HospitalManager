package com.hosp.service;

import com.github.pagehelper.PageInfo;
import com.hosp.pojo.DoctorQuery;
import com.hosp.pojo.DoctorSchedule;
import com.hosp.pojo.Doctors;

import java.util.List;

public interface DoctorService {

    Doctors login(String username, String password);

    boolean addDoctor(String cid, String num);

    PageInfo getDoctorListPage(DoctorQuery doctorQuery);

    boolean deleteById(String id);

    boolean updateDoctorByJobNum(Doctors doctor);

    Doctors getDoctorByJobNum(String num);

    List<Doctors> getDoctorsByDid(String Did);

    boolean verifyOldPwd(String jobNum, String mpass);

    boolean updatePwd(String jobNum, String newpass);

    String getdid(String dname);

    List<DoctorSchedule> getDoctorScheduleByTime(String time, String did, String date);

    List<Doctors> getDoctorListByDid(String did);

    List<Doctors> getDoctorsAll();
}
