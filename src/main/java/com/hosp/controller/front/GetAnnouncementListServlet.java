package com.hosp.controller.front;

import com.hosp.pojo.Annoucement;
import com.hosp.service.AnnouncementService;
import com.hosp.service.impl.AnnouncementServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/front/getannouncementlist")
public class GetAnnouncementListServlet extends HttpServlet {
    private AnnouncementService announcementService = new AnnouncementServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        List<Annoucement> announcements = announcementService.getAnnoucementListAll();
        System.out.println(announcements);
        req.setAttribute("announcements", announcements);
        req.getRequestDispatcher("/announcementDisplay.jsp").forward(req, resp);

    }
}
