-- Sample Data for Bank Management System
USE bank_management;

-- Insert sample users (password is 'password123' for all)

INSERT INTO customers (first_name, last_name, email, phone, address, city, state, pin_code, date_of_birth, id_proof_type, id_proof_number) VALUES
                                                                                                                                               ('John', 'Doe', 'john.doe@email.com', '9876543210', '123 Main Street, Apartment 4B', 'Mumbai', 'Maharashtra', '400001', '1985-06-15', 'AADHAR', '123456789012'),
                                                                                                                                               ('Jane', 'Smith', 'jane.smith@email.com', '9876543211', '456 Oak Avenue, House No 25', 'Delhi', 'Delhi', '110001', '1990-03-22', 'PAN', 'ABCDE1234F'),
                                                                                                                                               ('Robert', 'Johnson', 'robert.j@email.com', '9876543212', '789 Pine Road, Block C', 'Bangalore', 'Karnataka', '560001', '1988-09-10', 'PASSPORT', 'A1234567'),
                                                                                                                                               ('Emily', 'Davis', 'emily.davis@email.com', '9876543213', '321 Elm Street, Villa 12', 'Chennai', 'Tamil Nadu', '600001', '1992-12-05', 'VOTER_ID', 'ABC1234567'),
                                                                                                                                               ('Michael', 'Wilson', 'michael.w@email.com', '9876543214', '654 Maple Drive, Floor 3', 'Pune', 'Maharashtra', '411001', '1987-01-18', 'DRIVING_LICENSE', 'MH12345678');

-- Insert sample accounts
INSERT INTO accounts (account_number, customer_id, account_type, balance, minimum_balance, branch_code, ifsc_code) VALUES
                                                                                                                       ('100001234567', 1, 'SAVINGS', 25000.00, 1000.00, 'BR001', 'BANKBR001'),
                                                                                                                       ('100001234568', 1, 'CURRENT', 50000.00, 5000.00, 'BR001', 'BANKBR001'),
                                                                                                                       ('100001234569', 2, 'SAVINGS', 15000.00, 1000.00, 'BR002', 'BANKBR002'),
                                                                                                                       ('100001234570', 3, 'SAVINGS', 30000.00, 1000.00, 'BR001', 'BANKBR001'),
                                                                                                                       ('100001234571', 3, 'FIXED_DEPOSIT', 100000.00, 10000.00, 'BR001', 'BANKBR001'),
                                                                                                                       ('100001234572', 4, 'SAVINGS', 12000.00, 1000.00, 'BR003', 'BANKBR003'),
                                                                                                                       ('100001234573', 5, 'CURRENT', 75000.00, 5000.00, 'BR002', 'BANKBR002');

-- Insert sample transactions
INSERT INTO transactions (account_number, transaction_type, amount, balance_after, description, reference_number, status, processed_by) VALUES
                                                                                                                                            ('100001234567', 'DEPOSIT', 5000.00, 25000.00, 'Cash deposit', 'TXN001', 'COMPLETED', 3),
                                                                                                                                            ('100001234567', 'WITHDRAWAL', 2000.00, 23000.00, 'ATM withdrawal', 'TXN002', 'COMPLETED', 3),
                                                                                                                                            ('100001234569', 'DEPOSIT', 3000.00, 15000.00, 'Cheque deposit', 'TXN003', 'COMPLETED', 4),
                                                                                                                                            ('100001234570', 'DEPOSIT', 10000.00, 30000.00, 'Salary credit', 'TXN004', 'COMPLETED', 3),
                                                                                                                                            ('100001234572', 'WITHDRAWAL', 1500.00, 12000.00, 'Online transfer', 'TXN005', 'COMPLETED', 4);