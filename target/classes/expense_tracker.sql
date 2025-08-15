CREATE DATABASE expense_db;
USE expense_db;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(64) NOT NULL,
    email VARCHAR(100) NOT NULL
);

CREATE TABLE expenses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    date DATE,
    category VARCHAR(50),
    amount DECIMAL(10,2),
    payment_method VARCHAR(50),
    notes TEXT,
    receipt_path VARCHAR(255),
    FOREIGN KEY (user_id) REFERENCES users(id)
);
