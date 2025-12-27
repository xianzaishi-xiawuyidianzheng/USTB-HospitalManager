package com.hosp.controller.patient;

import com.hosp.pojo.Patients;
import com.hosp.service.impl.PatientServiceIml;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * @author Chandery
 * @version 1.0
 * @description: 查询患者个人信息
 * @date 2024/7/19 16:02
 */

@WebServlet("/ToShowInfo")
public class ToShowInfoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idcard = req.getParameter("idcard");

        PatientServiceIml patientServiceIml = new PatientServiceIml();
        Patients patient = patientServiceIml.getPatientByIdc(idcard);

        req.setAttribute("patient", patient);
        req.getRequestDispatcher("patientInfo.jsp").forward(req, resp);
    }
}
