package com.hosp.controller.depart;

import com.hosp.pojo.Departments;
import com.hosp.service.DepartmentService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/depart/getScheduleList")
public class GetScheduleListServlet extends HttpServlet {
    private DepartmentService departmentService=new com.hosp.service.impl.DepartmentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(); // 获取当前请求的HttpSession对象
        List<Departments> departmentsList = departmentService.getdepartmentList(0);
        System.out.println("departmentsList = " + departmentsList);
        session.setAttribute("dlist", departmentsList); // 将数据存储到会话范围
        // 你可以选择跳转到另一个Servlet或JSP，或者继续处理其他逻辑
        // 注意：这里不再使用forward，因为我们已经将数据存储到了会话中
        // 如果需要，你可以将用户重定向到另一个页面
        resp.sendRedirect(req.getContextPath() + "/schedule.jsp"); // 重定向到schedule.jsp
    }
}
