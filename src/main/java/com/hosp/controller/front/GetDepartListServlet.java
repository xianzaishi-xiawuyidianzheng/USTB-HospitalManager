package com.hosp.controller.front;

import com.hosp.pojo.Departments;
import com.hosp.service.DepartmentService;
import com.hosp.service.impl.DepartmentServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/front/getdepartlist")
public class GetDepartListServlet extends HttpServlet {
    private DepartmentService departmentService = new DepartmentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String did = req.getParameter("did");//一级部门id
        if(did == null || did.equals("")) {
            did = "1";
        }
        Departments fDepart = departmentService.getDepartmentById(did);//获取一级科室
        List<Departments> sDeparts = departmentService.getDepartListAll(did);//获取二级科室列表

        req.setAttribute("sDeparts", sDeparts);
        req.setAttribute("fDepart", fDepart);

        req.getRequestDispatcher("/departsDisplay.jsp").forward(req, resp);

    }
}
