/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sec.complaintmanagement.service;

/**
 *
 * @author DELL
 */
import com.sec.complaintmanagement.ComplaintMLService;
import com.sec.complaintmanagement.dao.ComplaintDAO;
import com.sec.complaintmanagement.dao.ComplaintDuplicateDAO;
import com.sec.complaintmanagement.dao.ComplaintStatusHistoryDAO;
import java.util.List;

public class ComplaintService {

    private final ComplaintDAO complaintDAO = new ComplaintDAO();

    private final ComplaintDuplicateDAO duplicateDAO =
            new ComplaintDuplicateDAO();

    private final ComplaintStatusHistoryDAO historyDAO =
            new ComplaintStatusHistoryDAO();

    // Submit complaint with automatic ML classification
    public boolean submitComplaintWithML(
            int studentId,
            String title,
            String description,
            Integer categoryId,
            Integer departmentId,
            String priority) {

        if (studentId <= 0
                || title == null || title.trim().isEmpty()
                || description == null || description.trim().isEmpty()
                || !isValidPriority(priority)) {
            return false;
        }

        try {
            // Send complaint to Python ML API
            String predictedCategory =
                    ComplaintMLService.classifyComplaint(description);

            // Confidence is unavailable in the current Python API.
            double confidence = 0.0;

            // Save complaint with predicted category
            return complaintDAO.addComplaint(
                    studentId,
                    title.trim(),
                    description.trim(),
                    categoryId,
                    departmentId,
                    predictedCategory,
                    confidence,
                    priority
            );

        } catch (Exception e) {
            System.out.println("ML Classification Failed!");
            e.printStackTrace();
            return false;
        }
    }

    // Existing manual submission method
    public boolean submitComplaint(
            int studentId,
            String title,
            String description,
            Integer categoryId,
            Integer departmentId,
            String predictedCategory,
            double confidence,
            String priority) {

        if (studentId <= 0
                || title == null || title.trim().isEmpty()
                || description == null || description.trim().isEmpty()
                || confidence < 0 || confidence > 1
                || !isValidPriority(priority)) {
            return false;
        }

        return complaintDAO.addComplaint(
                studentId,
                title.trim(),
                description.trim(),
                categoryId,
                departmentId,
                predictedCategory,
                confidence,
                priority
        );
    }

    public List<String[]> getAllComplaints() {
        return complaintDAO.getAllComplaints();
    }

    public List<String[]> getStudentComplaints(int studentId) {
        if (studentId <= 0) {
            return List.of();
        }

        return complaintDAO.getComplaintsByStudent(studentId);
    }

    public boolean updatePriority(int complaintId, String priority) {
        if (complaintId <= 0 || !isValidPriority(priority)) {
            return false;
        }

        return complaintDAO.updatePriority(complaintId, priority);
    }

    public boolean updateStatus(
            int complaintId,
            String status,
            int adminId,
            String remarks) {

        if (complaintId <= 0 || adminId <= 0
                || !isValidStatus(status)) {
            return false;
        }

        return complaintDAO.updateStatus(
                complaintId, status, adminId, remarks);
    }

    public boolean addDuplicate(
            int complaintId,
            int duplicateComplaintId,
            double similarity) {

        if (complaintId <= 0
                || duplicateComplaintId <= 0
                || complaintId == duplicateComplaintId
                || similarity < 0 || similarity > 1) {
            return false;
        }

        return duplicateDAO.addDuplicate(
                complaintId, duplicateComplaintId, similarity);
    }

    public List<String[]> getDuplicates(int complaintId) {
        if (complaintId <= 0) {
            return List.of();
        }

        return duplicateDAO.getDuplicates(complaintId);
    }

    public List<String[]> getStatusHistory(int complaintId) {
        if (complaintId <= 0) {
            return List.of();
        }

        return historyDAO.getHistoryByComplaint(complaintId);
    }

    private boolean isValidPriority(String priority) {
        return priority != null
                && List.of("Low", "Medium", "High", "Critical")
                        .contains(priority);
    }

    private boolean isValidStatus(String status) {
        return status != null
                && List.of(
                        "Pending",
                        "In Progress",
                        "Resolved",
                        "Rejected",
                        "Reopened")
                        .contains(status);
    }
}
