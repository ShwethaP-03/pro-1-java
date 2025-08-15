// File: PersonalExpenseTracker.java
// Main entry point for the Expense Tracker

package com.expensetracker;
import com.expensetracker.ui.LoginFrame;
import javax.swing.*;

public class PersonalExpenseTracker {
    public static void main(String[] args) {
        // Set default theme
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e) {
            System.out.println("Theme load failed: " + e.getMessage());
        }

        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }
}
