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

@WebServlet("/depart/ToupdateTitle")
public class ToUpdateTitleServlet extends HttpServlet {
    private DepartmentService departmentService =new DepartmentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String id = req.getParameter("id");
        //调用业务层，根据主键id查询科室对象
        ProfessionalTitles professionalTitles = departmentService.getTitleById(id);
        //把科室对象设置在Request作用域中
        req.setAttribute("professionalTitles", professionalTitles);
        req.getRequestDispatcher("/updateTitle.jsp").forward(req, resp);


    }
}
