package com.hosp.controller.schedule;

import com.github.pagehelper.PageInfo;
import com.hosp.service.ScheduleService;
import com.hosp.service.impl.ScheduleServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/schedule/GetScheduleList")
public class GetScheduleListServlet extends HttpServlet {
    private ScheduleService scheduleService = new ScheduleServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req,resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        String page = req.getParameter("page");
        String id = req.getParameter("id");
        if (id != null && !id.isEmpty()) {
            session.setAttribute("selectedDepartmentId", id);
        }
        id = (String) session.getAttribute("selectedDepartmentId");
        PageInfo pageInfo = scheduleService.getScheduleListPage(page, Integer.parseInt(id));
        req.setAttribute("pageInfo", pageInfo);
        req.getRequestDispatcher("/schedule.jsp").forward(req, resp);
    }
}
