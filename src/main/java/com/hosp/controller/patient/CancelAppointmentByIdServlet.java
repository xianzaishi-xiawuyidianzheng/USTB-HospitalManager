package com.hosp.controller.patient;

import com.hosp.service.AppointmentService;
import com.hosp.service.PatientService;
import com.hosp.service.impl.AppointmentServiceImpl;
import com.hosp.service.impl.PatientServiceIml;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/patient/cancelAppointmentById")
public class CancelAppointmentByIdServlet extends HttpServlet {
    private AppointmentService appointmentService = new AppointmentServiceImpl();
    private PatientService patientService = new PatientServiceIml();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        System.out.println("进入了取消预约服务层");
        String aid = req.getParameter("aid");
        System.out.println("aid="+aid);
        String pid = req.getParameter("pid");
        System.out.println("删除获取="+pid);
        boolean flag = appointmentService.cancelAppointmentById(aid);
        if (flag) {
            resp.sendRedirect(req.getContextPath() + "/patient/getAppointment?pid="+pid);
        }
    }
}
