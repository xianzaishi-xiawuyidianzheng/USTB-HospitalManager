package com.hosp.controller.announcement;

import com.hosp.pojo.Annoucement;
import com.hosp.service.AnnouncementService;
import com.hosp.service.impl.AnnouncementServiceImpl;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/announcement/addAnnouncement")
public class addAnnouncementServlet extends HttpServlet {
    private AnnouncementService announcementService = new AnnouncementServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取参数
        String id = req.getParameter("id");
        String content = req.getParameter("content");
        String datetime = req.getParameter("datetime");
        String author = req.getParameter("author");
        String title = req.getParameter("title");
        //封装department对象
        Annoucement annoucement = new Annoucement();
        annoucement.setContent(content);
        annoucement.setTitle(title);
        annoucement.setCreator(author);
        annoucement.setAnnouncementId(Integer.valueOf(id));
        annoucement.setCreationTime(datetime);

        boolean flag = announcementService.addAnnoucement(annoucement);
        if(flag){
            //更新app域中的公告
            ServletContext application = getServletContext();
            List<Annoucement> announcements = announcementService.getAnnoucementListAll();
            application.setAttribute("announcements",announcements);


            resp.sendRedirect(req.getContextPath()+"/announcement/getAnnouncementList");
        }
    }
}
