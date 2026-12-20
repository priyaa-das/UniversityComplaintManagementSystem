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
import java.sql.*;
import java.util.*;

public class ComplaintDAO {

    public boolean addComplaint(int studentId, String title,
            String description, Integer categoryId, Integer departmentId,
            String predictedCategory, double confidence, String priority) {

        String sql = "INSERT INTO complaints "
                + "(student_id, complaint_title, complaint_description, "
                + "category_id, department_id, ml_predicted_category, "
                + "ml_confidence, priority) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setString(2, title);
            ps.setString(3, description);

            if (categoryId == null) {
                ps.setNull(4, Types.INTEGER);
            } else {
                ps.setInt(4, categoryId);
            }

            if (departmentId == null) {
                ps.setNull(5, Types.INTEGER);
            } else {
                ps.setInt(5, departmentId);
            }

            ps.setString(6, predictedCategory);
            ps.setDouble(7, confidence);
            ps.setString(8, priority);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Add Complaint Error: " + e.getMessage());
            return false;
        }
    }

    public List<String[]> getAllComplaints() {

        List<String[]> complaints = new ArrayList<>();

        String sql = "SELECT complaint_id, student_id, complaint_title, "
                + "category_id, department_id, priority, status, created_at "
                + "FROM complaints ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                complaints.add(new String[]{
                    String.valueOf(rs.getInt("complaint_id")),
                    String.valueOf(rs.getInt("student_id")),
                    rs.getString("complaint_title"),
                    String.valueOf(rs.getObject("category_id")),
                    String.valueOf(rs.getObject("department_id")),
                    rs.getString("priority"),
                    rs.getString("status"),
                    String.valueOf(rs.getTimestamp("created_at"))
                });
            }

        } catch (SQLException e) {
            System.out.println("Get Complaints Error: " + e.getMessage());
        }

        return complaints;
    }

    public List<String[]> getComplaintsByStudent(int studentId) {

        List<String[]> complaints = new ArrayList<>();

        String sql = "SELECT complaint_id, complaint_title, priority, "
                + "status, created_at FROM complaints "
                + "WHERE student_id=? ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    complaints.add(new String[]{
                        String.valueOf(rs.getInt("complaint_id")),
                        rs.getString("complaint_title"),
                        rs.getString("priority"),
                        rs.getString("status"),
                        String.valueOf(rs.getTimestamp("created_at"))
                    });
                }
            }

        } catch (SQLException e) {
            System.out.println("Get Student Complaints Error: "
                    + e.getMessage());
        }

        return complaints;
    }

    public boolean updatePriority(int complaintId, String priority) {

        String sql = "UPDATE complaints SET priority=? WHERE complaint_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, priority);
            ps.setInt(2, complaintId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Update Priority Error: " + e.getMessage());
            return false;
        }
    }

    public boolean updateStatus(int complaintId, String newStatus,
            int adminId, String remarks) {

        String selectSql = "SELECT status FROM complaints WHERE complaint_id=?";
        String updateSql = "UPDATE complaints SET status=? WHERE complaint_id=?";
        String historySql = "INSERT INTO complaint_status_history "
                + "(complaint_id, old_status, new_status, "
                + "changed_by_admin_id, remarks) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                String oldStatus;

                try (PreparedStatement ps = con.prepareStatement(selectSql)) {
                    ps.setInt(1, complaintId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            con.rollback();
                            return false;
                        }
                        oldStatus = rs.getString("status");
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(updateSql)) {
                    ps.setString(1, newStatus);
                    ps.setInt(2, complaintId);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = con.prepareStatement(historySql)) {
                    ps.setInt(1, complaintId);
                    ps.setString(2, oldStatus);
                    ps.setString(3, newStatus);
                    ps.setInt(4, adminId);
                    ps.setString(5, remarks);
                    ps.executeUpdate();
                }

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Update Status Error: " + e.getMessage());
            return false;
        }
    }
}

