package com.hosp.mapper;

import com.hosp.pojo.DoctorQuery;
import com.hosp.pojo.DoctorSchedule;
import com.hosp.pojo.Doctors;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.sql.SQLException;
import java.util.List;

public interface DoctorMapper {
    @Select("select * from doctors where job_number =#{job} and password=#{pwd}")
    Doctors login(@Param("job")String username, @Param("pwd") String password) throws SQLException ;
    @Select("select max(job_number) from doctors")
    String getJobNumberMax();
    @Insert("insert into doctors (job_number,password,department_id) values (#{jobNumber},'123456',#{did})")
    void addDoctor(@Param("did")String did, @Param("jobNumber")int jobNumber) throws SQLException ;

    List<Doctors> getDoctorList(DoctorQuery doctorQuery) throws SQLException;

    @Update("update doctors set state=1 where doctor_id = #{id}")
    void deleteById(String id) throws SQLException;

    @Update("update doctors set name=#{name},avatar=#{avatar},phone=#{phone},email=#{email},introduction=#{introduction}, registration_fee=#{registrationFee},entry_date=#{entryDate},professional_title_id=#{professionalTitleId} where job_number=#{jobNumber}")
    void updateDoctorByJobNum(Doctors doctor)throws SQLException;

    @Select("select * from doctors where job_number=#{jobNumber}")
    Doctors getDoctorByJobNum(String jobNumber);

    @Select("select * from doctors where department_id=#{did}")
    List<Doctors> getDoctorByDepart(String did);

    @Select("select count(*) from doctors where job_number=#{jobNum} and password=#{mpass}")
    int findOldPwd(@Param("jobNum") String jobNum, @Param("mpass") String mpass);

    @Update("update doctors set password=#{newpass} where job_number=#{jobNum}")
    void updatePwd(@Param("jobNum") String jobNum, @Param("newpass") String newpass);

    List<DoctorSchedule> getDoctorSchedule(@Param("time") String time, @Param("did") String did,@Param("date")String date);

    @Select("select doctor_id from doctors where name=#{dname} ")
    String getdid(String dname);

    @Select("select * from doctors")
    List<Doctors> getDoctorsAll();

    List<Doctors> getDoctorListByDid(String did);
}
