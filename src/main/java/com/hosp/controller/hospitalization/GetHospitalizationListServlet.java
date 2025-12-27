//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.hosp.controller.hospitalization;

import com.github.pagehelper.PageInfo;
import com.hosp.pojo.ConsultationQuery;
import com.hosp.pojo.Hospitalization;
import com.hosp.pojo.HospitalizationQuery;
import com.hosp.service.ConsultationService;
import com.hosp.service.HospitalizationService;
import com.hosp.service.impl.ConsultationServiceImpl;
import com.hosp.service.impl.HospitalizationServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet({"/hospitalization/getHospitalizationList"})
public class GetHospitalizationListServlet extends HttpServlet {
    private HospitalizationService hospitalizationService = new HospitalizationServiceImpl();

    public GetHospitalizationListServlet() {
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doPost(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pname=req.getParameter("pname");
        String paymentStatus=req.getParameter("paymentStatus");
        String pid = req.getParameter("pid");
        String page = req.getParameter("page");
        HospitalizationQuery hospitalizationQuery = new HospitalizationQuery(paymentStatus,pid,page,pname);
        System.out.println("hospitalizationQuery=" + hospitalizationQuery);
        PageInfo pageInfo = hospitalizationService.getHospitalizationListPage(hospitalizationQuery);
        System.out.println("pageInfo:"+pageInfo);
        req.setAttribute("pageInfo", pageInfo);
        req.setAttribute("hospitalizationQuery", hospitalizationQuery);
        req.getRequestDispatcher("/hospitalizationList.jsp").forward(req, resp);
    }
}
