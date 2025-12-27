package com.hosp.mapper;

import com.hosp.pojo.Appointments;
import com.hosp.pojo.Hospitalization;
import com.hosp.pojo.Patients;
import com.hosp.pojo.Prescription;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.sql.SQLException;
import java.util.List;

/**
 * @author Chandery
 * @version 1.0
 * @description: 患者SQL映射
 * @date 2024/7/16 15:29
 */
public interface PatientMapper {
    @Select("select * from patients where id_card_number=#{idcard}")
    Patients findPatientByIdc(@Param("idcard") String idcard);

    @Select("select * from patients where phone=#{phone}")
    Patients findPatientByphone(@Param("phone") String phone);

    @Insert("insert into patients(id_card_number,password,phone,balance,pname)values(#{idCardNumber},#{password},#{phone},0,#{pname})")
    Integer insertPatient(Patients patient);

    @Select("select * from patients where id_card_number=#{idcard} and password=#{pwd}")
    Patients findPatientByIP(@Param("idcard") String idcard,@Param("pwd") String pwd);

    List<Prescription> getPrescriptions(int pid);

    @Select("select * from patients where phone =#{phone} and password=#{password}")
    Patients login(@Param("phone")String phone, @Param("password") String password)throws SQLException;

    @Update("update patients set avator=#{avator},id_card_number=#{idCardNumber},pname=#{pname},phone=#{phone},email=#{email},balance=#{balance} where id_card_number=#{idCardNumber}")
    void updateAvatar(Patients patient)throws SQLException;

    @Select("select * from patients where id_card_number=#{idCardNumber}")
    Patients getPatientByIdCard(String idCardNumber)throws SQLException;

    List<Hospitalization> getHospitalizationListById(int pid)throws SQLException;

    List<Appointments> getAppointmentListById(int pid)throws SQLException;

    @Update("update patients set balance=balance-#{cost} where patient_id=#{ppid}")
    void payFor(@Param("ppid") String ppid, @Param("cost") int cost);

    @Select("select balance from patients where patient_id=#{ppid}")
    int getPatientById(String ppid);

    @Select("select * from patients where patient_id=#{pid} and password=#{mpass}")
    int findOldPwd(@Param("pid") String pid, @Param("mpass") String mpass);

    @Update("update patients set password=#{newpass} where patient_id=#{pid}")
    void updatePwd(@Param("pid") String pid, @Param("newpass") String newpass);

    @Update("update patients set balance=#{balance} where patient_id=#{patientId}")
    void updateBalance(@Param("balance") String balance,@Param("patientId") String patientId);
}
