package com.hosp.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hosp.mapper.HospitalizationMapper;
import com.hosp.mapper.PrescriptionMapper;
import com.hosp.pojo.Hospitalization;
import com.hosp.pojo.HospitalizationQuery;
import com.hosp.service.HospitalizationService;
import com.hosp.util.MybatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class HospitalizationServiceImpl implements HospitalizationService {

    @Override
    public boolean addHospitalization(Hospitalization hospitalization) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            HospitalizationMapper hospitalizationMapper = sqlSession.getMapper(HospitalizationMapper.class);
            hospitalizationMapper.addHospitalization(hospitalization);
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
    public Hospitalization getHospitalization(String pid) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            HospitalizationMapper hospitalizationMapper = sqlSession.getMapper(HospitalizationMapper.class);
            return hospitalizationMapper.getHospitalization(pid);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }

    @Override
    public PageInfo getHospitalizationListPage(HospitalizationQuery hospitalizationQuery) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            HospitalizationMapper hospitalizationMapper = sqlSession.getMapper(HospitalizationMapper.class);
            String page = hospitalizationQuery.getPage();
            //分页查询
            if(page != null && !"".equals(page)){
                PageHelper.startPage(Integer.valueOf(page),5);
            }else{
                PageHelper.startPage(1,5);
            }
            System.out.println(hospitalizationQuery);
            //紧跟着第一个查询
            List<Hospitalization> hlist = hospitalizationMapper.getHospitalizationList(hospitalizationQuery);
            //创建分页对象并封装集合数据
            PageInfo pageInfo = new PageInfo(hlist);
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
            HospitalizationMapper hospitalizationMapper = sqlSession.getMapper(HospitalizationMapper.class);
            hospitalizationMapper.deleteById(Integer.valueOf(id));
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
    public boolean dischargedById(String hid) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            HospitalizationMapper hospitalizationMapper = sqlSession.getMapper(HospitalizationMapper.class);
            hospitalizationMapper.dischargedById(Integer.valueOf(hid));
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
    public boolean changeStatus(String hid) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            HospitalizationMapper hospitalizationMapper = sqlSession.getMapper(HospitalizationMapper.class);
            hospitalizationMapper.changeStatus(hid);
            System.out.println("支付成功");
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
}
