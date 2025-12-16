package com.yourpas.ui;

import javax.swing.*;
import java.awt.*;

public class DeleteCourseFrame extends JFrame {

    public DeleteCourseFrame() {
        setTitle("Delete Course");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel header = new JLabel("Delete Course", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(header, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.add(new JLabel("Select a course to delete"));
        add(center, BorderLayout.CENTER);

        JPanel nav = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton prev = new JButton("Previous");
        JButton next = new JButton("Next");

        nav.add(prev);
        nav.add(next);
        add(nav, BorderLayout.SOUTH);

        prev.addActionListener(e -> {
            dispose();
            new HomeFrame();
        });

        next.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this course?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(this, "Course deleted");
            }
        });

        setVisible(true);
    }
}
