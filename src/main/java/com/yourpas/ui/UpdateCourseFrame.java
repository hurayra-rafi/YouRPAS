package com.yourpas.ui;

import javax.swing.*;
import java.awt.*;

public class UpdateCourseFrame extends JFrame {

    public UpdateCourseFrame() {
        setTitle("Update Course");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel header = new JLabel("Update Course", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(header, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.add(new JLabel("Select a course to update"));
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
            JOptionPane.showMessageDialog(this, "Proceed to update details");
        });

        setVisible(true);
    }
}
