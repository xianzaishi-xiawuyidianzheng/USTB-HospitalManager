package com.hosp.controller.front;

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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet("/front/getschedule")
public class GetScheduleServlet extends HttpServlet {
    private DoctorService doctorService = new DoctorServiceImpl();
    private DepartmentService departmentService = new DepartmentServiceImpl();
    private ScheduleService scheduleService = new ScheduleServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException,IOException {
        doPost(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException,IOException {
        String did = req.getParameter("did");//部门id
        String date = req.getParameter("date");

        if(did == null || "".equals(did)){
            did = "6";
        }
        if(date == null || "".equals(date)){
            LocalDate today = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            date = today.format(formatter);
        }

        String departmentName = departmentService.getDepartNameById(did);
        int dcount = scheduleService.getCountByDid(did,date);
        System.out.println(dcount);
        //获取上午的特定部门的排班信息
        List<DoctorSchedule> amDoctorSchedule = doctorService.getDoctorScheduleByTime("上午",did,date);
        //获取下午的特定部门的排班信息
        List<DoctorSchedule> pmDoctorSchedule = doctorService.getDoctorScheduleByTime("下午",did,date);

        System.out.println(amDoctorSchedule);
        System.out.println(pmDoctorSchedule);
        req.setAttribute("amDoctorSchedule",amDoctorSchedule);
        req.setAttribute("pmDoctorSchedule",pmDoctorSchedule);
        req.setAttribute("dcount",dcount);
        req.setAttribute("date",date);

        req.setAttribute("departmentName",departmentName);
        req.getRequestDispatcher("/scheduleDisplay.jsp").forward(req, resp);

    }
}
