package com.hosp.controller.patient;

import com.hosp.pojo.Patients;
import com.hosp.service.PatientService;
import com.hosp.service.impl.PatientServiceIml;
import com.hosp.util.FileUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;

@WebServlet("/patient/getPatientInfo")
@MultipartConfig
public class GetPatientInfoServlet extends HttpServlet {

    private PatientService patientService = new PatientServiceIml();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String patientId = req.getParameter("patientId");
        String idCardNumber = req.getParameter("idCardNumber");
        String password = req.getParameter("password");
        String pname = req.getParameter("pname");
        String avator = req.getParameter("avatarDefault");
        String phone = req.getParameter("phone");
        String email = req.getParameter("email");
        String balance = req.getParameter("balance");
        //封装对象
        //Patients(Integer patientId, String idCardNumber, String password, String name, String avatar, String phone, String email, String balance)
        Patients patient = new Patients();
        patient.setPatientId(Integer.valueOf(patientId));
        patient.setIdCardNumber(idCardNumber);
        patient.setPassword(password);
        patient.setPname(pname);
        patient.setAvator(avator);
        patient.setPhone(phone);
        patient.setEmail(email);
        patient.setBalance(balance);
        System.out.println(patient);
        //判断表单中是否包含文件上传
        Part part = req.getPart("myfile");
        if(part != null && part.getSize() > 0){//需要处理文件上传
            //返回文件上传成功后的路径
            String myfile = FileUtil.transferTo(req, "myfile");
            //设置到doctors对象
            patient.setAvator(myfile);
        }
        boolean flag = patientService.updateAvatar(patient);
        if(flag){
            //1、直接跳转登录页面，重新登录
            //2、替换Session中信息，重新查询医生信息，放到session
            patientService.updateAvatar(patient);
            patientService.updateBalance(balance,patientId);
            req.getSession().setAttribute("patient", patientService.getPatientByIdCard(idCardNumber));
            resp.sendRedirect(req.getContextPath() + "/patientInfo.jsp");
        }
    }
}
