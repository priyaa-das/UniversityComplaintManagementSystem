package com.sec.complaintmanagement;

import javax.swing.*;
import java.awt.*;

public class UniversityComplaintManagementSystem {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame(
                    "Intelligent University Complaint Analysis and Management System"
            );

            frame.setSize(700, 450);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout());

            JLabel title = new JLabel(
                    "University Complaint Management System",
                    SwingConstants.CENTER
            );

            title.setFont(new Font("Arial", Font.BOLD, 22));
            title.setForeground(new Color(30, 70, 120));

            JLabel subtitle = new JLabel(
                    "Select your login type",
                    SwingConstants.CENTER
            );

            subtitle.setFont(new Font("Arial", Font.PLAIN, 16));

            JButton studentButton = new JButton("Student Login");
            JButton adminButton = new JButton("Admin Login");

            studentButton.setFont(new Font("Arial", Font.BOLD, 16));
            adminButton.setFont(new Font("Arial", Font.BOLD, 16));

            JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));
            topPanel.setBorder(BorderFactory.createEmptyBorder(60, 20, 20, 20));

            topPanel.add(title);
            topPanel.add(subtitle);

            JPanel buttonPanel = new JPanel();
            buttonPanel.add(studentButton);
            buttonPanel.add(adminButton);

            frame.add(topPanel, BorderLayout.NORTH);
            frame.add(buttonPanel, BorderLayout.CENTER);

            frame.setVisible(true);
        });
    }
}