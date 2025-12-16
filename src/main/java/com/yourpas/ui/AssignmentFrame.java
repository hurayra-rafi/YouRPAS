package com.yourpas.ui;

import javax.swing.*;
import java.awt.*;

public class AssignmentFrame extends JFrame {

    public AssignmentFrame() {
        setTitle("Assignment");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel header = new JLabel("Assignment", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField name = new JTextField(15);
        JComboBox<String> status =
                new JComboBox<>(new String[]{"Submitted", "Missed"});
        JTextField obtained = new JTextField(15);
        JTextField total = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new JLabel("Assignment Name:"), gbc);
        gbc.gridx = 1;
        form.add(name, gbc);

        gbc.gridx = 0; gbc.gridy++;
        form.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1;
        form.add(status, gbc);

        gbc.gridx = 0; gbc.gridy++;
        form.add(new JLabel("Obtained Marks:"), gbc);
        gbc.gridx = 1;
        form.add(obtained, gbc);

        gbc.gridx = 0; gbc.gridy++;
        form.add(new JLabel("Total Marks:"), gbc);
        gbc.gridx = 1;
        form.add(total, gbc);

        add(form, BorderLayout.CENTER);

        JPanel nav = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton prev = new JButton("Previous");
        JButton next = new JButton("Next");
        nav.add(prev);
        nav.add(next);
        add(nav, BorderLayout.SOUTH);

        prev.addActionListener(e -> {
            dispose();
            new QuizFrame();
        });

        next.addActionListener(e -> {
            dispose();
            new MidFrame();
        });

        setVisible(true);
    }
}
