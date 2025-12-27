package com.hosp.controller.patient;

import com.hosp.pojo.Appointments;
import com.hosp.service.PatientService;
import com.hosp.service.impl.PatientServiceIml;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/patient/getAppointment")
public class GetAppointmentServlet extends HttpServlet {
    private PatientService patientService = new PatientServiceIml();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pid=req.getParameter("pid");
        System.out.println("pid="+pid);
        List<Appointments> appointmentsList = patientService.getAppointmentListById(Integer.parseInt(pid));
        System.out.println("appointmentsList="+appointmentsList);
        req.setAttribute("appointmentsList",appointmentsList);
        req.getRequestDispatcher("/patientAppointment.jsp").forward(req,resp);
    }
}
