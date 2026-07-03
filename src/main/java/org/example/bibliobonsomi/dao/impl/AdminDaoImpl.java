package org.example.bibliobonsomi.dao.impl;

import org.example.bibliobonsomi.dao.AdminDao;
import org.example.bibliobonsomi.model.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AdminDaoImpl implements AdminDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public Admin findByCredentials(String id, String password) {
        List<Admin> admins = jdbcTemplate.query(
                "SELECT id, password FROM admin WHERE id = ? AND password = ?",
                (rs, rowNum) -> new Admin(rs.getString("id"), rs.getString("password")),
                id, password
        );
        return admins.isEmpty() ? null : admins.get(0);
    }
}
