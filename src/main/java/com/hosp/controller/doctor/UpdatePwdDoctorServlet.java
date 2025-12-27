package com.hosp.controller.doctor;

import com.hosp.service.DoctorService;
import com.hosp.service.impl.DoctorServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/doctor/updatepwd")
public class UpdatePwdDoctorServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException{
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        String jobNum = req.getParameter("jobnum");
        String newpass = req.getParameter("newpass");

        DoctorService doctorService = new DoctorServiceImpl();
        boolean flag = doctorService.updatePwd(jobNum,newpass);
        if(flag){
            resp.sendRedirect(req.getContextPath()+"/doctorInfo.jsp");
        }else{
            //resp.getWriter().write("fail");
        }
    }
}
