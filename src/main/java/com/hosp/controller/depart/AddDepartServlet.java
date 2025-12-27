package com.hosp.controller.depart;

import com.hosp.pojo.Annoucement;
import com.hosp.pojo.Departments;
import com.hosp.pojo.Doctors;
import com.hosp.service.DepartmentService;
import com.hosp.service.impl.DepartmentServiceImpl;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/*
 *科室添加
 */
@WebServlet("/depart/addDepart")
public class AddDepartServlet extends HttpServlet {
    private DepartmentService departmentService = new DepartmentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String pid = req.getParameter("pid");
        String departname = req.getParameter("departname");
        String departdesc = req.getParameter("departdesc");
        //封装department对象
        Departments department = new Departments();
        department.setDepartmentName(departname);
        department.setDepartmentDescription(departdesc);

        if(pid != null && !pid.equals("")){
            int i = Integer.parseInt(pid);
            department.setDepartmentPid(i);//设置父级id
            if(i == 0){
                department.setDepartmentLevel(1);
            }else{
                department.setDepartmentLevel(2);
            }
        }
        boolean flag = departmentService.addDepartment(department);
        if(flag){
            ServletContext application = getServletContext();
            List<Departments> departs = departmentService.getDepartListAll("0");
            application.setAttribute("departs",departs);


            resp.sendRedirect(req.getContextPath()+"/depart/getDepartList");
        }
    }
}
