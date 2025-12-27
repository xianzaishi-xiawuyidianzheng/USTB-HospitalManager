package com.hosp.controller.patient;

import com.alibaba.fastjson.JSONObject;
import com.hosp.service.PatientService;
import com.hosp.service.impl.PatientServiceIml;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/patient/hospitalCheckBalance")
public class HospitalCheckBalanceServlet extends HttpServlet {
    private PatientService patientService = new PatientServiceIml();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pid = req.getParameter("ppid");//
        String cost = req.getParameter("cost");

        int patientBalance = patientService.getBalance(pid);

        boolean hasEnoughBalance = patientBalance > Integer.parseInt(cost);

        resp.setContentType("application/json");
        PrintWriter out = resp.getWriter();
        JSONObject result = new JSONObject();
        result.put("success", hasEnoughBalance);
        out.print(result.toString());
        out.flush();
    }
}
