package com.hosp.controller.front;

import com.hosp.pojo.Doctors;
import com.hosp.service.DoctorService;
import com.hosp.service.impl.DoctorServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/front/getdoctorlistbydid")
public class GetDoctorListByDidServlet extends HttpServlet {
    private DoctorService doctorService = new DoctorServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String did = req.getParameter("did");
        String departName = req.getParameter("dname");

        if(did == null|| did.equals("")){
            did="6";
        }
        if(departName == null || departName.equals("")){
            departName="心内科";
        }
        List<Doctors> doctors = doctorService.getDoctorListByDid(did);

        req.setAttribute("doctors", doctors);
        req.setAttribute("departName", departName);
        req.getRequestDispatcher("/doctorsDisplay.jsp").forward(req, resp);

    }
}
