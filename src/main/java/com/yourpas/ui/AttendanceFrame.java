package com.yourpas.ui;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class AttendanceFrame extends JFrame {

    public AttendanceFrame() {
        setTitle("Attendance");
        setSize(520, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ---------- HEADER ----------
        JLabel header = new JLabel("Attendance", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(header, BorderLayout.NORTH);

        // ---------- FORM ----------
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 📅 Date Picker (Spinner)
        SpinnerDateModel dateModel =
                new SpinnerDateModel(new Date(), null, null, java.util.Calendar.DAY_OF_MONTH);
        JSpinner dateSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(dateSpinner, "dd-MM-yyyy");
        dateSpinner.setEditor(editor);

        // 🔢 Class Number
        JTextField classNumber = new JTextField(10);

        // 🧑‍🎓 Status
        JComboBox<String> status =
                new JComboBox<>(new String[]{"Present", "Absent"});

        // ---------- Layout ----------
        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new JLabel("Class Date:"), gbc);
        gbc.gridx = 1;
        form.add(dateSpinner, gbc);

        gbc.gridx = 0; gbc.gridy++;
        form.add(new JLabel("Class Number:"), gbc);
        gbc.gridx = 1;
        form.add(classNumber, gbc);

        gbc.gridx = 0; gbc.gridy++;
        form.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1;
        form.add(status, gbc);

        add(form, BorderLayout.CENTER);

        // ---------- NAV ----------
        JPanel nav = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton prev = new JButton("Previous");
        JButton next = new JButton("Next");

        nav.add(prev);
        nav.add(next);
        add(nav, BorderLayout.SOUTH);

        // ---------- NAV ACTIONS ----------
        prev.addActionListener(e -> {
            dispose();
            new AddCourseFrame();
        });

        next.addActionListener(e -> {

            // 🔍 Validation
            if (classNumber.getText().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter class number",
                        "Missing Data",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            try {
                Integer.parseInt(classNumber.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Class number must be numeric",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // ✅ Data captured (model & file later)
            dispose();
            new QuizFrame();
        });

        setVisible(true);
    }
}
