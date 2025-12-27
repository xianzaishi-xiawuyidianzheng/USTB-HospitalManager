package com.hosp.controller.patient;

import com.hosp.pojo.Patients;
import com.hosp.service.impl.PatientServiceIml;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * @author Chandery
 * @version 1.0
 * @description: 检查电话是否出现过
 * @date 2024/7/16 15:24
 */

@WebServlet("/checkPhone")
public class CheckPhoneServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PatientServiceIml patientServiceIml = new PatientServiceIml();

        String phone = req.getParameter("phone");

        System.out.println("#Chandery Manual Debug: successfully get param phone");
        System.out.println("phone="+phone);

        Patients p = patientServiceIml.getPatientByphone(phone);

        boolean res=(p==null);

        PrintWriter writer = resp.getWriter();
        writer.print(res);

        writer.flush();
        writer.close();
    }
}
