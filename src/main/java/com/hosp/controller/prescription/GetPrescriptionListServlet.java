//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.hosp.controller.prescription;

import com.github.pagehelper.PageInfo;
import com.hosp.pojo.ConsultationQuery;
import com.hosp.pojo.PrescriptionQuery;
import com.hosp.service.ConsultationService;
import com.hosp.service.PrescriptionService;
import com.hosp.service.impl.ConsultationServiceImpl;
import com.hosp.service.impl.PrescriptionServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;

@WebServlet({"/prescription/getPrescriptionList"})
public class GetPrescriptionListServlet extends HttpServlet {
    private PrescriptionService prescriptionService = new PrescriptionServiceImpl();

    public GetPrescriptionListServlet() {
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doPost(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String ptid=req.getParameter("ptid");
        String did = req.getParameter("did");
        String pid = req.getParameter("pid");
        String page = req.getParameter("page");
        String date = req.getParameter("date");
        System.out.println("ptid:"+ptid);
        System.out.println("did:"+did);
        PrescriptionQuery prescriptionQuery = new PrescriptionQuery(did, pid, page,ptid,date);
        System.out.println("prescriptionQuery=" + prescriptionQuery);
        PageInfo pageInfo = prescriptionService.getPrescriptionListPage(prescriptionQuery);
        System.out.println("pageInfo:"+pageInfo);
        req.setAttribute("pageInfo", pageInfo);
        req.setAttribute("prescriptionQuery", prescriptionQuery);
        req.getRequestDispatcher("/prescriptionList.jsp").forward(req, resp);
    }
}
