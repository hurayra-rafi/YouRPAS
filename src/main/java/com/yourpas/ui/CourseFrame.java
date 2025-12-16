package com.yourpas.ui;

import javax.swing.*;
import java.awt.*;

public class CourseFrame extends JFrame {
    public CourseFrame(String mode) {
        setTitle(mode + " Course");
        setSize(500,400);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4,2,10,10));

        JTextField code = new JTextField();
        JTextField title = new JTextField();
        JTextField section = new JTextField();

        JButton next = new JButton("Next");

        panel.add(new JLabel("Course Code"));
        panel.add(code);
        panel.add(new JLabel("Course Title"));
        panel.add(title);
        panel.add(new JLabel("Section"));
        panel.add(section);
        panel.add(new JLabel());
        panel.add(next);

        add(panel);

        next.addActionListener(e -> {
            dispose();
            new HealthFrame();
        });

        setVisible(true);
    }
}
