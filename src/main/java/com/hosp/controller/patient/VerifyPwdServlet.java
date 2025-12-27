package com.hosp.controller.patient;

import com.hosp.service.PatientService;
import com.hosp.service.impl.PatientServiceIml;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/patient/verifyPwd")
public class VerifyPwdServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException,IOException {
        //获取参数
        String mpass = req.getParameter("mpass");
        String pid = req.getParameter("pid");

        PatientService patientService = new PatientServiceIml();
        boolean flag = patientService.verifyPwd(pid,mpass);

        if(flag){//用户名密码匹配
            resp.getWriter().write("true");
        }else{//用户名密码不匹配
            resp.getWriter().write("false");
        }

    }
}
