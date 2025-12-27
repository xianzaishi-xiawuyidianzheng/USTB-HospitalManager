package com.hosp.controller.patient;

import com.hosp.service.HospitalizationService;
import com.hosp.service.impl.HospitalizationServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/patient/dischargedById")
public class DischargedByIdServlet extends HttpServlet {
    private HospitalizationService hospitalizationService = new HospitalizationServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        System.out.println("进入了办理出院服务层");
        String hid = req.getParameter("hid");
        System.out.println("hid="+hid);
        String ppid = req.getParameter("ppid");
        System.out.println("出院获取="+ppid);
        boolean flag = hospitalizationService.dischargedById(hid);
        if (flag) {
            resp.sendRedirect(req.getContextPath() + "/patient/getHospitalization?pid="+ppid);
        }
    }
}
