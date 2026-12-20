/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sec.complaintmanagement.service;

/**
 *
 * @author DELL
 */

import com.sec.complaintmanagement.dao.StudentDAO;
import java.util.List;

public class StudentService {

    private final StudentDAO studentDAO = new StudentDAO();

    public boolean addStudent(String studentNumber, String name,
            String email, String password, int departmentId) {

        if (studentNumber == null || studentNumber.trim().isEmpty()
                || name == null || name.trim().isEmpty()
                || email == null || !email.contains("@")
                || password == null || password.length() < 6
                || departmentId <= 0) {
            return false;
        }

        return studentDAO.addStudent(
                studentNumber.trim(),
                name.trim(),
                email.trim(),
                password,
                departmentId
        );
    }

    public List<String[]> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    public boolean updateStudent(int id, String studentNumber,
            String name, String email, int departmentId) {

        if (id <= 0 || studentNumber == null
                || studentNumber.trim().isEmpty()
                || name == null || name.trim().isEmpty()
                || email == null || !email.contains("@")
                || departmentId <= 0) {
            return false;
        }

        return studentDAO.updateStudent(
                id, studentNumber.trim(), name.trim(),
                email.trim(), departmentId
        );
    }

    public boolean deleteStudent(int id) {
        return id > 0 && studentDAO.deleteStudent(id);
    }

    public boolean login(String email, String password) {
        if (email == null || password == null) {
            return false;
        }

        return studentDAO.login(email.trim(), password);
    }
}

