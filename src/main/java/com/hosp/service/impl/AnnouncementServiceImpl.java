package com.hosp.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hosp.mapper.AnnoucementMapper;
import com.hosp.pojo.Annoucement;
import com.hosp.service.AnnouncementService;
import com.hosp.util.MybatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.Collections;
import java.util.List;

public class AnnouncementServiceImpl implements AnnouncementService {


    @Override
    public boolean deleteAnnouncementById(String id) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            AnnoucementMapper annoucementMapper = sqlSession.getMapper(AnnoucementMapper.class);
            annoucementMapper.deleteAnnouncementById(Integer.valueOf(id));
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

    @Override
    public PageInfo getAnnoucementListPage(String page, int i) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            AnnoucementMapper annoucementMapper = sqlSession.getMapper(AnnoucementMapper.class);
            //使用分页插件进行查询
            //pagenum,用户请求的当前页pageSize
            if(page != null && !"".equals(page)){
                PageHelper.startPage(Integer.valueOf(page),5);
            }else{
                PageHelper.startPage(1,5);
            }
            //紧跟着分页代码后的第一个查询默认分页
            List<Annoucement> annoucementsList = annoucementMapper.getAnnoucementList();
            PageInfo pageInfo = new PageInfo(annoucementsList);
            System.out.println(pageInfo);
            return pageInfo;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

    @Override
    public boolean addAnnoucement(Annoucement annoucement) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            AnnoucementMapper annoucementMapper = sqlSession.getMapper(AnnoucementMapper.class);
            annoucementMapper.addAnnoucement(annoucement);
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

    @Override
    public List<Annoucement> getAnnoucementListAll() {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            AnnoucementMapper annoucementMapper = sqlSession.getMapper(AnnoucementMapper.class);
            return annoucementMapper.getAnnoucementList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }


}
