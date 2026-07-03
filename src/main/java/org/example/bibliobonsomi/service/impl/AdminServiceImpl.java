package org.example.bibliobonsomi.service.impl;

import org.example.bibliobonsomi.dao.AdminDao;
import org.example.bibliobonsomi.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminDao adminDao;

    @Override
    public boolean login(String id, String password) {
        return adminDao.findByCredentials(id, password) != null;
    }
}
