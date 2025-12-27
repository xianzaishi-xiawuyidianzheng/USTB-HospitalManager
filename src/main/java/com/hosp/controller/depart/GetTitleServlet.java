package com.hosp.controller.depart;

import com.github.pagehelper.PageInfo;
import com.hosp.service.DepartmentService;
import com.hosp.service.impl.DepartmentServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/depart/getTitleList")
public class GetTitleServlet extends HttpServlet {
    private DepartmentService departmentService=new DepartmentServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String page = req.getParameter("page");

        //业务层返回PageInfo对象，包含页面所需分页信息
        PageInfo pageInfo=departmentService.getTitleListPage(page,0);
        //跳转jsp展示数据，把需要展示的数据放到request作用域中
        req.setAttribute("pageInfo",pageInfo);
        //使用转发的跳转方式
        req.getRequestDispatcher("/title.jsp").forward(req,resp);
    }
}
