package com.hosp.controller.doctor;

import com.hosp.pojo.Departments;
import com.hosp.pojo.DoctorSchedule;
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
import java.util.List;

@WebServlet("/doctor/getdoctorschedule")
public class GetDoctorScheduleServlet extends HttpServlet {
    private DoctorService doctorService = new DoctorServiceImpl();
    private DepartmentService departmentService = new DepartmentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException,IOException {
        doPost(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException,IOException {
        String did = req.getParameter("did");//部门id
        String date = null;


        String departmentName = departmentService.getDepartNameById(did);
        //获取上午的排班信息
        List<DoctorSchedule> amDoctorSchedule = doctorService.getDoctorScheduleByTime("上午",did, date);
        //获取下午的排班信息
        List<DoctorSchedule> pmDoctorSchedule = doctorService.getDoctorScheduleByTime("下午",did, date);

        System.out.println("amSch"+amDoctorSchedule);
        System.out.println("pmSch"+pmDoctorSchedule);
        req.setAttribute("amDoctorSchedule",amDoctorSchedule);
        req.setAttribute("pmDoctorSchedule",pmDoctorSchedule);

        req.setAttribute("departmentName",departmentName);
        req.getRequestDispatcher("/doctorSchedule.jsp").forward(req, resp);

    }
}
