package com.hosp.controller.prescription;

import com.hosp.service.ConsultationService;
import com.hosp.service.impl.ConsultationServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/*
 *科室添加
 */
@WebServlet("/prescription/deleteById")
public class DeleteByIdServlet extends HttpServlet {
    private ConsultationService consultationService = new ConsultationServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String id = req.getParameter("id");

        boolean flag = consultationService.deleteById(id);
        if(flag){
            resp.sendRedirect(req.getContextPath()+"/consultation/getConsultationList");
        }


    }
}
