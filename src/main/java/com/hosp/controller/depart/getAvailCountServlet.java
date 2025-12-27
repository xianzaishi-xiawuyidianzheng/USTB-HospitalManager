package com.hosp.controller.depart;

import com.alibaba.fastjson.JSON;
import com.hosp.pojo.Departments;
import com.hosp.pojo.DoctorSchedule;
import com.hosp.service.DepartmentService;
import com.hosp.service.ScheduleService;
import com.hosp.service.impl.DepartmentServiceImpl;
import com.hosp.service.impl.ScheduleServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.util.List;

/**
 * @author Chandery
 * @version 1.0
 * @description: 通过科室号获取剩余号码
 * @date 2024/7/17 15:53
 */

@WebServlet("/depart/getAvailCount")
public class getAvailCountServlet extends HttpServlet {
    ScheduleService scheduleService=new ScheduleServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String did = req.getParameter("did");
        String docid = req.getParameter("docid");
        String date = req.getParameter("date");
        String time = req.getParameter("time");

        System.out.println("#Chandery Manual Debug: successfully get did & docid & date");
        System.out.println("did:" + did);
        System.out.println("docid:" + docid);
        System.out.println("date:" + date);
        System.out.println("time:" + time);

        List<DoctorSchedule> sch = scheduleService.getSchByDidDocDate(did, docid, Date.valueOf(date), time);
        int count=0;
        for (DoctorSchedule ds : sch) {
            count+=Integer.valueOf(ds.getVisitCount());
        }
        //获取输出对象
        PrintWriter out = resp.getWriter();
        out.print(count);
        out.flush();
        out.close();
    }
}
