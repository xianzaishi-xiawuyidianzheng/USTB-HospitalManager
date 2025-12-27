package com.hosp.service.impl;


import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hosp.mapper.AppointmentMapper;
import com.hosp.mapper.ConsultationMapper;
import com.hosp.mapper.PrescriptionMapper;
import com.hosp.pojo.Consultation;
import com.hosp.pojo.Patients;
import com.hosp.pojo.Prescription;
import com.hosp.pojo.PrescriptionQuery;
import com.hosp.service.PrescriptionService;
import com.hosp.util.MybatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class PrescriptionServiceImpl implements PrescriptionService {

    @Override
    public boolean addPrescription(Prescription prescription) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            PrescriptionMapper prescriptionMapper = sqlSession.getMapper(PrescriptionMapper.class);
            prescriptionMapper.addPrescription(prescription);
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
    public Prescription getPrescription(String date, String pid, String did) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            PrescriptionMapper prescriptionMapper = sqlSession.getMapper(PrescriptionMapper.class);
            return prescriptionMapper.getPrescription(date, pid, did);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }

    @Override
    public Patients getPatientById(String pid) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            PrescriptionMapper prescriptionMapper = sqlSession.getMapper(PrescriptionMapper.class);
            return prescriptionMapper.getPatientById(pid);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }

    @Override
    public PageInfo getPrescriptionListPage(PrescriptionQuery prescriptionQuery) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            PrescriptionMapper prescriptionMapper = sqlSession.getMapper(PrescriptionMapper.class);
            String page = prescriptionQuery.getPage();
            //分页查询
            if(page != null && !"".equals(page)){
                PageHelper.startPage(Integer.valueOf(page),5);
            }else{
                PageHelper.startPage(1,5);
            }
            System.out.println(prescriptionQuery);
            //紧跟着第一个查询
            List<Prescription> plist = prescriptionMapper.getPrescriptionList(prescriptionQuery);
            //创建分页对象并封装集合数据
            PageInfo pageInfo = new PageInfo(plist);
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
    public boolean changeStatus(String psid) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            PrescriptionMapper prescriptionMapper = sqlSession.getMapper(PrescriptionMapper.class);
            prescriptionMapper.changeStatus(psid);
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
