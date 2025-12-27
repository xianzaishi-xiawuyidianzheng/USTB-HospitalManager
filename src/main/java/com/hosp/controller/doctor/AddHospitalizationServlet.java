package com.hosp.controller.doctor;

import com.hosp.pojo.Appointments;
import com.hosp.pojo.Hospitalization;
import com.hosp.service.AppointmentService;
import com.hosp.service.HospitalizationService;
import com.hosp.service.impl.AppointmentServiceImpl;
import com.hosp.service.impl.HospitalizationServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/*
 *科室添加
 */
@WebServlet("/doctor/addhospitalization")
public class AddHospitalizationServlet extends HttpServlet {

    private HospitalizationService hospitalizationService = new HospitalizationServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String pid = req.getParameter("pid");
        String did = req.getParameter("did");
        String cost = req.getParameter("cost");
        String roomNumber = req.getParameter("roomnumber");
        String paymentStatus = req.getParameter("paymentstatus");
        String hosStatus = req.getParameter("hosstatus");
        String isInsured = req.getParameter("isinsured");


        System.out.println("pid:" + pid);
        System.out.println("did:" + did);
        System.out.println("cost:" + cost);
        System.out.println("roomNumber:" + roomNumber);
        System.out.println("paymentStatus:" + paymentStatus);
        System.out.println("hosStatus:" + hosStatus);
        System.out.println("isInsured:" + isInsured);
        Hospitalization hospitalization = new Hospitalization(cost,hosStatus,isInsured,Integer.valueOf(pid),paymentStatus,roomNumber);

        System.out.println(hospitalization);
        boolean flag = hospitalizationService.addHospitalization(hospitalization);
        if (flag) {
            resp.sendRedirect(req.getContextPath()+"/doctor/getpatientlist?did="+did);
        }



    }
}
