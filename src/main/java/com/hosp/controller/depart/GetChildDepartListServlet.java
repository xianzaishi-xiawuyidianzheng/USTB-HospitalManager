package com.hosp.controller.depart;

import com.alibaba.fastjson.JSON;
import com.hosp.pojo.Departments;
import com.hosp.service.DepartmentService;
import com.hosp.service.impl.DepartmentServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/*
 *根据pid查询所有子集科室列表，使用异步请求
 */
@WebServlet("/depart/getChildDepartList")
public class GetChildDepartListServlet extends HttpServlet {
    private DepartmentService departmentService = new DepartmentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pid = req.getParameter("pid");
        System.out.println("pid:" + pid);
        List<Departments> dlist = departmentService.getDepartListAll(pid);
        System.out.println("dlist:" + dlist);
        //获取输出对象
        PrintWriter out = resp.getWriter();
        out.print(JSON.toJSON(dlist));//转换为JSON格式
        out.flush();
        out.close();
    }


}
