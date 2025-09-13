-- Database Views for Bank Management System
USE bank_management;

-- View for customer account summary
CREATE OR REPLACE VIEW customer_account_summary AS
SELECT
    c.customer_id,
    CONCAT(c.first_name, ' ', c.last_name) AS full_name,
    c.email,
    c.phone,
    a.account_number,
    a.account_type,
    a.balance,
    a.status AS account_status,
    a.created_at AS account_created_date
FROM customers c
         JOIN accounts a ON c.customer_id = a.customer_id
WHERE c.is_active = TRUE;

-- View for transaction details with customer info
CREATE OR REPLACE VIEW transaction_details AS
SELECT
    t.transaction_id,
    t.account_number,
    CONCAT(c.first_name, ' ', c.last_name) AS customer_name,
    t.transaction_type,
    t.amount,
    t.balance_after,
    t.description,
    t.reference_number,
    t.transaction_date,
    t.status,
    t.to_account_number,
    u.username AS processed_by_user
FROM transactions t
         JOIN accounts a ON t.account_number = a.account_number
         JOIN customers c ON a.customer_id = c.customer_id
         JOIN users u ON t.processed_by = u.user_id;

-- View for account balance summary
CREATE OR REPLACE VIEW account_balance_summary AS
SELECT
    a.account_type,
    COUNT(*) AS total_accounts,
    SUM(a.balance) AS total_balance,
    AVG(a.balance) AS average_balance,
    MIN(a.balance) AS minimum_balance,
    MAX(a.balance) AS maximum_balance
FROM accounts a
WHERE a.status = 'ACTIVE'
GROUP BY a.account_type;

-- View for daily transaction summary
CREATE OR REPLACE VIEW daily_transaction_summary AS
SELECT
    DATE(transaction_date) AS transaction_date,
    transaction_type,
    COUNT(*) AS transaction_count,
    SUM(amount) AS total_amount
FROM transactions
WHERE status = 'COMPLETED'
GROUP BY DATE(transaction_date), transaction_type
ORDER BY transaction_date DESC, transaction_type;