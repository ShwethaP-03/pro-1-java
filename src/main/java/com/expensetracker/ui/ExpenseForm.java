package com.expensetracker.ui;

import com.expensetracker.db.DBConnection;
import com.expensetracker.model.Expense;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.sql.Date;

public class ExpenseForm extends JFrame {
    private JTextField dateField, categoryField, amountField, paymentMethodField, notesField, receiptPathField;
    private int userId;
    private DBConnection db;

    public ExpenseForm(int userId) {
        this.userId = userId;
        this.db = new DBConnection();
        setTitle("Add Expense");
        setSize(400, 350);
        setLayout(new GridLayout(8, 2, 10, 10));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        dateField = new JTextField();
        categoryField = new JTextField();
        amountField = new JTextField();
        paymentMethodField = new JTextField();
        notesField = new JTextField();
        receiptPathField = new JTextField();
        JButton browseBtn = new JButton("Browse");
        browseBtn.addActionListener(e -> chooseReceipt());

        JButton saveBtn = new JButton("Save Expense");
        saveBtn.addActionListener(e -> saveExpense());

        add(new JLabel("Date (YYYY-MM-DD):")); add(dateField);
        add(new JLabel("Category:")); add(categoryField);
        add(new JLabel("Amount:")); add(amountField);
        add(new JLabel("Payment Method:")); add(paymentMethodField);
        add(new JLabel("Notes:")); add(notesField);
        add(new JLabel("Receipt Path:")); add(receiptPathField);
        add(new JLabel("")); add(browseBtn);
        add(new JLabel("")); add(saveBtn);
    }

    private void chooseReceipt() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File selected = chooser.getSelectedFile();
            receiptPathField.setText(selected.getAbsolutePath());
        }
    }

    private void saveExpense() {
        try {
            Date date = Date.valueOf(dateField.getText().trim());
            String category = categoryField.getText().trim();
            double amount = Double.parseDouble(amountField.getText().trim());
            String paymentMethod = paymentMethodField.getText().trim();
            String notes = notesField.getText().trim();
            String receiptPath = receiptPathField.getText().trim();

            if (category.isEmpty() || paymentMethod.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Category and Payment Method cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Expense expense = new Expense(userId, date, category, amount, paymentMethod, notes, receiptPath);
            if (db.addExpense(expense)) {
                JOptionPane.showMessageDialog(this, "Expense saved successfully!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save expense.", "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Invalid data format.\nPlease check Date (YYYY-MM-DD) and Amount.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
