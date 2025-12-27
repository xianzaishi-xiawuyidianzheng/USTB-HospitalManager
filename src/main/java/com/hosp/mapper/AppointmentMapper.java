package com.hosp.mapper;

import com.hosp.pojo.AppointmentQuery;
import com.hosp.pojo.Appointments;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.sql.SQLException;
import java.util.List;

/**
 * @author Chandery
 * @version 1.0
 * @description: 实现预约SQL映射
 * @date 2024/7/17 17:40
 */
public interface AppointmentMapper {
    @Insert("insert into appointments(patient_id, doctor_id, appointment_date, appointment_time, status)values(#{patientId},#{doctorId},#{appointmentDate},#{appointmentTime},'booked')")
    Integer insertapp(Appointments app);

    List<Appointments> getPatientListByDate(AppointmentQuery appointmentQuery) throws SQLException;

    @Update("update appointments set status = 'completed' where appointment_id = #{aid}")
    void updateAppointment(String aid);

    @Select("select patient_id from patients where id_card_number = #{cardNumber}")
    Integer getPatientId(String cardNumber);

    @Insert("insert into appointments (patient_id,doctor_id,appointment_date,appointment_time,status)values (#{patientId},#{doctorId},#{appointmentDate},#{appointmentTime},#{status})")
    void addAppointment(Appointments appointment);

    List<Appointments> getPatientListHistory(AppointmentQuery appointmentQuery);

    @Update("update appointments set status='cancelled' where appointment_id=#{aid}")
    void cancelAppointmentById(Integer aid)throws SQLException;
}
