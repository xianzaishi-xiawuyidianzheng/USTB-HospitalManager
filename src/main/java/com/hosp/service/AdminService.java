package com.hosp.service;

import com.hosp.pojo.Admins;

public interface AdminService {

    public Admins login(String username, String password);
}
