package com.hosp.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/user/logout")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        doPost(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        //获取请求中的参数
        HttpSession session = req.getSession();
        String rid = req.getParameter("r");
        //根据角色判断移除session中的用户信息，跳转到用户界面
        if("1".equals(rid)){
            session.setAttribute("admin",null);
            req.getSession().removeAttribute("admin");
            resp.sendRedirect(req.getContextPath()+"/login.jsp");
        }else if("2".equals(rid)){
            session.setAttribute("doctor",null);
            req.getSession().removeAttribute("doctor");
            resp.sendRedirect(req.getContextPath()+"/login.jsp");
        }else if("3".equals(rid)){
            session.setAttribute("patient",null);
            req.getSession().removeAttribute("patient");
            resp.sendRedirect(req.getContextPath()+"/index.jsp");
        }
    }
}
