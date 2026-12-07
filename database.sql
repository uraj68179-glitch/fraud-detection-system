CREATE DATABASE IF NOT EXISTS fraud_detection_db;
USE fraud_detection_db;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

INSERT IGNORE INTO users (username, password) VALUES ('admin', 'admin123');

CREATE TABLE IF NOT EXISTS transactions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    txn_id VARCHAR(20) NOT NULL UNIQUE,
    account_id VARCHAR(50) NOT NULL,
    amount DECIMAL(12, 2) NOT NULL,
    location VARCHAR(100) NOT NULL,
    risk_score INT NOT NULL,
    status VARCHAR(20) NOT NULL,
    alert_message TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);