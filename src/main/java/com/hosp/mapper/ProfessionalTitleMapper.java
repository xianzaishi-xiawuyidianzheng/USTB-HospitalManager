package com.hosp.mapper;

import com.hosp.pojo.ProfessionalTitles;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface ProfessionalTitleMapper {
    @Select("select * from professional_titles")
    List<ProfessionalTitles> getProfessionalTitle();
}
