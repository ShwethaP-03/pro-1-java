// File: Dashboard.java
package com.expensetracker.ui;

import com.expensetracker.db.DBConnection;
import com.expensetracker.model.Expense;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DashboardFrame extends JFrame {
    private int userId;
    private String username;
    private DBConnection db;
    private JTable expenseTable;
    private DefaultTableModel tableModel;

    public DashboardFrame(String username) {
        this.username = username;
        this.db = new DBConnection();
        this.userId = db.getUserId(username); // Fetch and store the user ID

        setTitle("Dashboard - Expense Tracker");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel welcomeLabel = new JLabel("Welcome, " + username, SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(welcomeLabel, BorderLayout.NORTH);

        String[] columnNames = {"Date", "Category", "Amount", "Payment Method", "Notes"};
        tableModel = new DefaultTableModel(columnNames, 0);
        expenseTable = new JTable(tableModel);
        add(new JScrollPane(expenseTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton addExpenseBtn = new JButton("Add Expense");
        JButton refreshBtn = new JButton("Refresh");
        buttonPanel.add(addExpenseBtn);
        buttonPanel.add(refreshBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        addExpenseBtn.addActionListener(e -> {
            // Pass the userId to the form
            ExpenseForm expenseForm = new ExpenseForm(userId);
            expenseForm.setVisible(true);
        });

        refreshBtn.addActionListener(e -> refreshExpenseTable());

        refreshExpenseTable();
    }

    private void refreshExpenseTable() {
        tableModel.setRowCount(0);
        if (userId != -1) {
            List<Expense> expenses = db.getExpenses(userId);
            for (Expense expense : expenses) {
                Object[] row = {
                    expense.getExpenseDate(),
                    expense.getCategory(),
                    expense.getAmount(),
                    expense.getPaymentMethod(),
                    expense.getNotes()
                };
                tableModel.addRow(row);
            }
        }
    }
}