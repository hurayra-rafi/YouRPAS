package com.yourpas.ui;

import com.yourpas.model.Course;
import com.yourpas.util.FileUtil;
import com.yourpas.util.SessionData;

import javax.swing.*;
import java.awt.*;

public class AddCourseFrame extends JFrame {

    private JTextField courseCodeField;
    private JTextField courseTitleField;
    private JTextField sectionField;

    public AddCourseFrame() {

        setTitle("YouRPAS - Add Course");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ---------- HEADER ----------
        JLabel header = new JLabel("YouRPAS – Add Course", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 26));
        header.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(header, BorderLayout.NORTH);

        // ---------- CENTER FORM ----------
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 80, 30, 80));

        formPanel.add(new JLabel("Course Code:"));
        courseCodeField = new JTextField();
        formPanel.add(courseCodeField);

        formPanel.add(new JLabel("Course Title:"));
        courseTitleField = new JTextField();
        formPanel.add(courseTitleField);

        formPanel.add(new JLabel("Section:"));
        sectionField = new JTextField();
        formPanel.add(sectionField);

        add(formPanel, BorderLayout.CENTER);

        // ---------- NAVIGATION ----------
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));

        JButton previousBtn = new JButton("Previous");
        JButton nextBtn = new JButton("Next");

        navPanel.add(previousBtn);
        navPanel.add(nextBtn);

        add(navPanel, BorderLayout.SOUTH);

        // ---------- BUTTON ACTIONS ----------

        previousBtn.addActionListener(e -> {
            dispose();
            new HomeFrame(); // your home page
        });

        nextBtn.addActionListener(e -> saveAndProceed());

        setVisible(true);
    }

    // ---------- LOGIC ----------
    private void saveAndProceed() {

        String code = courseCodeField.getText().trim();
        String title = courseTitleField.getText().trim();
        String section = sectionField.getText().trim();

        if (code.isEmpty() || title.isEmpty() || section.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "All fields are required",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        // Create course object
        Course course = new Course(code, title, section);

        // Save in session (VERY IMPORTANT)
        SessionData.currentCourse = course;

        // Save permanently to file
        FileUtil.saveCourse(course);

        JOptionPane.showMessageDialog(
                this,
                "Course saved successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );

        // Move to Attendance page
        dispose();
        new AttendanceFrame(); // next page
    }
}
