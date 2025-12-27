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
 * @description: 注册
 * @date 2024/7/16 15:23
 */

@WebServlet("/patient/SignUp")
public class SignUpServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String idcard = req.getParameter("idcard");
        String phone = req.getParameter("phone");
        String password = req.getParameter("password");

        Patients patients = new Patients();
        patients.setIdCardNumber(idcard);
        patients.setPhone(phone);
        patients.setPassword(password);
        patients.setPname("用户"+  idcard.substring(idcard.length() - 4));

        PatientServiceIml patientServiceIml = new PatientServiceIml();
        Integer i = patientServiceIml.addPatient(patients);

        resp.sendRedirect(req.getContextPath()+"/userlogin.jsp");
    }
}
