//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.hosp.controller.consultation;

import com.github.pagehelper.PageInfo;
import com.hosp.pojo.ConsultationQuery;
import com.hosp.service.ConsultationService;
import com.hosp.service.impl.ConsultationServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet({"/consultation/getConsultationList"})
public class GetConsultationListServlet extends HttpServlet {
    private ConsultationService consultationService = new ConsultationServiceImpl();

    public GetConsultationListServlet() {
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doPost(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String ptid=req.getParameter("ptid");
        String did = req.getParameter("did");
        String pid = req.getParameter("pid");
        String page = req.getParameter("page");
        System.out.println("ptid:"+ptid);
        System.out.println("did:"+did);
        ConsultationQuery consultationQuery = new ConsultationQuery(did, pid, page,ptid);
        System.out.println("consulationQuery=" + consultationQuery);
        PageInfo pageInfo = consultationService.getConsultationListPage(consultationQuery);
        System.out.println("pageInfo:"+pageInfo);
        req.setAttribute("pageInfo", pageInfo);
        req.setAttribute("consulationQuery", consultationQuery);
        req.getRequestDispatcher("/consulationList.jsp").forward(req, resp);
    }
}
