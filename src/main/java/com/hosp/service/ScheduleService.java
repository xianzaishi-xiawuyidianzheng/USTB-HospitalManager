package com.hosp.service;

import com.github.pagehelper.PageInfo;
import com.hosp.pojo.DoctorSchedule;

import java.sql.Date;
import java.util.List;

/**
 * @author Chandery
 * @version 1.0
 * @description: 排班业务层
 * @date 2024/7/17 15:58
 */
public interface ScheduleService {
    List<DoctorSchedule> getSchByDidDocDate(String did, String docid, Date date, String time);
    PageInfo getScheduleListPage(String page, int i);

    boolean addSchedule(DoctorSchedule doctorSchedule);

    boolean deleteScheduleById(String id);


    int getCountByDid(String did, String date);
}
