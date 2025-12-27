package com.hosp.service;

import com.github.pagehelper.PageInfo;
import com.hosp.pojo.Annoucement;

import java.util.List;

public interface AnnouncementService {

   

    boolean deleteAnnouncementById(String id);


    PageInfo getAnnoucementListPage(String page, int id);

    boolean addAnnoucement(Annoucement annoucement);

    List<Annoucement> getAnnoucementListAll();
}
