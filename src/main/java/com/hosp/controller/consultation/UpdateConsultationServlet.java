package com.hosp.controller.consultation;

import com.hosp.pojo.Doctors;
import com.hosp.service.ConsultationService;
import com.hosp.service.DoctorService;
import com.hosp.service.impl.ConsultationServiceImpl;
import com.hosp.service.impl.DoctorServiceImpl;
import com.hosp.util.FileUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;

/*
 *科室添加
 */
@MultipartConfig
@WebServlet("/consultation/updateConsultationById")
public class UpdateConsultationServlet extends HttpServlet {
    private ConsultationService consultationService = new ConsultationServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String id= req.getParameter("cid");
//        String did = req.getParameter("did");
//        String pid = req.getParameter("pid");
        System.out.println("id:"+id);
//        System.out.println("did:"+did);
//        System.out.println("pid:"+pid);
        int Id=Integer.valueOf(id);
        boolean flag = consultationService.updateConsultationById(Id);
        if(flag){
            resp.sendRedirect(req.getContextPath()+"/consultation/getConsultationList");
        }

    }
}
