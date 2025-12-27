package com.hosp.controller.doctor;

import com.hosp.pojo.Appointments;
import com.hosp.service.AppointmentService;
import com.hosp.service.DoctorService;
import com.hosp.service.impl.AppointmentServiceImpl;
import com.hosp.service.impl.DoctorServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;

/*
 *科室添加
 */
@WebServlet("/doctor/addappointment")
public class AddAppointmentServlet extends HttpServlet {

    private AppointmentService appointmentService = new AppointmentServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String time = req.getParameter("time");
        String name = req.getParameter("name");
        String phone = req.getParameter("phone");
        String cardNumber = req.getParameter("cardnumber");
        String date = req.getParameter("date");
        String did = req.getParameter("did");
        //查找患者id
        Integer patientId = appointmentService.getPatientId(cardNumber);
        System.out.println("patientId: " + patientId);
        //封装对象
        Appointments appointment = new Appointments();
        appointment.setPatientId(patientId);
        appointment.setAppointmentDate(Date.valueOf(date));
        appointment.setAppointmentTime(time);
        appointment.setDoctorId(Integer.valueOf(did));
        appointment.setStatus("booked");
        //添加预约
        boolean flag = appointmentService.addAppointment(appointment);
        if (flag) {
            resp.sendRedirect(req.getContextPath()+"/doctor/getpatientlist?did="+did);
        }

    }
}
