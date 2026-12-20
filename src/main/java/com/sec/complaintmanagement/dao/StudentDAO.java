/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.sec.complaintmanagement.dao;
import com.sec.complaintmanagement.database.DBConnection;
import com.sec.complaintmanagement.security.PasswordUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public boolean addStudent(String studentNumber, String name,
            String email, String password, int departmentId) {

        String sql = "INSERT INTO students "
                + "(student_id_number, name, email, password, department_id) "
                + "VALUES (?, ?, ?, ?, ?)";

        String hashedPassword = PasswordUtil.hashPassword(password);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, studentNumber);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, hashedPassword);
            ps.setInt(5, departmentId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<String[]> getAllStudents() {

        List<String[]> students = new ArrayList<>();

        String sql = "SELECT student_id, student_id_number, "
                + "name, email FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String[] student = {
                    String.valueOf(rs.getInt("student_id")),
                    rs.getString("student_id_number"),
                    rs.getString("name"),
                    rs.getString("email")
                };

                students.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }

    public boolean updateStudent(int id, String studentNumber,
            String name, String email, int departmentId) {

        String sql = "UPDATE students SET student_id_number = ?, "
                + "name = ?, email = ?, department_id = ? "
                + "WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, studentNumber);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setInt(4, departmentId);
            ps.setInt(5, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean login(String email, String password) {

        String sql = "SELECT password FROM students WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String hashedPassword = rs.getString("password");

                    return PasswordUtil.checkPassword(
                            password, hashedPassword);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
