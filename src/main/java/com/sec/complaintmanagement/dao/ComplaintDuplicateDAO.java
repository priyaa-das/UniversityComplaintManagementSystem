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

public class ComplaintDuplicateDAO {

    public boolean addDuplicate(int complaintId,
            int duplicateComplaintId, double similarityScore) {

        String sql = "INSERT INTO complaint_duplicates "
                + "(complaint_id, duplicate_complaint_id, similarity_score) "
                + "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);
            ps.setInt(2, duplicateComplaintId);
            ps.setDouble(3, similarityScore);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Add Duplicate Error: " + e.getMessage());
            return false;
        }
    }

    public List<String[]> getDuplicates(int complaintId) {

        List<String[]> duplicates = new ArrayList<>();

        String sql = "SELECT duplicate_id, duplicate_complaint_id, "
                + "similarity_score, detected_at "
                + "FROM complaint_duplicates WHERE complaint_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    duplicates.add(new String[]{
                        String.valueOf(rs.getInt("duplicate_id")),
                        String.valueOf(rs.getInt("duplicate_complaint_id")),
                        String.valueOf(rs.getBigDecimal("similarity_score")),
                        String.valueOf(rs.getTimestamp("detected_at"))
                    });
                }
            }

        } catch (SQLException e) {
            System.out.println("Get Duplicates Error: " + e.getMessage());
        }

        return duplicates;
    }
}

