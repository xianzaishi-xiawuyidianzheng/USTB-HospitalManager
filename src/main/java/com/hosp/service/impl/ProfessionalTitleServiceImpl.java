package com.hosp.service.impl;

import com.hosp.mapper.ProfessionalTitleMapper;
import com.hosp.pojo.ProfessionalTitles;
import com.hosp.service.ProfessionalTitleService;
import com.hosp.util.MybatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class ProfessionalTitleServiceImpl implements ProfessionalTitleService {
    public List<ProfessionalTitles> getProfessionalTitle(){
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            ProfessionalTitleMapper professionalTitlemapper = sqlSession.getMapper(ProfessionalTitleMapper.class);
            return professionalTitlemapper.getProfessionalTitle();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }
}
