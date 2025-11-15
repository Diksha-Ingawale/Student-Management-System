package studentapp;

import javax.swing.*;
import java.awt.*;

public class LoginWindow extends JFrame {

    public LoginWindow() {
        setTitle("Login - Student App");
        setSize(360, 220);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Light background for login
        getContentPane().setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout(10,10));

        JLabel title = new JLabel("Student Management", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(2,2,8,8));
        center.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        center.setBackground(new Color(245,245,245));

        center.add(new JLabel("Username:"));
        JTextField userField = new JTextField();
        center.add(userField);

        center.add(new JLabel("Password:"));
        JPasswordField passField = new JPasswordField();
        center.add(passField);

        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(new Color(245,245,245));
        JButton loginBtn = new JButton("Login");
        loginBtn.setPreferredSize(new Dimension(120,32));
        bottom.add(loginBtn);

        add(bottom, BorderLayout.SOUTH);

        // Default credentials: admin / 123
        loginBtn.addActionListener(e -> {
            String u = userField.getText().trim();
            String p = new String(passField.getPassword()).trim();

            if (u.equals("admin") && p.equals("123")) {
                dispose();
                // Open main UI on EDT
                SwingUtilities.invokeLater(() -> new StudentManagementSystem().setVisible(true));
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials.\nUse: admin / 123", "Login Failed", JOptionPane.WARNING_MESSAGE);
            }
        });
    }
}
