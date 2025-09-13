-- Complete Database Setup Script for Bank Management System
-- Run this script to set up the entire database

-- Source all SQL files in order
SOURCE database-schema.sql;
SOURCE database-procedures.sql;
SOURCE database-views.sql;

-- Create default admin user (password: admin123)
-- Note: In production, use proper password hashing
INSERT INTO users (username, password_hash, salt, email, role) VALUES
    ('admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'default_salt', 'admin@bankmanagement.com', 'ADMIN');

-- Grant necessary privileges
-- GRANT SELECT, INSERT, UPDATE, DELETE ON bank_management.* TO 'bank_user'@'localhost';

-- Show completion message
SELECT 'Database setup completed successfully!' AS status;