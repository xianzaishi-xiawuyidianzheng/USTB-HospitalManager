package com.hosp.controller.depart;

import com.hosp.pojo.Departments;
import com.hosp.service.DepartmentService;
import com.hosp.service.impl.DepartmentServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/*
 *处理修改请求
 */
@WebServlet("/depart/update")
public class UpdateDepartServlet extends HttpServlet {
    private DepartmentService departmentService = new DepartmentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String id = req.getParameter("id");
        String departname = req.getParameter("departname");
        String departdesc = req.getParameter("departdesc");

        //封装department对象
        Departments department = new Departments();
        department.setDepartmentName(departname);
        department.setDepartmentDescription(departdesc);

        if(id != null && !id.equals("")){
            int i = Integer.parseInt(id);
            department.setDepartmentId(i);//设置父级id
        }

        boolean flag = departmentService.updateDepartment(department);
        if(flag){
            resp.sendRedirect(req.getContextPath()+"/depart/getDepartList");
        }
    }
}
