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

public class ComplaintStatusHistoryDAO {

    public List<String[]> getHistoryByComplaint(int complaintId) {

        List<String[]> history = new ArrayList<>();

        String sql = "SELECT history_id, old_status, new_status, "
                + "changed_by_admin_id, remarks, changed_at "
                + "FROM complaint_status_history "
                + "WHERE complaint_id=? ORDER BY changed_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    history.add(new String[]{
                        String.valueOf(rs.getInt("history_id")),
                        rs.getString("old_status"),
                        rs.getString("new_status"),
                        String.valueOf(rs.getObject("changed_by_admin_id")),
                        rs.getString("remarks"),
                        String.valueOf(rs.getTimestamp("changed_at"))
                    });
                }
            }

        } catch (SQLException e) {
            System.out.println("Get Status History Error: " + e.getMessage());
        }

        return history;
    }
}
