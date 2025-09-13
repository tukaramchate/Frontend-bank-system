-- Bank Management System Database Schema
-- MySQL Database Creation Script

-- Create database
CREATE DATABASE IF NOT EXISTS bank_management;
USE bank_management;

-- Drop tables if they exist (for clean setup)
DROP TABLE IF EXISTS transactions;
DROP TABLE IF EXISTS accounts;
DROP TABLE IF EXISTS customers;
DROP TABLE IF EXISTS users;

-- Create users table
CREATE TABLE users (
                       user_id INT AUTO_INCREMENT PRIMARY KEY,
                       username VARCHAR(50) UNIQUE NOT NULL,
                       password_hash VARCHAR(255) NOT NULL,
                       salt VARCHAR(255) NOT NULL,
                       email VARCHAR(100) UNIQUE NOT NULL,
                       role ENUM('ADMIN', 'MANAGER', 'CASHIER') NOT NULL DEFAULT 'CASHIER',
                       is_active BOOLEAN DEFAULT TRUE,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       last_login TIMESTAMP NULL,
                       INDEX idx_username (username),
                       INDEX idx_email (email)
);

-- Create customers table
CREATE TABLE customers (
                           customer_id INT AUTO_INCREMENT PRIMARY KEY,
                           first_name VARCHAR(50) NOT NULL,
                           last_name VARCHAR(50) NOT NULL,
                           email VARCHAR(100) UNIQUE NOT NULL,
                           phone VARCHAR(15) UNIQUE NOT NULL,
                           address TEXT NOT NULL,
                           city VARCHAR(50) NOT NULL,
                           state VARCHAR(50) NOT NULL,
                           pin_code VARCHAR(10) NOT NULL,
                           date_of_birth DATE NOT NULL,
                           id_proof_type ENUM('AADHAR', 'PAN', 'PASSPORT', 'VOTER_ID', 'DRIVING_LICENSE') NOT NULL,
                           id_proof_number VARCHAR(50) NOT NULL,
                           is_active BOOLEAN DEFAULT TRUE,
                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                           updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                           INDEX idx_name (first_name, last_name),
                           INDEX idx_email (email),
                           INDEX idx_phone (phone)
);

-- Create accounts table
CREATE TABLE accounts (
                          account_number VARCHAR(12) PRIMARY KEY,
                          customer_id INT NOT NULL,
                          account_type ENUM('SAVINGS', 'CURRENT', 'FIXED_DEPOSIT') NOT NULL,
                          balance DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
                          minimum_balance DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
                          status ENUM('ACTIVE', 'INACTIVE', 'FROZEN', 'CLOSED') NOT NULL DEFAULT 'ACTIVE',
                          branch_code VARCHAR(10) NOT NULL,
                          ifsc_code VARCHAR(15) NOT NULL,
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          last_transaction_date TIMESTAMP NULL,
                          FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE RESTRICT,
                          INDEX idx_customer_id (customer_id),
                          INDEX idx_account_type (account_type),
                          INDEX idx_status (status)
);

-- Create transactions table
CREATE TABLE transactions (
                              transaction_id INT AUTO_INCREMENT PRIMARY KEY,
                              account_number VARCHAR(12) NOT NULL,
                              transaction_type ENUM('DEPOSIT', 'WITHDRAWAL', 'TRANSFER_IN', 'TRANSFER_OUT') NOT NULL,
                              amount DECIMAL(15, 2) NOT NULL,
                              balance_after DECIMAL(15, 2) NOT NULL,
                              description VARCHAR(255),
                              reference_number VARCHAR(50) UNIQUE NOT NULL,
                              transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                              status ENUM('PENDING', 'COMPLETED', 'FAILED', 'CANCELLED') NOT NULL DEFAULT 'PENDING',
                              to_account_number VARCHAR(12) NULL,
                              processed_by INT NOT NULL,
                              FOREIGN KEY (account_number) REFERENCES accounts(account_number) ON DELETE RESTRICT,
                              FOREIGN KEY (processed_by) REFERENCES users(user_id) ON DELETE RESTRICT,
                              INDEX idx_account_number (account_number),
                              INDEX idx_transaction_date (transaction_date),
                              INDEX idx_transaction_type (transaction_type),
                              INDEX idx_reference_number (reference_number)
);