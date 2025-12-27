package com.hosp.mapper;

import com.hosp.pojo.Departments;
import com.hosp.pojo.ProfessionalTitles;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.sql.SQLException;
import java.util.List;

public interface DepartmentMapper {
    @Select("select * from departments where department_pid=#{pid}")
    List<Departments> getDepartList(int pid) throws SQLException;

    @Insert("insert into departments (department_name,department_description,department_level,department_pid) values(#{departmentName},#{departmentDescription},#{departmentLevel},#{departmentPid})")
    void addDepartment(Departments department)throws SQLException;

    @Select("select * from departments where department_id = #{did}")
    Departments getDepartById(int did)throws SQLException;

    @Update("update departments set department_name=#{departmentName},department_description=#{departmentDescription} where department_id=#{departmentId}")
    void updateDepartment(Departments department);

    @Delete("delete from departments where department_id=#{id}")
    void deleteById(int id) throws SQLException;

    @Select("select count(*) from departments where department_pid = #{departmentId}")
    int getChildCount(int departmentId) throws SQLException;

    @Select("select * from departments where department_level = #{level}")
    List<Departments> getDepartListLevel(Integer level) throws SQLException;

    @Select("select department_name from departments where department_id = #{did}")
    String getDepartNameById(String did);

    @Insert("insert into professional_titles (id,title_name,description) values(#{id},#{titleName},#{description})")
    void addTitle(ProfessionalTitles titles);

    @Delete("delete from professional_titles where id=#{id}")
    void deleteTitleById(int id) throws SQLException;

    @Select("select * from professional_titles ")
    List<ProfessionalTitles> getTitleList() throws SQLException;

    @Select("select department_id from departments where department_name = #{dname}")
    String getdid(String dname);
}
