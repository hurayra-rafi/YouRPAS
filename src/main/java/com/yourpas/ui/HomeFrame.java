package com.yourpas.ui;

import javax.swing.*;
import java.awt.*;

public class HomeFrame extends JFrame {

    public HomeFrame() {
        setTitle("YouRPAS - Home");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ---------- HEADER ----------
        JLabel header = new JLabel("YouRPAS - Home", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        add(header, BorderLayout.NORTH);

        // ---------- CENTER CONTENT ----------
        JPanel center = new JPanel(new GridLayout(1, 3, 15, 15));
        center.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JButton addBtn = new JButton("Add Course");
        JButton updateBtn = new JButton("Update Course");
        JButton deleteBtn = new JButton("Delete Course");

        styleMainButton(addBtn);
        styleMainButton(updateBtn);
        styleMainButton(deleteBtn);

        center.add(addBtn);
        center.add(updateBtn);
        center.add(deleteBtn);

        add(center, BorderLayout.CENTER);

        // ---------- NAVIGATION ----------
        JPanel nav = navigationPanel(null, null);
        add(nav, BorderLayout.SOUTH);

        // ---------- ACTIONS ----------
        addBtn.addActionListener(e -> {
            dispose();
            new AddCourseFrame();
        });

        updateBtn.addActionListener(e -> {
            dispose();
            new UpdateCourseFrame();
        });

        deleteBtn.addActionListener(e -> {
            dispose();
            new DeleteCourseFrame();
        });

        setVisible(true);
    }

    private void styleMainButton(JButton btn) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
    }

    private JPanel navigationPanel(JFrame prev, JFrame next) {
        JPanel nav = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        return nav;
    }
}
