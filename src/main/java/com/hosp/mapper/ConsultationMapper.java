package com.hosp.mapper;

import com.hosp.pojo.Consultation;
import com.hosp.pojo.ConsultationQuery;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Update;

import java.sql.SQLException;
import java.util.List;

public interface ConsultationMapper {


    List<Consultation> getConsultationList(ConsultationQuery consultationQuery) throws SQLException;

    @Delete("delete from consultation where consultation_id=#{id}")
    void deleteById(int id) throws SQLException;

    @Update("update consultation set is_hospitalized=1 ,is_hospital_registered=1")
    void updateConsultation(int id);
}
