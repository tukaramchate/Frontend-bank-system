-- Stored Procedures for Bank Management System
USE bank_management;

DELIMITER //

-- Procedure to transfer money between accounts
CREATE PROCEDURE TransferMoney(
    IN from_account VARCHAR(12),
    IN to_account VARCHAR(12),
    IN transfer_amount DECIMAL(15,2),
    IN description VARCHAR(255),
    IN processed_by_user INT,
    OUT result_status VARCHAR(20),
    OUT result_message VARCHAR(255)
)
BEGIN
    DECLARE from_balance DECIMAL(15,2);
    DECLARE from_min_balance DECIMAL(15,2);
    DECLARE to_balance DECIMAL(15,2);
    DECLARE reference_num VARCHAR(50);
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
BEGIN
ROLLBACK;
SET result_status = 'ERROR';
        SET result_message = 'Transaction failed due to database error';
END;

START TRANSACTION;

-- Check if source account exists and get balance
SELECT balance, minimum_balance INTO from_balance, from_min_balance
FROM accounts
WHERE account_number = from_account AND status = 'ACTIVE';

IF from_balance IS NULL THEN
        SET result_status = 'ERROR';
        SET result_message = 'Source account not found or inactive';
ROLLBACK;
ELSEIF (from_balance - transfer_amount) < from_min_balance THEN
        SET result_status = 'ERROR';
        SET result_message = 'Insufficient balance';
ROLLBACK;
ELSE
        -- Check if destination account exists
SELECT balance INTO to_balance
FROM accounts
WHERE account_number = to_account AND status = 'ACTIVE';

IF to_balance IS NULL THEN
            SET result_status = 'ERROR';
            SET result_message = 'Destination account not found or inactive';
ROLLBACK;
ELSE
            -- Generate reference number
            SET reference_num = CONCAT('TXN', UNIX_TIMESTAMP(), FLOOR(RAND() * 1000));

            -- Debit from source account
UPDATE accounts
SET balance = balance - transfer_amount,
    last_transaction_date = CURRENT_TIMESTAMP
WHERE account_number = from_account;

-- Credit to destination account
UPDATE accounts
SET balance = balance + transfer_amount,
    last_transaction_date = CURRENT_TIMESTAMP
WHERE account_number = to_account;

-- Insert debit transaction
INSERT INTO transactions (account_number, transaction_type, amount, balance_after, description, reference_number, status, to_account_number, processed_by)
VALUES (from_account, 'TRANSFER_OUT', transfer_amount, from_balance - transfer_amount, description, reference_num, 'COMPLETED', to_account, processed_by_user);

-- Insert credit transaction
INSERT INTO transactions (account_number, transaction_type, amount, balance_after, description, reference_number, status, to_account_number, processed_by)
VALUES (to_account, 'TRANSFER_IN', transfer_amount, to_balance + transfer_amount, description, reference_num, 'COMPLETED', from_account, processed_by_user);

SET result_status = 'SUCCESS';
            SET result_message = CONCAT('Transfer completed. Reference: ', reference_num);
COMMIT;
END IF;
END IF;
END//

-- Procedure to deposit money
CREATE PROCEDURE DepositMoney(
    IN account_num VARCHAR(12),
    IN deposit_amount DECIMAL(15,2),
    IN description VARCHAR(255),
    IN processed_by_user INT,
    OUT result_status VARCHAR(20),
    OUT result_message VARCHAR(255)
)
BEGIN
    DECLARE current_balance DECIMAL(15,2);
    DECLARE reference_num VARCHAR(50);
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
BEGIN
ROLLBACK;
SET result_status = 'ERROR';
        SET result_message = 'Deposit failed due to database error';
END;

START TRANSACTION;

-- Check if account exists and get current balance
SELECT balance INTO current_balance
FROM accounts
WHERE account_number = account_num AND status = 'ACTIVE';

IF current_balance IS NULL THEN
        SET result_status = 'ERROR';
        SET result_message = 'Account not found or inactive';
ROLLBACK;
ELSE
        -- Generate reference number
        SET reference_num = CONCAT('DEP', UNIX_TIMESTAMP(), FLOOR(RAND() * 1000));

        -- Update account balance
UPDATE accounts
SET balance = balance + deposit_amount,
    last_transaction_date = CURRENT_TIMESTAMP
WHERE account_number = account_num;

-- Insert transaction record
INSERT INTO transactions (account_number, transaction_type, amount, balance_after, description, reference_number, status, processed_by)
VALUES (account_num, 'DEPOSIT', deposit_amount, current_balance + deposit_amount, description, reference_num, 'COMPLETED', processed_by_user);

SET result_status = 'SUCCESS';
        SET result_message = CONCAT('Deposit successful. Reference: ', reference_num);
COMMIT;
END IF;
END//

-- Procedure to withdraw money
CREATE PROCEDURE WithdrawMoney(
    IN account_num VARCHAR(12),
    IN withdrawal_amount DECIMAL(15,2),
    IN description VARCHAR(255),
    IN processed_by_user INT,
    OUT result_status VARCHAR(20),
    OUT result_message VARCHAR(255)
)
BEGIN
    DECLARE current_balance DECIMAL(15,2);
    DECLARE min_balance DECIMAL(15,2);
    DECLARE reference_num VARCHAR(50);
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
BEGIN
ROLLBACK;
SET result_status = 'ERROR';
        SET result_message = 'Withdrawal failed due to database error';
END;

START TRANSACTION;

-- Check if account exists and get current balance
SELECT balance, minimum_balance INTO current_balance, min_balance
FROM accounts
WHERE account_number = account_num AND status = 'ACTIVE';

IF current_balance IS NULL THEN
        SET result_status = 'ERROR';
        SET result_message = 'Account not found or inactive';
ROLLBACK;
ELSEIF (current_balance - withdrawal_amount) < min_balance THEN
        SET result_status = 'ERROR';
        SET result_message = 'Insufficient balance';
ROLLBACK;
ELSE
        -- Generate reference number
        SET reference_num = CONCAT('WDL', UNIX_TIMESTAMP(), FLOOR(RAND() * 1000));

        -- Update account balance
UPDATE accounts
SET balance = balance - withdrawal_amount,
    last_transaction_date = CURRENT_TIMESTAMP
WHERE account_number = account_num;

-- Insert transaction record
INSERT INTO transactions (account_number, transaction_type, amount, balance_after, description, reference_number, status, processed_by)
VALUES (account_num, 'WITHDRAWAL', withdrawal_amount, current_balance - withdrawal_amount, description, reference_num, 'COMPLETED', processed_by_user);

SET result_status = 'SUCCESS';
        SET result_message = CONCAT('Withdrawal successful. Reference: ', reference_num);
COMMIT;
END IF;
END//

DELIMITER ;