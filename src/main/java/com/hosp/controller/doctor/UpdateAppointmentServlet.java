package com.hosp.controller.doctor;

import com.hosp.service.AppointmentService;
import com.hosp.service.impl.AppointmentServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/doctor/updateappointment")
public class UpdateAppointmentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String aid = req.getParameter("aid");
        String did = req.getParameter("did");
        AppointmentService appointmentService = new AppointmentServiceImpl();
        boolean flag = appointmentService.updateAppointment(aid);
        if (flag) {
            resp.sendRedirect(req.getContextPath()+"/doctor/getpatientlist?did="+did);
        }

    }
}
