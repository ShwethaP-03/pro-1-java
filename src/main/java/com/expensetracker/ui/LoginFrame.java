package com.expensetracker.ui;

// File: LoginFrame.java
import javax.swing.*;
import java.awt.*;
import com.expensetracker.db.DBConnection;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private DBConnection db;

    public LoginFrame() {
        db = new DBConnection();
        setTitle("Personal Expense Tracker - Login");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 5, 5));

        JLabel userLabel = new JLabel("Username:");
        usernameField = new JTextField();
        JLabel passLabel = new JLabel("Password:");
        passwordField = new JPasswordField();

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");

        loginButton.addActionListener(e -> loginUser());
        registerButton.addActionListener(e -> {
            // Placeholder for registration functionality
            JOptionPane.showMessageDialog(this, "Functionality to register a new user is not yet implemented.", "TODO", JOptionPane.INFORMATION_MESSAGE);
        });

        add(userLabel);
        add(usernameField);
        add(passLabel);
        add(passwordField);
        add(loginButton);
        add(registerButton);
    }

    private void loginUser() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (db.validateLogin(username, password)) {
            JOptionPane.showMessageDialog(this, "Login Successful");
            DashboardFrame dashboard = new DashboardFrame(username);
            dashboard.setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Username/Password", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}
