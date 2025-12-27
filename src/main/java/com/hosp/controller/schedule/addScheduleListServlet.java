package com.hosp.controller.schedule;

import com.hosp.pojo.DoctorSchedule;
import com.hosp.service.DepartmentService;
import com.hosp.service.DoctorService;
import com.hosp.service.ScheduleService;
import com.hosp.service.impl.DepartmentServiceImpl;
import com.hosp.service.impl.DoctorServiceImpl;
import com.hosp.service.impl.ScheduleServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/schedule/addScheduleList")
public class addScheduleListServlet extends HttpServlet {
    private DepartmentService departmentService = new DepartmentServiceImpl();
    private DoctorService doctorService = new DoctorServiceImpl();
    private ScheduleService scheduleService = new ScheduleServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String id = req.getParameter("id");
        String title = req.getParameter("title");
        String dname = req.getParameter("dname");//医生姓名
        String datetime = req.getParameter("datetime");
        String cname = req.getParameter("cname");//科室名称
        String num = req.getParameter("num");
        //封装department对象
        String getcname = departmentService.getcid(cname);//department_id
        String getdname = doctorService.getdid(dname);//doctor_id
        DoctorSchedule doctorSchedule = new DoctorSchedule();
        doctorSchedule.setScheduleId(Integer.valueOf(id));
        doctorSchedule.setDepartmentId(Integer.valueOf(getcname));
        doctorSchedule.setDate(datetime);
        doctorSchedule.setDoctorId(Integer.valueOf(getdname));
        doctorSchedule.setVisitCount(num);
        doctorSchedule.setShiftTime(title);
        boolean flag = scheduleService.addSchedule(doctorSchedule);
        if(flag){
            req.setAttribute("id", getcname);
            resp.sendRedirect(req.getContextPath()+"/schedule/GetScheduleList");
        }
    }
}
