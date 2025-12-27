package com.hosp.controller.doctor;

import com.hosp.pojo.Doctors;
import com.hosp.service.DoctorService;
import com.hosp.service.impl.DoctorServiceImpl;
import com.hosp.util.FileUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;

/*
 *科室添加
 */
@MultipartConfig
@WebServlet("/doctor/updateDoctor")
public class UpdateDoctorServlet extends HttpServlet {
    private DoctorService doctorService = new DoctorServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String  name= req.getParameter("name");
        String num = req.getParameter("jobNumber");
        String email = req.getParameter("email");
        String pid = req.getParameter("pid");//职称id
        String fee = req.getParameter("fee");
        String entryDate = req.getParameter("entryDate");
        String phone = req.getParameter("phone");
        String intro = req.getParameter("intro");
        String avatarDefault = req.getParameter("avatarDefault");
        //封装参数
        Doctors doctor = new Doctors();
        doctor.setName(name);
        doctor.setEmail(email);
        doctor.setPhone(phone);
        doctor.setEntryDate(entryDate);
        doctor.setJobNumber(num);
        doctor.setIntroduction(intro);
        doctor.setProfessionalTitleId(Integer.valueOf(pid));
        doctor.setRegistrationFee(fee);

        //判断是否有文件上传
        Part part = req.getPart("file");
        if(part != null && part.getSize() >0) {
            //返回文件成功上传后的路径
            String file = FileUtil.transferTo(req, "file");
            //设置到doctor对象中
            doctor.setAvatar(file);
        }else{
            doctor.setAvatar(avatarDefault);
        }

        boolean flag = doctorService.updateDoctorByJobNum(doctor);
        if(flag){
            //1.直接跳转登陆界面
            //2.替换session中的信息
            doctorService.updateDoctorByJobNum(doctor);
            req.getSession().setAttribute("doctor", doctorService.getDoctorByJobNum(num));
            resp.sendRedirect(req.getContextPath() + "/doctorInfo.jsp");
        }


    }
}
