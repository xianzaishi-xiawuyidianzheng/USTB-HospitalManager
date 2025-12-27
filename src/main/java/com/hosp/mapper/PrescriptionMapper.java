package com.hosp.mapper;

import com.hosp.pojo.Patients;
import com.hosp.pojo.Prescription;
import com.hosp.pojo.PrescriptionQuery;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.sql.SQLException;
import java.util.List;

public interface PrescriptionMapper {
    @Update("update prescriptions set status='paid' where prescription_id=#{psid}")
    void changeStatus(String psid)throws SQLException;

    @Insert("insert into prescriptions (patient_id,doctor_id,treatment_description,treatment_plan,treatment_advice,cost)values (#{patientId},#{doctorId},#{treatmentDescription},#{treatmentPlan},#{treatmentAdvice},#{cost})")
    void addPrescription(Prescription prescription) throws SQLException;

    @Select("select * from prescriptions where treatment_date=#{date} and patient_id = #{pid} and doctor_id = #{did}")
    Prescription getPrescription(@Param("date") String date, @Param("pid")String pid, @Param("did")String did);

    @Select("select * from patients where patient_id = #{pid}")
    Patients getPatientById(String pid);

    List<Prescription> getPrescriptionList(PrescriptionQuery prescriptionQuery);
}
