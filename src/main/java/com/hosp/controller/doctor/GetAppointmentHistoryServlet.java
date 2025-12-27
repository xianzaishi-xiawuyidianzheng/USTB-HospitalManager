package com.hosp.controller.doctor;

import com.github.pagehelper.PageInfo;
import com.hosp.pojo.AppointmentQuery;
import com.hosp.service.AppointmentService;
import com.hosp.service.impl.AppointmentServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/doctor/getappointmenthistory")
public class GetAppointmentHistoryServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String did = req.getParameter("did");
        String date = req.getParameter("date");
        String time = req.getParameter("time");
        String page = req.getParameter("page");
        String pname = req.getParameter("pname");
        if(date == null){
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            date = sdf.format(new Date());
        }
        if(time == null){
            time = "上午";
        }
        //封装
        AppointmentQuery appointmentQuery = new AppointmentQuery();
        appointmentQuery.setDid(did);
        appointmentQuery.setDate(date);
        appointmentQuery.setPage(page);
        appointmentQuery.setTime(time);
        appointmentQuery.setPatientName(pname);
        System.out.println(appointmentQuery);
        //业务层对象
        AppointmentService appointmentService = new AppointmentServiceImpl();
        PageInfo pageInfo = appointmentService.getPatientListHistory(appointmentQuery);
        //添加到作用域并转发
        req.setAttribute("pageInfo", pageInfo);
        req.setAttribute("curDate", date);
        req.getRequestDispatcher("/patienthistory.jsp").forward(req, resp);

    }
}
