/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sec.complaintmanagement.dao;

/**
 *
 * @author DELL
 */
import com.sec.complaintmanagement.database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO {

    // Add new department
    public boolean addDepartment(String departmentName, String description) {

        String sql = "INSERT INTO departments (department_name, description) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, departmentName);
            ps.setString(2, description);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Add Department Error: " + e.getMessage());
            return false;
        }
    }

    // Get all departments
    public List<String> getAllDepartments() {

        List<String> departments = new ArrayList<>();

        String sql = "SELECT department_name FROM departments ORDER BY department_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                departments.add(rs.getString("department_name"));
            }

        } catch (SQLException e) {
            System.out.println("Get Departments Error: " + e.getMessage());
        }

        return departments;
    }

    // Update department
    public boolean updateDepartment(int departmentId, String departmentName, String description) {

        String sql = "UPDATE departments SET department_name = ?, description = ? WHERE department_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, departmentName);
            ps.setString(2, description);
            ps.setInt(3, departmentId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Update Department Error: " + e.getMessage());
            return false;
        }
    }

    // Delete department
    public boolean deleteDepartment(int departmentId) {

        String sql = "DELETE FROM departments WHERE department_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, departmentId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Delete Department Error: " + e.getMessage());
            return false;
        }
    }
}
