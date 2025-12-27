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
/*
*分页查询所有一级科室信息
 */
@WebServlet("/depart/getDepartList")
public class GetDepartListServlet extends HttpServlet {
    private DepartmentService departmentService=new DepartmentServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        doPost(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        //分页
        //获取用户请求当前页
        String page = req.getParameter("page");
        //业务层返回PageInfo对象，包含页面所需分页信息
        PageInfo pageInfo=departmentService.getDepartmentListPage(page,0);
        //跳转jsp展示数据，把需要展示的数据放到request作用域中
        req.setAttribute("pageInfo",pageInfo);
        //使用转发的跳转方式
        req.getRequestDispatcher("/departList.jsp").forward(req,resp);
    }
}
