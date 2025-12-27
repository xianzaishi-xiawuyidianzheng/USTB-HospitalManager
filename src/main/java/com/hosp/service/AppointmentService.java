package com.hosp.service;

import com.github.pagehelper.PageInfo;
import com.hosp.pojo.AppointmentQuery;
import com.hosp.pojo.Appointments;

public interface AppointmentService {

    PageInfo getPatientListByDate(AppointmentQuery appointmentQuery);

    boolean updateAppointment(String aid);

    Integer getPatientId(String cardNumber);

    boolean addAppointment(Appointments appointment);

    PageInfo getPatientListHistory(AppointmentQuery appointmentQuery);

    boolean cancelAppointmentById(String aid);
}
