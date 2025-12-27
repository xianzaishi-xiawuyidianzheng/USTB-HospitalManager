package com.hosp.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hosp.mapper.AppointmentMapper;
import com.hosp.pojo.AppointmentQuery;
import com.hosp.pojo.Appointments;
import com.hosp.service.AppointmentService;
import com.hosp.util.MybatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class AppointmentServiceImpl implements AppointmentService {
    //根据日期和医生工号获取预约信息（患者姓名，手机号，预约时间，身份证号）
    @Override
    public PageInfo getPatientListByDate(AppointmentQuery appointmentQuery) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            AppointmentMapper appointmentMapper = sqlSession.getMapper(AppointmentMapper.class);
            //获取参数
            String page = appointmentQuery.getPage();
            //分页查询
            if(page != null && !"".equals(page)){
                PageHelper.startPage(Integer.valueOf(page),5);
            }else{
                PageHelper.startPage(1,5);
            }
            //获取查询结果
            List<Appointments> patientListByDate = appointmentMapper.getPatientListByDate(appointmentQuery);
            //封装分页对象
            PageInfo pageInfo = new PageInfo(patientListByDate);
            //输出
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
    public boolean updateAppointment(String aid) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            AppointmentMapper appointmentMapper = sqlSession.getMapper(AppointmentMapper.class);
            appointmentMapper.updateAppointment(aid);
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
    public Integer getPatientId(String cardNumber) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            AppointmentMapper appointmentMapper = sqlSession.getMapper(AppointmentMapper.class);
            return appointmentMapper.getPatientId(cardNumber);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }

    @Override
    public boolean addAppointment(Appointments appointment) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            AppointmentMapper appointmentMapper = sqlSession.getMapper(AppointmentMapper.class);
            appointmentMapper.addAppointment(appointment);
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
    public PageInfo getPatientListHistory(AppointmentQuery appointmentQuery) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            AppointmentMapper appointmentMapper = sqlSession.getMapper(AppointmentMapper.class);
            //获取参数
            String page = appointmentQuery.getPage();
            //分页查询
            if(page != null && !"".equals(page)){
                PageHelper.startPage(Integer.valueOf(page),5);
            }else{
                PageHelper.startPage(1,5);
            }
            //获取查询结果
            List<Appointments> patientListHistory = appointmentMapper.getPatientListHistory(appointmentQuery);
            //封装分页对象
            PageInfo pageInfo = new PageInfo(patientListHistory);
            //输出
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
    public boolean cancelAppointmentById(String aid) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            AppointmentMapper appointmentMapper = sqlSession.getMapper(AppointmentMapper.class);
            appointmentMapper.cancelAppointmentById(Integer.valueOf(aid));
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
