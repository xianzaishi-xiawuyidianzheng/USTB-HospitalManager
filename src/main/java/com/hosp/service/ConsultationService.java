package com.hosp.service;

import com.github.pagehelper.PageInfo;
import com.hosp.pojo.ConsultationQuery;

public interface ConsultationService {

    PageInfo getConsultationListPage(ConsultationQuery consultationQuery);

    boolean deleteById(String id);

    boolean updateConsultationById(int id);
}
