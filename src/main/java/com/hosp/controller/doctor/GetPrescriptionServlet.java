package com.hosp.controller.doctor;

import com.hosp.pojo.Patients;
import com.hosp.pojo.Prescription;
import com.hosp.service.PrescriptionService;
import com.hosp.service.impl.PrescriptionServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/doctor/getprescription")
public class GetPrescriptionServlet extends HttpServlet {
    private PrescriptionService prescriptionService = new PrescriptionServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String date = req.getParameter("date");
        String pid = req.getParameter("pid");
        String did = req.getParameter("did");

        Prescription prescription = prescriptionService.getPrescription(date,pid,did);
        System.out.println(prescription);

        Patients patient = prescriptionService.getPatientById(pid);
        System.out.println(patient);
        req.setAttribute("prescription",prescription);
        req.setAttribute("patient",patient);

        req.getRequestDispatcher("/getPrescription.jsp").forward(req, resp);
    }
}
