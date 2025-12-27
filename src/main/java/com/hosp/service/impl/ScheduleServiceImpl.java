package com.hosp.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hosp.mapper.ProfessionalTitleMapper;
import com.hosp.mapper.ScheduleMapper;
import com.hosp.pojo.DoctorSchedule;
import com.hosp.service.ScheduleService;
import com.hosp.util.MybatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.sql.Date;
import java.util.Collections;
import java.util.List;

/**
 * @description: 实现排班业务层
 * @author Chandery
 * @date 2024/7/17 15:56
 * @version 1.0
 */
public class ScheduleServiceImpl implements ScheduleService {
    @Override
    public List<DoctorSchedule> getSchByDidDocDate(String did,String docid, Date date, String time) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            ScheduleMapper mapper = sqlSession.getMapper(ScheduleMapper.class);
            System.out.println("ScheduleServiceImpl.date="+date);
            List<DoctorSchedule> sch = mapper.getSchByDidDocDate(did, docid, date, time);
            return sch;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }
    @Override
    public PageInfo getScheduleListPage(String page, int id) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            ScheduleMapper scheduleMapper = sqlSession.getMapper(ScheduleMapper.class);
            //使用分页插件进行查询
            //pagenum,用户请求的当前页pageSize
            if(page != null && !"".equals(page)){
                PageHelper.startPage(Integer.valueOf(page),5);
            }else{
                PageHelper.startPage(1,5);
            }
            //紧跟着分页代码后的第一个查询默认分页
            List<DoctorSchedule> dList = scheduleMapper.getScheduleList(id);
            //循环遍历科室集合，添加是否有下级科室的属性
            PageInfo pageInfo = new PageInfo(dList);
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
    public boolean addSchedule(DoctorSchedule doctorSchedule) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            ScheduleMapper scheduleMapper = sqlSession.getMapper(ScheduleMapper.class);
            scheduleMapper.addSchedule(doctorSchedule);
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
    public boolean deleteScheduleById(String id) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            ScheduleMapper scheduleMapper = sqlSession.getMapper(ScheduleMapper.class);
            scheduleMapper.deleteScheduleById(Integer.valueOf(id));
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
    public int getCountByDid(String did, String date) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            ScheduleMapper mapper = sqlSession.getMapper(ScheduleMapper.class);
            return mapper.getCountByDid(did,date);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }

}
