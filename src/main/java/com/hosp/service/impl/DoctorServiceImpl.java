package com.hosp.service.impl;


import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hosp.mapper.DoctorMapper;
import com.hosp.pojo.DoctorQuery;
import com.hosp.pojo.DoctorSchedule;
import com.hosp.pojo.Doctors;
import com.hosp.service.DoctorService;
import com.hosp.util.MybatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.sql.SQLException;
import java.util.List;

public class DoctorServiceImpl implements DoctorService {

    @Override
    public Doctors login(String username, String password) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            DoctorMapper doctorMapper = sqlSession.getMapper(DoctorMapper.class);
            return doctorMapper.login(username,password);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

    @Override
    public boolean addDoctor(String cid, String num) {

        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            //获取科室id,job_number,自动生成密码123456
            //查询job_number的最大值
            DoctorMapper doctorMapper = sqlSession.getMapper(DoctorMapper.class);
            String jobNumber = doctorMapper.getJobNumberMax();
            int jobNum = Integer.parseInt(jobNumber);
            for (int i = 0; i < Integer.parseInt(num); i++) {
                doctorMapper.addDoctor(cid,++jobNum);
            }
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
    public PageInfo getDoctorListPage(DoctorQuery doctorQuery) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            DoctorMapper doctorMapper = sqlSession.getMapper(DoctorMapper.class);
            String page = doctorQuery.getPage();
            //分页查询
            if(page != null && !"".equals(page)){
                PageHelper.startPage(Integer.valueOf(page),5);
            }else{
                PageHelper.startPage(1,5);
            }
            System.out.println(doctorQuery);
            //紧跟着第一个查询
            List<Doctors> dlist = doctorMapper.getDoctorList(doctorQuery);
            //创建分页对象并封装集合数据
            PageInfo pageInfo = new PageInfo(dlist);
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
            //获取科室id,job_number,自动生成密码123456
            //查询job_number的最大值
            DoctorMapper doctorMapper = sqlSession.getMapper(DoctorMapper.class);
            doctorMapper.deleteById(id);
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
    public boolean updateDoctorByJobNum(Doctors doctor) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            DoctorMapper doctorMapper = sqlSession.getMapper(DoctorMapper.class);
            doctorMapper.updateDoctorByJobNum(doctor);
            System.out.println("修改成功");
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
    public Doctors getDoctorByJobNum(String jobNumber) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            DoctorMapper doctorsMapper = sqlSession.getMapper(DoctorMapper.class);
            return doctorsMapper.getDoctorByJobNum(jobNumber);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

    @Override
    public boolean verifyOldPwd(String jobNum, String mpass) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            DoctorMapper doctorMapper = sqlSession.getMapper(DoctorMapper.class);
            int count = doctorMapper.findOldPwd(jobNum,mpass);
            System.out.println(count);
            if(count > 0){
                return true;
            }else{
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }

    @Override
    public boolean updatePwd(String jobNum, String newpass) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            DoctorMapper doctorMapper = sqlSession.getMapper(DoctorMapper.class);
            doctorMapper.updatePwd(jobNum,newpass);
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
    public List<DoctorSchedule> getDoctorScheduleByTime(String time, String did,String date) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            DoctorMapper doctorsMapper = sqlSession.getMapper(DoctorMapper.class);
            return doctorsMapper.getDoctorSchedule(time,did,date);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }

    @Override
    public List<Doctors> getDoctorsByDid(String Did) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            DoctorMapper doctorsMapper = sqlSession.getMapper(DoctorMapper.class);
            return doctorsMapper.getDoctorByDepart(Did);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

    @Override
    public String getdid(String dname) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            DoctorMapper doctorsMapper = sqlSession.getMapper(DoctorMapper.class);
            return doctorsMapper.getdid(dname);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

    public List<Doctors> getDoctorListByDid(String did) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            DoctorMapper doctorsMapper = sqlSession.getMapper(DoctorMapper.class);
            return doctorsMapper.getDoctorListByDid(did);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }

    @Override
    public List<Doctors> getDoctorsAll() {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            DoctorMapper doctorsMapper = sqlSession.getMapper(DoctorMapper.class);
            return doctorsMapper.getDoctorsAll();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }

}
