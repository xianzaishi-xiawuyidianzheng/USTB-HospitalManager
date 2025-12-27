package com.hosp.mapper;

import com.hosp.pojo.DoctorSchedule;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.sql.Date;
import java.util.List;

/**
 * @author Chandery
 * @version 1.0
 * @description: 排班Sql映射
 * @date 2024/7/17 15:59
 */
public interface ScheduleMapper {
    List<DoctorSchedule> getSchByDidDocDate(@Param("did") String did, @Param("docid") String docid, @Param("date") Date date, @Param("time") String time);

    List<DoctorSchedule> getScheduleList(int id);
    @Insert("insert into doctor_schedule (schedule_id,doctor_id,date,shift_time,department_id,is_available,visit_count) values(#{scheduleId},#{doctorId},#{date},#{shiftTime},#{departmentId},'0',#{visitCount})")
    void addSchedule(DoctorSchedule doctorSchedule);

    @Delete("delete from doctor_schedule where schedule_id=#{id}")
    void deleteScheduleById(int id);

    @Select("select  sum(visit_count) from doctor_schedule where department_id = #{did} and date = #{date} ")
    int getCountByDid(@Param("did") String did, @Param("date") String date);
}
