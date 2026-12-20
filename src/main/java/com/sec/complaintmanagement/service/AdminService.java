/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sec.complaintmanagement.service;

/**
 *
 * @author DELL
 */

import com.sec.complaintmanagement.dao.AdminDAO;

public class AdminService {

    private final AdminDAO adminDAO = new AdminDAO();

    public boolean addAdmin(String name, String email, String password) {

        if (name == null || name.trim().isEmpty()
                || email == null || !email.contains("@")
                || password == null || password.length() < 6) {
            return false;
        }

        return adminDAO.addAdmin(
                name.trim(), email.trim(), password);
    }

    public boolean login(String email, String password) {

        if (email == null || password == null) {
            return false;
        }

        return adminDAO.login(email.trim(), password);
    }
}
