package com.hosp.controller.patient;

import com.alibaba.fastjson.JSONObject;
import com.hosp.pojo.Patients;
import com.hosp.service.PatientService;
import com.hosp.service.PrescriptionService;
import com.hosp.service.impl.PatientServiceIml;
import com.hosp.service.impl.PrescriptionServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/patient/updateBalance")
public class UpdateBalanceServlet extends HttpServlet {
    private PatientService patientService = new PatientServiceIml();
    private PrescriptionService prescriptionService = new PrescriptionServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数

        String pid = req.getParameter("pid"); //患者id
        System.out.println("患者id=" + pid);
        String amount = req.getParameter("amount");
        System.out.println("amount"+amount);
        String idc = req.getParameter("idc");
        Patients patient = patientService.getPatientByIdc(idc);
        int patientBalance = patientService.getBalance(pid);
        int newBalance = Integer.parseInt(amount) + patientBalance;
        System.out.println(newBalance);
        boolean flag = patientService.updateBalance(String.valueOf(newBalance),pid);

        patient.setBalance(String.valueOf(newBalance));
        System.out.println("当前用户余额="+patient.getBalance());
        req.getSession().setAttribute("patient", null);

//        resp.sendRedirect(req.getContextPath()+"/patientindex.jsp");

    }
}
