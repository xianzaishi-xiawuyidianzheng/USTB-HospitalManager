package com.hosp.service;

import com.github.pagehelper.PageInfo;
import com.hosp.pojo.Departments;
import com.hosp.pojo.ProfessionalTitles;

import java.util.List;

public interface DepartmentService {

    PageInfo getDepartmentListPage(String page,int pid);

    List<Departments> getDepartListAll(String pid);

    boolean addDepartment(Departments department);

    Departments getDepartmentById(String did);

    boolean updateDepartment(Departments department);

    boolean deleteById(String id);

    List<Departments> getDepartListLevel(Integer level);

    String getDepartNameById(String did);

    boolean addTitle(ProfessionalTitles titles);

    boolean deletetitleById(String id);

    PageInfo getTitleListPage(String page, int i);

    List<Departments> getdepartmentList(int i);


    String getcid(String cname);

    ProfessionalTitles getTitleById(String id);
}
