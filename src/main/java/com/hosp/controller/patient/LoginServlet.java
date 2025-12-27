//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.hosp.controller.patient;

import com.hosp.pojo.Patients;
import com.hosp.service.impl.PatientServiceIml;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet({"/patient/Login"})
public class LoginServlet extends HttpServlet {
    public LoginServlet() {
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doPost(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idcard = req.getParameter("idcard");
        String password = req.getParameter("password");
        PatientServiceIml patientServiceIml = new PatientServiceIml();
        Patients patient = patientServiceIml.FindPatient(idcard, password);
        System.out.println(patient);
        if (patient != null) {
            HttpSession session = req.getSession();
            session.setMaxInactiveInterval(900);
            session.setAttribute("patient", patient);
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
        } else {
            resp.sendRedirect(req.getContextPath() + "/userlogin.jsp?flag=false");
        }

    }
}
