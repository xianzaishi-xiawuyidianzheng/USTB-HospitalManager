package com.hosp.controller.depart;

import com.hosp.pojo.ProfessionalTitles;
import com.hosp.service.DepartmentService;
import com.hosp.service.impl.DepartmentServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/depart/addTitle")
public class addTitleServlet extends HttpServlet {
    private DepartmentService departmentService = new DepartmentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String id = req.getParameter("id");
        String titlename = req.getParameter("titlename");
        String titledesc = req.getParameter("titledesc");
        //封装department对象
        ProfessionalTitles titles = new ProfessionalTitles();
        titles.setTitleName(titlename);
        titles.setDescription(titledesc);
        titles.setId(Integer.valueOf(id));

        boolean flag = departmentService.addTitle(titles);
        if(flag){
            resp.sendRedirect(req.getContextPath()+"/depart/getTitleList");
        }
    }
}
