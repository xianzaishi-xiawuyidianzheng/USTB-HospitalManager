package com.hosp.controller.depart;

import com.hosp.service.DepartmentService;
import com.hosp.service.impl.DepartmentServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/depart/deleteTitleById")
public class DeleteTitleByIdServlet extends HttpServlet {
    private DepartmentService departmentService = new DepartmentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String id = req.getParameter("id");
        boolean flag= departmentService.deletetitleById(id);
        if(flag){
            resp.sendRedirect(req.getContextPath()+"/depart/getTitleList");
        }
    }

}
