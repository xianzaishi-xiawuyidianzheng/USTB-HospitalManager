package com.hosp.service;

import com.github.pagehelper.PageInfo;
import com.hosp.pojo.Hospitalization;
import com.hosp.pojo.HospitalizationQuery;

public interface HospitalizationService {

    boolean addHospitalization(Hospitalization hospitalization);

    Hospitalization getHospitalization(String pid);

    PageInfo getHospitalizationListPage(HospitalizationQuery hospitalizationQuery);
    boolean deleteById(String id);

    boolean dischargedById(String hid);

    boolean changeStatus(String hid);
}
