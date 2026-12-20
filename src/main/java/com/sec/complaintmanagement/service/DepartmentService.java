/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sec.complaintmanagement.service;

/**
 *
 * @author DELL
 */

import com.sec.complaintmanagement.dao.DepartmentDAO;
import java.util.List;

public class DepartmentService {

    private final DepartmentDAO departmentDAO = new DepartmentDAO();

    public boolean addDepartment(String name, String description) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        return departmentDAO.addDepartment(
                name.trim(), description);
    }

    public List<String> getAllDepartments() {
        return departmentDAO.getAllDepartments();
    }

    public boolean updateDepartment(
            int id, String name, String description) {

        if (id <= 0 || name == null || name.trim().isEmpty()) {
            return false;
        }

        return departmentDAO.updateDepartment(
                id, name.trim(), description);
    }

    public boolean deleteDepartment(int id) {
        if (id <= 0) {
            return false;
        }

        return departmentDAO.deleteDepartment(id);
    }
}

