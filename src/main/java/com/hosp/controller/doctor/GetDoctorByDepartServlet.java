package com.hosp.controller.doctor;

import com.alibaba.fastjson.JSON;
import com.hosp.pojo.Departments;
import com.hosp.pojo.Doctors;
import com.hosp.service.DepartmentService;
import com.hosp.service.DoctorService;
import com.hosp.service.impl.DepartmentServiceImpl;
import com.hosp.service.impl.DoctorServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 * @author Chandery
 * @version 1.0
 * @description: 通过科室获取医生
 * @date 2024/7/17 15:31
 */
@WebServlet("/depart/getDoctorByDepart")
public class GetDoctorByDepartServlet extends HttpServlet {
    DoctorService doctorService=new DoctorServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String did = req.getParameter("did");
        System.out.println("did:" + did);
        List<Doctors> dlist = doctorService.getDoctorsByDid(did);
        System.out.println("dlist:" + dlist);
        //获取输出对象
        PrintWriter out = resp.getWriter();
        out.print(JSON.toJSON(dlist));//转换为JSON格式
        out.flush();
        out.close();
    }
}
