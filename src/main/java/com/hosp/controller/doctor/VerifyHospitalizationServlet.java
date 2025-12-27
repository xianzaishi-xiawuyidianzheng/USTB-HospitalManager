package com.hosp.controller.doctor;

import com.hosp.pojo.Hospitalization;
import com.hosp.pojo.Patients;
import com.hosp.service.HospitalizationService;
import com.hosp.service.PrescriptionService;
import com.hosp.service.impl.HospitalizationServiceImpl;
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
@WebServlet("/doctor/verifyhospitalization")
public class VerifyHospitalizationServlet extends HttpServlet {

    private HospitalizationService hospitalizationService = new HospitalizationServiceImpl();
    private PrescriptionService prescriptionService = new PrescriptionServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String pid = req.getParameter("pid");
        Hospitalization hospitalization = hospitalizationService.getHospitalization(pid);
        System.out.println(hospitalization);
        if(hospitalization == null){
            resp.getWriter().write("no");
        }else{
            resp.getWriter().write("yes");
        }

    }
}
