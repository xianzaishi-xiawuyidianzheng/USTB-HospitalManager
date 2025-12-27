package com.hosp.controller.patient;

import com.hosp.service.impl.PatientServiceIml;
import com.hosp.util.MybatisUtil;
import com.hosp.util.SendSmsUtil;
import org.apache.ibatis.session.SqlSession;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

/**
 * @author Chandery
 * @version 1.0
 * @description: 生成代码发送短信
 * @date 2024/7/18 18:00
 */

@WebServlet("/SendMessage")
public class SendMessageServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String phone = req.getParameter("phone");

        Random random = new Random();
        int code = random.nextInt(9000)+1000;
        String Code = String.valueOf(code);

        System.out.println("###当前生成的code为"+Code);
        System.out.println("###当前要发送的手机号为"+phone);


        PatientServiceIml patientServiceIml = new PatientServiceIml();
        boolean res;

        res = patientServiceIml.sendMessage(phone, Code);

        System.out.println("发送状态="+res);

        String ret;

        if (res){
            System.out.println("放入作用域");
            ret = Code;
        }else{
            ret = "-1";
        }

        PrintWriter writer = resp.getWriter();
        writer.print(ret);

        writer.flush();
        writer.close();
    }
}
