package com.hosp.controller.patient;

import com.alibaba.fastjson.JSONObject;
import com.hosp.pojo.Hospitalization;
import com.hosp.service.HospitalizationService;
import com.hosp.service.PatientService;
import com.hosp.service.PrescriptionService;
import com.hosp.service.impl.HospitalizationServiceImpl;
import com.hosp.service.impl.PatientServiceIml;
import com.hosp.service.impl.PrescriptionServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/patient/payForHospital")
public class PayForHospitalServlet extends HttpServlet {
    private PatientService patientService = new PatientServiceIml();
    private HospitalizationService hospitalization = new HospitalizationServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        System.out.println("进入了支付服务层");
        String hid = req.getParameter("hid"); //住院id
        System.out.println("hid=" + hid);
        String ppid = req.getParameter("ppid"); //患者id
        System.out.println("患者id=" + ppid);
        String cost = req.getParameter("cost");
        System.out.println("cost=" + cost);

        int patientBalance = patientService.getBalance(ppid);
        if (patientBalance < Integer.parseInt(cost)) {
            resp.setContentType("application/json");
            PrintWriter out = resp.getWriter();
            JSONObject result = new JSONObject();
            result.put("success", false);
            out.print(result.toString());
            out.flush();
            return;
        }
        req.setAttribute("pid", ppid);
        boolean flag1 = patientService.payFor(ppid, cost);
        boolean flag2 = hospitalization.changeStatus(hid);
        if (flag1 && flag2) {
            System.out.println("1111111");
            String redirectURL = req.getContextPath() + "/patient/dischargedById?hid=" + hid + "&ppid=" + ppid;
            resp.sendRedirect(redirectURL);
        }
    }
}
