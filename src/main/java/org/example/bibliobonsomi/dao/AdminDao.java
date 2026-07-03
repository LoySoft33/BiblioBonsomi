package org.example.bibliobonsomi.dao;

import org.example.bibliobonsomi.model.Admin;

public interface AdminDao {
    Admin findByCredentials(String id, String password);
}
