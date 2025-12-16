package com.yourpas.ui;

import com.yourpas.analytics.HealthCalculator;
import com.yourpas.analytics.HealthFeedback;
import com.yourpas.model.Course;
import com.yourpas.util.SessionData;

import javax.swing.*;
import java.awt.*;

public class HealthFrame extends JFrame {

    public HealthFrame() {

        Course course = SessionData.currentCourse;
        double score = HealthCalculator.calculateHealthScore(course);

        setTitle("YouRPAS - Health Analytics");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JLabel header = new JLabel("YouRPAS – Health Analytics", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 26));
        header.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(header, BorderLayout.NORTH);

        // Chart Panel
        HealthChartPanel chartPanel = new HealthChartPanel(course);
        add(chartPanel, BorderLayout.WEST);

        // Info Panel
        JPanel infoPanel = new JPanel(new GridLayout(7, 1, 5, 5));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        infoPanel.add(new JLabel("Attendance: "
                + String.format("%.2f", course.getAttendancePercentage()) + "%"));

        infoPanel.add(new JLabel("Quiz: " + course.getQuizAverage() + "%"));
        infoPanel.add(new JLabel("Assignment: " + course.getAssignmentAverage() + "%"));
        infoPanel.add(new JLabel("Mid: " + course.getMidPercentage() + "%"));
        infoPanel.add(new JLabel("Consistency: "
                + course.getConsistencyPercentage() + "%"));

        JLabel scoreLabel = new JLabel(
                "Overall Health: " + String.format("%.2f", score) + "%",
                JLabel.CENTER
        );
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        infoPanel.add(scoreLabel);

        add(infoPanel, BorderLayout.CENTER);

        // Feedback
        JTextArea feedback = new JTextArea(
                HealthFeedback.getFeedback(score)
        );
        feedback.setWrapStyleWord(true);
        feedback.setLineWrap(true);
        feedback.setEditable(false);
        feedback.setFont(new Font("Arial", Font.BOLD, 14));
        feedback.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        String color = HealthFeedback.getColorTag(score);
        if (color.equals("RED")) feedback.setForeground(Color.RED);
        else if (color.equals("ORANGE")) feedback.setForeground(Color.ORANGE);
        else feedback.setForeground(new Color(0, 128, 0));

        add(feedback, BorderLayout.SOUTH);

        setVisible(true);
    }
}
