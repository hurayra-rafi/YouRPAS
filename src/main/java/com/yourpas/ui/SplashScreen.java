package com.yourpas.ui;

import javax.swing.*;
import java.awt.*;

public class SplashScreen extends JFrame {

    public SplashScreen() {
        setTitle("YouRPAS");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("YouRPAS", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));

        JLabel sub = new JLabel("Your Personal Analytics System", JLabel.CENTER);
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JProgressBar bar = new JProgressBar();
        bar.setIndeterminate(true);

        add(title, BorderLayout.NORTH);
        add(sub, BorderLayout.CENTER);
        add(bar, BorderLayout.SOUTH);

        setVisible(true);

        // ⏳ Show splash ONCE, then login
        Timer timer = new Timer(2000, e -> {
            dispose();
            new LoginFrame();
        });
        timer.setRepeats(false);
        timer.start();
    }
}
