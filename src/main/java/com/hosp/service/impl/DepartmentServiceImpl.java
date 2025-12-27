package com.hosp.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hosp.mapper.DepartmentMapper;
import com.hosp.pojo.Departments;
import com.hosp.pojo.ProfessionalTitles;
import com.hosp.service.DepartmentService;
import com.hosp.util.MybatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.Collections;
import java.util.List;

public class DepartmentServiceImpl implements DepartmentService {

    @Override
    public PageInfo getDepartmentListPage(String page, int pid) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            DepartmentMapper departmentMapper = sqlSession.getMapper(DepartmentMapper.class);
            //使用分页插件进行查询
            //pagenum,用户请求的当前页pageSize
            if(page != null && !"".equals(page)){
                PageHelper.startPage(Integer.valueOf(page),5);
            }else{
                PageHelper.startPage(1,5);
            }
            //紧跟着分页代码后的第一个查询默认分页
            List<Departments> departList = departmentMapper.getDepartList(pid);
            //循环遍历科室集合，添加是否有下级科室的属性
            for(Departments depart:departList){
                Integer departmentId = depart.getDepartmentId();//获取id
                //根据id查询是否有下一级
                int count = departmentMapper.getChildCount(departmentId);
                if(count > 0){
                    depart.setHasChild(true);
                }else{
                    depart.setHasChild(false);
                }

            }
            PageInfo pageInfo = new PageInfo(departList);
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
    public List<Departments> getDepartListAll(String pid) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            DepartmentMapper departmentMapper = sqlSession.getMapper(DepartmentMapper.class);
            return departmentMapper.getDepartList(Integer.valueOf(pid));
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;

    }
    //添加科室信息
    @Override
    public boolean addDepartment(Departments department) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            DepartmentMapper departmentMapper = sqlSession.getMapper(DepartmentMapper.class);
            departmentMapper.addDepartment(department);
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
    //根据主键id返回
    @Override
    public Departments getDepartmentById(String did) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            DepartmentMapper departmentMapper = sqlSession.getMapper(DepartmentMapper.class);
            return departmentMapper.getDepartById(Integer.valueOf(did));
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }
    @Override
    public boolean updateDepartment(Departments department) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            DepartmentMapper departmentMapper = sqlSession.getMapper(DepartmentMapper.class);
            departmentMapper.updateDepartment(department);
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
    public boolean deleteById(String id){
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            DepartmentMapper departmentMapper = sqlSession.getMapper(DepartmentMapper.class);
            departmentMapper.deleteById(Integer.valueOf(id));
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
    public List<Departments> getDepartListLevel(Integer level) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {

            DepartmentMapper departmentMapper = sqlSession.getMapper(DepartmentMapper.class);
            return departmentMapper.getDepartListLevel(level);
        } catch (Exception e) {
            e.printStackTrace();
            sqlSession.rollback();//事务回滚
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return Collections.emptyList();
    }

    @Override
    public boolean addTitle(ProfessionalTitles titles) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            DepartmentMapper departmentMapper = sqlSession.getMapper(DepartmentMapper.class);
            departmentMapper.addTitle(titles);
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
    public boolean deletetitleById(String id) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            DepartmentMapper departmentMapper = sqlSession.getMapper(DepartmentMapper.class);
            departmentMapper.deleteTitleById(Integer.valueOf(id));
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
    public PageInfo getTitleListPage(String page, int i) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            DepartmentMapper departmentMapper = sqlSession.getMapper(DepartmentMapper.class);
            //使用分页插件进行查询
            //pagenum,用户请求的当前页pageSize
            if(page != null && !"".equals(page)){
                PageHelper.startPage(Integer.valueOf(page),5);
            }else{
                PageHelper.startPage(1,5);
            }
            //紧跟着分页代码后的第一个查询默认分页
            List<ProfessionalTitles> titlesList = departmentMapper.getTitleList();
            PageInfo pageInfo = new PageInfo(titlesList);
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
    public List<Departments> getdepartmentList(int i) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            DepartmentMapper departmentMapper = sqlSession.getMapper(DepartmentMapper.class);
            List<Departments> departList = departmentMapper.getDepartList(i);
            //循环遍历科室集合，添加是否有下级科室的属性
            for(Departments depart:departList){
                Integer departmentId = depart.getDepartmentId();//获取id
                //根据id查询是否有下一级
                int count = departmentMapper.getChildCount(departmentId);
                if(count > 0){
                    depart.setHasChild(true);
                }else{
                    depart.setHasChild(false);
                }

            }
            return departmentMapper.getDepartList(i);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }


    @Override
    public String getcid(String cname) {
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            DepartmentMapper departmentMapper = sqlSession.getMapper(DepartmentMapper.class);
            System.out.println(departmentMapper.getdid(cname));
            return departmentMapper.getdid(cname);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

    @Override
    public ProfessionalTitles getTitleById(String id) {
        return null;
    }

    @Override
    public String getDepartNameById(String did) {
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        try {
            DepartmentMapper departmentMapper = sqlSession.getMapper(DepartmentMapper.class);
            return departmentMapper.getDepartNameById(did);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            MybatisUtil.closeSqlSession();
        }
    }
}
