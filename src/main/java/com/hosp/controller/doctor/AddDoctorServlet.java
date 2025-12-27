package com.hosp.controller.doctor;

import com.hosp.pojo.Departments;
import com.hosp.pojo.Doctors;
import com.hosp.service.DoctorService;
import com.hosp.service.impl.DoctorServiceImpl;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/*
 *科室添加
 */
@WebServlet("/doctor/addDoctor")
public class AddDoctorServlet extends HttpServlet {
    private DoctorService doctorService = new DoctorServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String cid = req.getParameter("cid");
        String num = req.getParameter("num");
        boolean flag = doctorService.addDoctor(cid,num);
        if(flag){
            ServletContext application = getServletContext();
            List<Doctors> doctors = doctorService.getDoctorsAll();
            application.setAttribute("doctors",doctors);

            resp.sendRedirect(req.getContextPath()+"/doctorList.jsp");
        }


    }
}
