package com.hosp.listener;
//自定义监听器，监听application作用域对象地创建

import com.hosp.pojo.*;
import com.hosp.service.AnnouncementService;
import com.hosp.service.DepartmentService;
import com.hosp.service.DoctorService;
import com.hosp.service.ProfessionalTitleService;
import com.hosp.service.impl.AnnouncementServiceImpl;
import com.hosp.service.impl.DepartmentServiceImpl;
import com.hosp.service.impl.DoctorServiceImpl;
import com.hosp.service.impl.ProfessionalTitleServiceImpl;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@WebListener
public class MyWebApplicationListener implements ServletContextListener {
    //创建科室业务层对象和职称业务层对象
    private DepartmentService departmentService = new DepartmentServiceImpl();
    private ProfessionalTitleService professionalTitleService = new ProfessionalTitleServiceImpl();
    private DoctorService doctorService = new DoctorServiceImpl();
    private AnnouncementService announcementService = new AnnouncementServiceImpl();
    //创建对象时调用
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("contextInitialized");
        //获取科室列表和职称列表
        List<ProfessionalTitles> professionalTitleList = professionalTitleService.getProfessionalTitle();
        List<Departments> dlistLevelf = departmentService.getDepartListLevel(1);
        List<Departments> dlistLevelt = departmentService.getDepartListLevel(2);
        //获取今天之后的五天日期
        List<LocalDate> nextFiveDays = new ArrayList<>();
        LocalDate today = LocalDate.now();
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        //循环添加
        for(int i = 0;i < 5;i++) {
            cal.add(Calendar.DATE, i);
            nextFiveDays.add(today.plusDays(i));
        }
        System.out.println(nextFiveDays);
        //获取今天之前的十天的日期
        List<LocalDate> lastTenDays = new ArrayList<>();
        for(int i = 0;i < 10;i++) {
            lastTenDays.add(today.minusDays(i));
        }
        //获取本周日期
        ArrayList<String> weekDays = new ArrayList<>();
        Date currentDate = new Date();
        cal.setTime(currentDate);
        cal.set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY);
        Date startOfWeek = cal.getTime();
        for(int i = 0;i < 7;i++) {
            weekDays.add(sdf.format(cal.getTime()));
            cal.add(Calendar.DAY_OF_YEAR, 1);
        }
        //获取公告列表
        List<Annoucement> announcements = announcementService.getAnnoucementListAll();
        List<Doctors> doctors = doctorService.getDoctorsAll();
        List<Departments> departs = departmentService.getDepartListAll("0");
        System.out.println(announcements);
        System.out.println(doctors);
        System.out.println(departs);
        //获取application作用域
        ServletContext application = sce.getServletContext();
        application.setAttribute("ptlist",professionalTitleList);
        application.setAttribute("dlistLevelf",dlistLevelf);
        application.setAttribute("dlistLevelt",dlistLevelt);
        application.setAttribute("nextFiveDays",nextFiveDays);
        application.setAttribute("lastTenDays",lastTenDays);
        application.setAttribute("weekDays",weekDays);
        application.setAttribute("announcements",announcements);
        application.setAttribute("doctors",doctors);
        application.setAttribute("departs",departs);
    }
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("contextDestroyed");
    }
}
