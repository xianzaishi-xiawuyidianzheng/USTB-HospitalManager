package com.hosp.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;

@WebServlet("/upLoadFile")
@MultipartConfig
public class UpLoadServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Part part = req.getPart("file");
        //获取服务器的路径
        String realPath = req.getServletContext().getRealPath("");
        System.out.println(realPath);

        String submittedFileName = part.getSubmittedFileName();
        part.write(realPath + "/" + submittedFileName);
        req.setAttribute("name", submittedFileName);
        req.getRequestDispatcher("/success.jsp").forward(req, resp);

    }
}
