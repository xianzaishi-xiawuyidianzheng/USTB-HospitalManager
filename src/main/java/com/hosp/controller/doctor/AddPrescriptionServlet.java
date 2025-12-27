package com.hosp.controller.doctor;

import com.hosp.pojo.Appointments;
import com.hosp.pojo.Prescription;
import com.hosp.service.AppointmentService;
import com.hosp.service.PrescriptionService;
import com.hosp.service.impl.AppointmentServiceImpl;
import com.hosp.service.impl.PrescriptionServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/*
 *科室添加
 */
@WebServlet("/doctor/addprescription")
public class AddPrescriptionServlet extends HttpServlet {

    private PrescriptionService prescriptionService = new PrescriptionServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String did = req.getParameter("did");
        String pid = req.getParameter("pid");
        String cost = req.getParameter("cost");
        String treatmentdesc = req.getParameter("treatmentdesc");
        String treatmentplan = req.getParameter("treatmentplan");
        String treatmentadvice = req.getParameter("treatmentadvice");

        Prescription prescription = new Prescription(Integer.valueOf(pid),Integer.valueOf(did),treatmentdesc,treatmentplan,treatmentadvice,Integer.valueOf(cost));
        System.out.println(prescription);
        boolean flag = prescriptionService.addPrescription(prescription);
        if (flag) {
            resp.sendRedirect(req.getContextPath()+"/doctor/getpatientlist?did="+did);
        }
    }
}
