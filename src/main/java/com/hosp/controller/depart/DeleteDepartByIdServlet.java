package com.hosp.controller.depart;

import com.hosp.pojo.Departments;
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
@WebServlet("/depart/deleteDepartById")
public class DeleteDepartByIdServlet extends HttpServlet {
    private DepartmentService departmentService = new DepartmentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String id = req.getParameter("id");
        boolean flag= departmentService.deleteById(id);
        if(flag){
            ServletContext application = getServletContext();
            List<Departments> departs = departmentService.getDepartListAll("0");
            application.setAttribute("departs",departs);


            resp.sendRedirect(req.getContextPath()+"/depart/getDepartList");
        }
    }
}
