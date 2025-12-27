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
@WebServlet("/doctor/gethospitalization")
public class GetHospitalizationServlet extends HttpServlet {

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
        String date = req.getParameter("date");

        Hospitalization hospitalization = hospitalizationService.getHospitalization(pid);
        String paymentStatus = hospitalization.getPaymentStatus();
        String isInsured = hospitalization.getIsInsured();
        String hosStatus = hospitalization.getHospitalizationStatus();
        if(paymentStatus == "paid"){
            hospitalization.setPaymentStatus("已支付");
        }else if(paymentStatus == "unpaid"){
            hospitalization.setPaymentStatus("未支付");
        }else{
            hospitalization.setPaymentStatus("部分支付");
        }
        if(isInsured == "1"){
            hospitalization.setIsInsured("有");
        }else{
            hospitalization.setIsInsured("无");
        }
        if(hosStatus == "admitted"){
            hospitalization.setHospitalizationStatus("已入院");
        }else if(hosStatus == "discharged"){
            hospitalization.setHospitalizationStatus("已出院");
        }else{
            hospitalization.setHospitalizationStatus("办理中");
        }
        System.out.println(hospitalization);
        Patients patient = prescriptionService.getPatientById(pid);
        System.out.println(patient);

        req.setAttribute("hospitalization", hospitalization);
        req.setAttribute("patient",patient);
        req.setAttribute("date",date);

        req.getRequestDispatcher("/getHospitalization.jsp").forward(req, resp);

    }
}
