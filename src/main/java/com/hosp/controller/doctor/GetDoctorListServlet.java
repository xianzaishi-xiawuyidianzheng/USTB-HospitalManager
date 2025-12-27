package com.hosp.controller.doctor;

import com.github.pagehelper.PageInfo;
import com.hosp.pojo.DoctorQuery;
import com.hosp.service.DoctorService;
import com.hosp.service.impl.DoctorServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/doctor/getDoctorList")
public class GetDoctorListServlet extends HttpServlet {
    private DoctorService doctorService = new DoctorServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String did = req.getParameter("did");
        String pid = req.getParameter("pid");
        String jobnum = req.getParameter("jobnum");
        String dname = req.getParameter("dname");
        String page = req.getParameter("page");
        //封装对象
        DoctorQuery doctorQuery = new DoctorQuery(did,pid,dname,jobnum,page);
        System.out.println(doctorQuery);
        //调用业务层
        PageInfo pageInfo = doctorService.getDoctorListPage(doctorQuery);
        System.out.println(pageInfo);
        //把分页对象设置到作用域
        req.setAttribute("pageInfo", pageInfo);
        req.setAttribute("doctorQuery", doctorQuery);
        req.getRequestDispatcher("/doctorList.jsp").forward(req, resp);

    }
}
