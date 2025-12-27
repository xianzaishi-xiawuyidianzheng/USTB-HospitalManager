package com.hosp.service.impl;

import com.hosp.mapper.AdminMapper;
import com.hosp.pojo.Admins;
import com.hosp.service.AdminService;
import com.hosp.util.MybatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.sql.SQLException;

public class AdminServiceImpl implements AdminService {


    @Override
    public Admins login(String username, String password){
        try {
            SqlSession sqlSession = MybatisUtil.getSqlSession();
            AdminMapper adminMapper = sqlSession.getMapper(AdminMapper.class);
            return adminMapper.login(username,password);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            MybatisUtil.closeSqlSession();
        }
        return null;
    }

}
