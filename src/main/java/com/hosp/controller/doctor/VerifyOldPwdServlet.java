package com.hosp.controller.doctor;

import com.hosp.service.DoctorService;
import com.hosp.service.impl.DoctorServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/doctor/verifypwd")
public class VerifyOldPwdServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException,IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException,IOException {
        //获取参数
        String mpass = req.getParameter("mpass");
        String jobNum = req.getParameter("jobnum");

        DoctorService doctorService = new DoctorServiceImpl();
        boolean flag = doctorService.verifyOldPwd(jobNum,mpass);

        if(flag){//用户名密码匹配
            resp.getWriter().write("true");
        }else{//用户名密码不匹配
            resp.getWriter().write("false");
        }

    }
}
