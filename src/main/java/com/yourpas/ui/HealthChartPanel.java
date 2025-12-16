package com.yourpas.ui;

import com.yourpas.model.Course;

import javax.swing.*;
import java.awt.*;

public class HealthChartPanel extends JPanel {

    private final Course course;

    public HealthChartPanel(Course course) {
        this.course = course;
        setPreferredSize(new Dimension(350, 350));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Values
        double attendance = course.getAttendancePercentage() * 0.05;
        double quiz = course.getQuizAverage() * 0.20;
        double assignment = course.getAssignmentAverage() * 0.10;
        double mid = course.getMidPercentage() * 0.25;
        double consistency = course.getConsistencyPercentage() * 0.40;

        double total = attendance + quiz + assignment + mid + consistency;

        // Convert to angles
        int attendanceAngle = (int) Math.round(attendance / total * 360);
        int quizAngle = (int) Math.round(quiz / total * 360);
        int assignmentAngle = (int) Math.round(assignment / total * 360);
        int midAngle = (int) Math.round(mid / total * 360);
        int consistencyAngle =
                360 - (attendanceAngle + quizAngle + assignmentAngle + midAngle);

        int startAngle = 0;

        // Draw pie
        g2.setColor(new Color(76, 175, 80)); // Green
        g2.fillArc(50, 50, 250, 250, startAngle, attendanceAngle);
        startAngle += attendanceAngle;

        g2.setColor(new Color(33, 150, 243)); // Blue
        g2.fillArc(50, 50, 250, 250, startAngle, quizAngle);
        startAngle += quizAngle;

        g2.setColor(new Color(255, 193, 7)); // Yellow
        g2.fillArc(50, 50, 250, 250, startAngle, assignmentAngle);
        startAngle += assignmentAngle;

        g2.setColor(new Color(244, 67, 54)); // Red
        g2.fillArc(50, 50, 250, 250, startAngle, midAngle);
        startAngle += midAngle;

        g2.setColor(new Color(156, 39, 176)); // Purple
        g2.fillArc(50, 50, 250, 250, startAngle, consistencyAngle);

        // Donut hole
        g2.setColor(getBackground());
        g2.fillOval(120, 120, 110, 110);

        // Center text
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString("Health", 145, 165);
    }
}
