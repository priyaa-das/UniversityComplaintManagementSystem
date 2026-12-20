/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sec.complaintmanagement.dao;

/**
 *
 * @author DELL
 */
public class DAOTest {   
    public static void main(String[] args) {

        DepartmentDAO departmentDAO = new DepartmentDAO();

        // Add Department
        boolean added = departmentDAO.addDepartment(
                "Computer Science and Engineering",
                "CSE Department"
        );

        System.out.println("Department Added: " + added);

        // View Departments
        System.out.println("\nAll Departments:");

        for (String department : departmentDAO.getAllDepartments()) {
            System.out.println(department);
        }
    }
}
