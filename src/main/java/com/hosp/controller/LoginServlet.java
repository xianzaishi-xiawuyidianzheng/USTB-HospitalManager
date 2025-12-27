package com.hosp.controller;

import com.hosp.pojo.Admins;
import com.hosp.pojo.Doctors;
import com.hosp.service.AdminService;
import com.hosp.service.DoctorService;
import com.hosp.service.impl.AdminServiceImpl;
import com.hosp.service.impl.DoctorServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/user/login")
public class LoginServlet extends HttpServlet {
    private AdminService adminService = new AdminServiceImpl();
    private DoctorService doctorService = new DoctorServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        doPost(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        //获取请求中的参数
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String rid = req.getParameter("rid");
        //不会出现空指针异常
        if("1".equals(rid)){//管理员
            //管理员登陆方法
            Admins admins = adminService.login(username,password);
            if(admins != null){//查询成功
                HttpSession session = req.getSession();
                session.setMaxInactiveInterval(900);
                session.setAttribute("admin", admins);
                resp.sendRedirect(req.getContextPath()+"/adminindex.jsp");
            }else{
                resp.sendRedirect(req.getContextPath()+"/login.jsp?flag=f");
            }
        }else if("2".equals(rid)){ //医生
            //医生登陆方法
            Doctors doctor = doctorService.login(username,password);
            if(doctor != null){
                HttpSession session = req.getSession();
                session.setMaxInactiveInterval(900);
                session.setAttribute("doctor",doctor);
                resp.sendRedirect(req.getContextPath()+"/doctorindex.jsp");
            }else{
                resp.sendRedirect(req.getContextPath()+"/login.jsp?flag=f");
            }
        }
    }
}
