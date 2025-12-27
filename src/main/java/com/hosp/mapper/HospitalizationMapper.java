package com.hosp.mapper;

import com.hosp.pojo.Hospitalization;
import com.hosp.pojo.HospitalizationQuery;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.sql.SQLException;
import java.util.List;

public interface HospitalizationMapper {
    @Insert("insert into hospitalization (patient_id,room_number,cost,payment_status,is_insured,hospitalization_status) values(#{patientId},#{roomNumber},#{cost},#{paymentStatus},#{isInsured},#{hospitalizationStatus})")
    void addHospitalization(Hospitalization hospitalization) ;
    @Select("select * from hospitalization where patient_id = #{pid}")
    Hospitalization getHospitalization(String pid);
    List<Hospitalization> getHospitalizationList(HospitalizationQuery hospitalizationQuery) throws SQLException;

    @Delete("delete from hospitalization where hospitalization_id=#{id}")
    void deleteById(int id) throws SQLException;

    @Update("update hospitalization set hospitalization_status='discharged' where hospitalization_id=#{hid}")
    void dischargedById(int hid);

    @Update("update hospitalization set payment_status='paid' where hospitalization_id=#{hid}")
    void changeStatus(String hid);
}
