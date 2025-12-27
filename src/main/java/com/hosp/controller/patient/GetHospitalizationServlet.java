package com.hosp.controller.patient;

import com.hosp.pojo.Hospitalization;
import com.hosp.service.PatientService;
import com.hosp.service.impl.PatientServiceIml;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/patient/getHospitalization")
public class GetHospitalizationServlet extends HttpServlet {
    private PatientService patientService = new PatientServiceIml();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pid=req.getParameter("pid");
        List<Hospitalization> hospitalizationList = patientService.getHospitalizationById(pid);
        System.out.println(hospitalizationList);
        req.setAttribute("hospitalizationList",hospitalizationList);
        req.getRequestDispatcher("/hospitalizationInfo.jsp").forward(req,resp);
    }
}
