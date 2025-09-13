package com.bank.frontend.test;

import com.bank.frontend.utils.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseTest {
    public static void main(String[] args) {
        System.out.println("=== Bank Management System - Database Connection Test ===");
        System.out.println();

        try {
            System.out.println("1. Loading MySQL driver...");
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println(" MySQL driver loaded successfully");

            System.out.println("2. Testing database connection...");
            try (Connection conn = DatabaseConnection.getConnection()) {
                if (conn != null && !conn.isClosed()) {
                    System.out.println(" Database connection successful!");
                    System.out.println("   Database URL: " + conn.getMetaData().getURL());
                    System.out.println("   Database Product: " + conn.getMetaData().getDatabaseProductName());
                    System.out.println("   Database Version: " + conn.getMetaData().getDatabaseProductVersion());
                    System.out.println("   Driver Version: " + conn.getMetaData().getDriverVersion());
                } else {
                    System.err.println(" Connection is null or closed");
                }
            }
        } catch (ClassNotFoundException e) {
            System.err.println(" MySQL driver not found:");
            System.err.println("   Make sure mysql-connector-java is in your classpath");
            System.err.println("   Error: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println(" Database connection failed:");
            System.err.println("   Error Code: " + e.getErrorCode());
            System.err.println("   SQL State: " + e.getSQLState());
            System.err.println("   Message: " + e.getMessage());
            System.err.println();
            System.err.println(" Troubleshooting tips:");
            System.err.println("   - Check if MySQL server is running");
            System.err.println("   - Verify database.properties configuration");
            System.err.println("   - Ensure database 'bank_management' exists");
            System.err.println("   - Check username/password credentials");
        } catch (Exception e) {
            System.err.println(" Unexpected error:");
            e.printStackTrace();
        }

        System.out.println();
        System.out.println("=== Test completed ===");
    }
}