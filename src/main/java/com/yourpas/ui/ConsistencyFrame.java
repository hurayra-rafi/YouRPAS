package com.yourpas.ui;

import com.yourpas.model.Course;
import com.yourpas.util.FileUtil;
import com.yourpas.util.SessionData;

import javax.swing.*;
import java.awt.*;

public class ConsistencyFrame extends JFrame {

    private JTextField consistencyField;

    public ConsistencyFrame() {

        setTitle("YouRPAS - Consistency");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ---------- HEADER ----------
        JLabel header = new JLabel("YouRPAS – Consistency", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(header, BorderLayout.NORTH);

        // ---------- CENTER ----------
        JPanel center = new JPanel(new GridLayout(2, 2, 10, 10));
        center.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        center.add(new JLabel("Syllabus Coverage (%)"));
        consistencyField = new JTextField();
        center.add(consistencyField);

        add(center, BorderLayout.CENTER);

        // ---------- BOTTOM ----------
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JButton previous = new JButton("Previous");
        JButton next = new JButton("Next");

        bottom.add(previous);
        bottom.add(next);

        add(bottom, BorderLayout.SOUTH);

        // ---------- ACTIONS ----------

        previous.addActionListener(e -> {
            dispose();
            new MidFrame();
        });

        next.addActionListener(e -> {

            String input = consistencyField.getText().trim();

            if (input.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter consistency percentage",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            int consistency;

            try {
                consistency = Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Consistency must be a number (0–100)",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            if (consistency < 0 || consistency > 100) {
                JOptionPane.showMessageDialog(
                        this,
                        "Consistency must be between 0 and 100",
                        "Invalid Range",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // ✅ SAVE TO COURSE
            Course course = SessionData.currentCourse;
            course.setConsistencyPercentage(consistency);

            // ✅ SAVE UPDATED COURSE TO FILE
            FileUtil.saveCourse(course);

            // ✅ GO TO HEALTH ANALYTICS
            dispose();
            new HealthFrame();
        });

        setVisible(true);
    }
}
