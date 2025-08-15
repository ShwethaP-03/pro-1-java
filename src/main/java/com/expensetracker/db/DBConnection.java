package com.expensetracker.db;

import com.expensetracker.model.Expense;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBConnection {
    private Connection conn;

    public DBConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/expense_db", "root", "S1h2w3e@gowda");
        } catch (ClassNotFoundException | SQLException e) {
            // Throw a runtime exception to indicate a critical failure in database connection
            throw new RuntimeException("Failed to connect to the database", e);
        }
    }

    public boolean validateLogin(String username, String password) {
        String sql = "SELECT * FROM users WHERE username=? AND password_hash=?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, username);
            pst.setString(2, hashPassword(password));
            try (ResultSet rs = pst.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean registerUser(String username, String password, String email) {
        String sql = "INSERT INTO users(username, password_hash, email) VALUES (?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, username);
            pst.setString(2, hashPassword(password));
            pst.setString(3, email);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean addExpense(Expense expense) {
        String sql = "INSERT INTO expenses (user_id, expense_date, category, amount, payment_method, notes, receipt_path) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, expense.getUserId());
            // The Expense model should use java.sql.Date for direct mapping
            pst.setDate(2, expense.getExpenseDate());
            pst.setString(3, expense.getCategory());
            pst.setDouble(4, expense.getAmount());
            pst.setString(5, expense.getPaymentMethod());
            pst.setString(6, expense.getNotes());
            pst.setString(7, expense.getReceiptPath());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Expense> getExpenses(int userId) {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT id, expense_date, category, amount, payment_method, notes, receipt_path " +
                     "FROM expenses WHERE user_id = ? ORDER BY expense_date DESC";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, userId);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    java.sql.Date date = rs.getDate("expense_date");
                    String category = rs.getString("category");
                    double amount = rs.getDouble("amount");
                    String paymentMethod = rs.getString("payment_method");
                    String notes = rs.getString("notes");
                    String receiptPath = rs.getString("receipt_path");
                    expenses.add(new Expense(id, userId, date, category, amount, paymentMethod, notes, receiptPath));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return expenses;
    }

    public int getUserId(String username) {
        String sql = "SELECT id FROM users WHERE username = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, username);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; // Return -1 if user not found
    }

    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes("UTF-8"));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException | UnsupportedEncodingException e) {
            // Hashing should not fail. If it does, it's a critical runtime error.
            throw new RuntimeException("Failed to hash password", e);
        }
    }
}
