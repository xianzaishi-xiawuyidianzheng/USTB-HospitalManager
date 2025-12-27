package com.hosp.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hosp.mapper.AppointmentMapper;
import com.hosp.mapper.PatientMapper;
import com.hosp.mapper.ScheduleMapper;
import com.hosp.pojo.*;
import com.hosp.service.PatientService;
import com.hosp.util.MybatisUtil;
import com.hosp.util.SendSmsUtil;
import org.apache.ibatis.session.SqlSession;

import java.sql.SQLException;
import java.sql.SQLOutput;
import java.util.List;

/**
 * @author Chandery
 * @version 1.0
 * @description: 患者业务层的实现
 * @date 2024/7/16 15:28
 */
public class PatientServiceIml implements PatientService {
    @Override
    public Patients getPatientByIdc(String idcard) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            PatientMapper mapper = sqlSession.getMapper(PatientMapper.class);
            Patients pati = mapper.findPatientByIdc(idcard);
            return pati;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

    @Override
    public Patients getPatientByphone(String phone) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            PatientMapper mapper = sqlSession.getMapper(PatientMapper.class);
            Patients p = mapper.findPatientByphone(phone);
            return p;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

    @Override
    public Integer addPatient(Patients patient) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();

        try {
            PatientMapper mapper = sqlSession.getMapper(PatientMapper.class);
            Integer i = mapper.insertPatient(patient);
            if(i>0){
                sqlSession.commit();
            }
            return i;
        } catch (Exception e) {
            sqlSession.rollback();
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

    @Override
    public Patients FindPatient(String idcard, String pwd) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            PatientMapper mapper = sqlSession.getMapper(PatientMapper.class);
            Patients p = mapper.findPatientByIP(idcard, pwd);
            return p;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

    @Override
    public Integer submitAppointment(Appointments app, String did) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            if(app.getDoctorId() == -1){
                System.out.println("不指定医生");
                ScheduleMapper Smapper = sqlSession.getMapper(ScheduleMapper.class);
                List<DoctorSchedule> aNull = Smapper.getSchByDidDocDate(did, "null", app.getAppointmentDate(), app.getAppointmentTime());
                for (DoctorSchedule ds : aNull) {
                    System.out.println("找到医生");
                    System.out.println(ds);
                    System.out.println("id="+ds.getScheduleId());
                    System.out.println("doc="+ds.getDoctorId());
                    if(Integer.valueOf(ds.getVisitCount()) != 0){
                        app.setDoctorId(ds.getDoctorId());
                        System.out.println("指定为医生"+app.getDoctorId());
                        break;
                    }
                }
            }

            System.out.println("#Chandery Manual Debug: successfully get appinfo");
            System.out.println("patientid="+app.getPatientId());
            System.out.println("doctorid="+app.getDoctorId());
            System.out.println("date="+app.getAppointmentDate());
            System.out.println("time="+app.getAppointmentTime());


            AppointmentMapper mapper = sqlSession.getMapper(AppointmentMapper.class);
            Integer row = mapper.insertapp(app);
            if(row>0){
                sqlSession.commit();
            }
            return row;

        } catch (Exception e) {
            sqlSession.rollback();
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return 0;
    }

    @Override
    public Patients findPatientByphone(String phone) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            PatientMapper mapper = sqlSession.getMapper(PatientMapper.class);
            Patients p = mapper.findPatientByphone(phone);
            return p;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

    @Override
    public Patients login(String phone, String password) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            PatientMapper patientMapper = sqlSession.getMapper(PatientMapper.class);
            return patientMapper.login(phone,password);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

    @Override
    public Patients getPatientByIdCard(String idCardNumber) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            PatientMapper patientMapper = sqlSession.getMapper(PatientMapper.class);
            return patientMapper.getPatientByIdCard(idCardNumber);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

    @Override
    public boolean updateAvatar(Patients patient) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            PatientMapper patientMapper = sqlSession.getMapper(PatientMapper.class);
            patientMapper.updateAvatar(patient);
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
    public List<Hospitalization> getHospitalizationById(String pid) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            PatientMapper patientMapper = sqlSession.getMapper(PatientMapper.class);
            List<Hospitalization> hospitalizationList = patientMapper.getHospitalizationListById(Integer.valueOf(pid));
            return hospitalizationList;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

    @Override
    public List<Appointments> getAppointmentListById(int pid) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();//获取sqlSession对象
            PatientMapper patientMapper = sqlSession.getMapper(PatientMapper.class);
            List<Appointments> appointmentsList = patientMapper.getAppointmentListById(pid);
            System.out.println("appointmentsList="+appointmentsList);
            return appointmentsList;

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

    @Override
    public PageInfo getPrescriptions(String page, int pid) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            PatientMapper patientMapper = sqlSession.getMapper(PatientMapper.class);
            //使用分页插件进行查询
            //pagenum,用户请求的当前页pageSize
            if(page != null && !"".equals(page)){
                PageHelper.startPage(Integer.valueOf(page),3);
            }else{
                PageHelper.startPage(1,100);
            }
            //紧跟着分页代码后的第一个查询默认分页
            List<Prescription> prescriptionList = patientMapper.getPrescriptions(pid);
            PageInfo pageInfo = new PageInfo(prescriptionList);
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
    public boolean payFor(String ppid,String cost) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            PatientMapper patientMapper = sqlSession.getMapper(PatientMapper.class);
            patientMapper.payFor(ppid,Integer.valueOf(cost));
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

    @Override
    public int getBalance(String ppid) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            PatientMapper patientMapper = sqlSession.getMapper(PatientMapper.class);
            return patientMapper.getPatientById(ppid);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return 0;
    }

    @Override
    public boolean verifyPwd(String pid, String mpass) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            PatientMapper patientMapper = sqlSession.getMapper(PatientMapper.class);
            int count = patientMapper.findOldPwd(pid,mpass);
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
    public boolean updatePwd(String pid, String newpass) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            PatientMapper patientMapper = sqlSession.getMapper(PatientMapper.class);
            patientMapper.updatePwd(pid,newpass);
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
    public boolean updateBalance(String balance,String patientId) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            PatientMapper patientMapper = sqlSession.getMapper(PatientMapper.class);
            patientMapper.updateBalance(balance,patientId);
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
    public boolean sendMessage(String phone, String code) {
        boolean res = false;
        try {
            System.out.println("现在发送");
            res = SendSmsUtil.sendValidSMS(phone, code);
            System.out.println("#Impl out=" + res);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return res;
        }
    }
}
