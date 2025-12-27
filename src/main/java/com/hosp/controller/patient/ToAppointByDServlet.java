package com.hosp.controller.patient;

import com.hosp.pojo.Departments;
import com.hosp.service.impl.DepartmentServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * @author Chandery
 * @version 1.0
 * @description: 处理根据科室预约，查询科室信息
 * @date 2024/7/17 15:01
 */
@WebServlet("/patient/toappoBydep")
public class ToAppointByDServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        DepartmentServiceImpl departmentService = new DepartmentServiceImpl();
        List<Departments> departList = departmentService.getDepartListAll("0");
        req.setAttribute("departList", departList);
        req.getRequestDispatcher("/appoBydep.jsp").forward(req, resp);

    }
}
