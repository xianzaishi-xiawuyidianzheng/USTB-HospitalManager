package com.hosp.service.impl;


import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hosp.mapper.ConsultationMapper;
import com.hosp.pojo.Consultation;
import com.hosp.pojo.ConsultationQuery;
import com.hosp.service.ConsultationService;
import com.hosp.util.MybatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class ConsultationServiceImpl implements ConsultationService {


    @Override
    public PageInfo getConsultationListPage(ConsultationQuery consultationQuery) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            ConsultationMapper consultationMapper = sqlSession.getMapper(ConsultationMapper.class);
            String page = consultationQuery.getPage();
            //分页查询
            if(page != null && !"".equals(page)){
                PageHelper.startPage(Integer.valueOf(page),5);
            }else{
                PageHelper.startPage(1,5);
            }
            System.out.println(consultationQuery);
            //紧跟着第一个查询
            List<Consultation> clist = consultationMapper.getConsultationList(consultationQuery);
            //创建分页对象并封装集合数据
            PageInfo pageInfo = new PageInfo(clist);
            System.out.println(pageInfo);
            return pageInfo;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }

    @Override
    public boolean deleteById(String id) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            ConsultationMapper consultationMapper = sqlSession.getMapper(ConsultationMapper.class);
            consultationMapper.deleteById(Integer.valueOf(id));
            sqlSession.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            sqlSession.rollback();
            return false;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }

    @Override
    public boolean updateConsultationById(int id) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            ConsultationMapper consultationMapper = sqlSession.getMapper(ConsultationMapper.class);
            consultationMapper.updateConsultation(id);
            sqlSession.commit();//事务提交
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            sqlSession.rollback();//事务回滚
            return false;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }


}
