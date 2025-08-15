// File: PersonalExpenseTracker.java
// Main entry point for the Expense Tracker application.
package com.expensetracker;

import com.expensetracker.ui.LoginFrame;
import javax.swing.*;

public class ExpenseTrackerMain {
    public static void main(String[] args) {
        // Set the look and feel to the system's default for a native appearance.
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e) {
            // If the system look and feel cannot be loaded, log the error.
            // The application will continue with the default Java look and feel.
            System.err.println("Failed to set the system look and feel: " + e.getMessage());
        }

        // Ensure the UI is created and updated on the Event Dispatch Thread (EDT).
        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }
}