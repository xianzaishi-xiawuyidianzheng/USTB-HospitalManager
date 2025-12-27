package com.hosp.controller.patient;

import com.hosp.service.PatientService;
import com.hosp.service.impl.PatientServiceIml;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/patient/updatePatientPwd")
public class UpdatePatientPwdServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        String pid = req.getParameter("pid");
        String newpass = req.getParameter("newpass");

        PatientService patientService = new PatientServiceIml();
        boolean flag = patientService.updatePwd(pid,newpass);
        if(flag){
            resp.sendRedirect(req.getContextPath()+"/patientInfo.jsp");
        }else{
            //resp.getWriter().write("fail");
        }
    }
}
