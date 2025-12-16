package com.yourpas.ui;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    public static boolean isLoggedIn = false;

    public LoginFrame() {

        if (isLoggedIn) {
            new HomeFrame();
            dispose();
            return;
        }

        setTitle("Login - YouRPAS");
        setSize(420, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Welcome Back");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JTextField idField = new JTextField();
        idField.setPreferredSize(new Dimension(200, 30));

        JPasswordField passField = new JPasswordField();
        passField.setPreferredSize(new Dimension(200, 30));

        JButton loginBtn = new JButton("Log In");
        loginBtn.setBackground(new Color(0, 123, 255));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);

        // ---- Layout positioning ----
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        panel.add(new JLabel("Student ID:"), gbc);

        gbc.gridx = 1;
        panel.add(idField, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        panel.add(passField, gbc);

        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        panel.add(loginBtn, gbc);

        add(panel);

        // ---- Login logic ----
        loginBtn.addActionListener(e -> {
            if (idField.getText().equals("243014173") &&
                new String(passField.getPassword()).equals("ULABCSE")) {

                isLoggedIn = true;
                dispose();
                new HomeFrame();

            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Credentials",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        setVisible(true);
    }
}
