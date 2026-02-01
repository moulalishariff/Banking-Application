-- Banking Application Database Setup Script
-- MySQL Database Setup

-- Drop database if exists (use with caution)
-- DROP DATABASE IF EXISTS banking_db;

-- Create database
CREATE DATABASE IF NOT EXISTS banking_db;

-- Use the database
USE banking_db;

-- Grant privileges (update with your MySQL username)
-- GRANT ALL PRIVILEGES ON banking_db.* TO 'your_username'@'localhost';
-- FLUSH PRIVILEGES;

-- Note: Tables will be automatically created by Hibernate on application startup
-- The following are sample queries for reference

-- Verify tables after application first run:
-- SHOW TABLES;

-- Sample queries to check data:
-- SELECT * FROM customers;
-- SELECT * FROM logins;
-- SELECT * FROM addresses;
-- SELECT * FROM accounts;
-- SELECT * FROM transactions;

-- Sample data insertion (after tables are created by Hibernate):
/*
-- Insert a test customer with login
INSERT INTO logins (email, password, role) 
VALUES ('test@example.com', 'Test@123', 'CUSTOMER');

INSERT INTO customers (full_name, contact_no, date_of_birth, login_id, created_at)
VALUES ('Test Customer', '9876543210', '1990-01-01', LAST_INSERT_ID(), CURDATE());

-- Insert a test address
INSERT INTO addresses (street_name, city, state, pincode, customer_id)
VALUES ('123 Test Street', 'Test City', 'Test State', 12345, LAST_INSERT_ID());

-- Insert a test account
INSERT INTO accounts (account_type, balance, customer_id, created_at, is_frozen)
VALUES ('SAVING', 10000.00, 1, CURDATE(), false);

-- Insert a test transaction
INSERT INTO transactions (amount, transaction_type, time_stamp, status, description, receiver_account_no)
VALUES (10000.00, 'DEPOSIT', NOW(), 'SUCCESS', 'Initial deposit', 1);
*/

-- Useful queries for testing:

-- 1. Get customer with all details
/*
SELECT c.*, l.email, a.street_name, a.city 
FROM customers c
LEFT JOIN logins l ON c.login_id = l.id
LEFT JOIN addresses a ON a.customer_id = c.customer_id;
*/

-- 2. Get account with customer details
/*
SELECT acc.account_no, acc.account_type, acc.balance, c.full_name, c.contact_no
FROM accounts acc
JOIN customers c ON acc.customer_id = c.customer_id;
*/

-- 3. Get all transactions for an account
/*
SELECT t.*, 
       sa.account_no as sender_account,
       ra.account_no as receiver_account
FROM transactions t
LEFT JOIN accounts sa ON t.sender_account_no = sa.account_no
LEFT JOIN accounts ra ON t.receiver_account_no = ra.account_no
ORDER BY t.time_stamp DESC;
*/

-- 4. Get account balance summary
/*
SELECT c.full_name, 
       acc.account_no, 
       acc.account_type, 
       acc.balance,
       acc.is_frozen
FROM accounts acc
JOIN customers c ON acc.customer_id = c.customer_id
ORDER BY acc.balance DESC;
*/

-- 5. Get transaction summary by type
/*
SELECT transaction_type, 
       COUNT(*) as count, 
       SUM(amount) as total_amount
FROM transactions
GROUP BY transaction_type;
*/

-- Cleanup queries (use with caution):
/*
-- Delete all transactions
DELETE FROM transactions;

-- Delete all accounts
DELETE FROM accounts;

-- Delete all addresses
DELETE FROM addresses;

-- Delete all customers
DELETE FROM customers;

-- Delete all logins
DELETE FROM logins;

-- Reset auto-increment
ALTER TABLE transactions AUTO_INCREMENT = 1;
ALTER TABLE accounts AUTO_INCREMENT = 1;
ALTER TABLE addresses AUTO_INCREMENT = 1;
ALTER TABLE customers AUTO_INCREMENT = 1;
ALTER TABLE logins AUTO_INCREMENT = 1;
*/
