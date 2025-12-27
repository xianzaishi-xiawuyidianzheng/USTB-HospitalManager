package com.hosp.controller.patient;

import com.github.pagehelper.PageInfo;
import com.hosp.service.PatientService;
import com.hosp.service.impl.PatientServiceIml;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/patient/getPrescriptions")
public class GetPrescriptionsServlet extends HttpServlet {
    private PatientService patientService = new PatientServiceIml();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pid=req.getParameter("pid");
        System.out.println("pid="+pid);
        String page = req.getParameter("page");
        PageInfo pageInfo = patientService.getPrescriptions(page,Integer.valueOf(pid));
        System.out.println(pageInfo);
        req.setAttribute("pageInfo",pageInfo);
        req.getRequestDispatcher("/patientPrescription.jsp").forward(req,resp);
    }
}
