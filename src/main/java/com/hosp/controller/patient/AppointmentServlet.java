package com.hosp.controller.patient;

import com.hosp.pojo.Appointments;
import com.hosp.pojo.Patients;
import com.hosp.service.impl.PatientServiceIml;
import com.hosp.util.SendSmsUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;

/**
 * @author Chandery
 * @version 1.0
 * @description: 处理预约的提交
 * @date 2024/7/17 17:01
 */

@WebServlet("/patient/appointment")
public class AppointmentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String name=req.getParameter("name");
        String phone=req.getParameter("phone");
        String doctor=req.getParameter("doctor");
        String date=req.getParameter("date");
        String time=req.getParameter("time");
        String did=req.getParameter("departchild");

        System.out.println("#Chandery Manual Debug: successfully get name & phone & doctor & date &  time &  departchild");
        System.out.println("name="+name);
        System.out.println("phone="+phone);
        System.out.println("doctor="+doctor);
        System.out.println("date="+date);
        System.out.println("time="+time);
        System.out.println("departchild="+did);


        PatientServiceIml patientServiceIml = new PatientServiceIml();
        Patients p = patientServiceIml.findPatientByphone(phone);

        System.out.println("p="+p);

        Appointments app = new Appointments();
        app.setAppointmentDate(Date.valueOf(date));
        app.setAppointmentTime(time);
        app.setDoctorId(Integer.valueOf(doctor)); //-1为无医生
        app.setPatientId(p.getPatientId());

        patientServiceIml.submitAppointment(app, did);

        String timee= ("上午".equals(time))?"8:00":"14:00";
        SendSmsUtil.sendappSMS(phone, name, date, timee);
        // 设置提示标志
        req.setAttribute("successMessage", "预约成功！");
        req.setAttribute("patient", p);

        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }
}
