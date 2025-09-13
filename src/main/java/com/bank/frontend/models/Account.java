package com.bank.frontend.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Account {
    private String accountNumber;
    private int customerId;
    private String accountType; // SAVINGS, CURRENT, FIXED_DEPOSIT
    private BigDecimal balance;
    private BigDecimal minimumBalance;
    private String status; // ACTIVE, INACTIVE, CLOSED
    private LocalDateTime createdAt;
    private LocalDateTime lastTransactionDate;
    private String branchCode;
    private String ifscCode;

    // Constructors
    public Account() {}

    public Account(String accountNumber, int customerId, String accountType, BigDecimal initialBalance) {
        this.accountNumber = accountNumber;
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = initialBalance;
        this.status = "ACTIVE";
        this.createdAt = LocalDateTime.now();
        setMinimumBalanceByType(accountType);
    }

    // Getters and Setters
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) {
        this.accountType = accountType;
        setMinimumBalanceByType(accountType);
    }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public BigDecimal getMinimumBalance() { return minimumBalance; }
    public void setMinimumBalance(BigDecimal minimumBalance) { this.minimumBalance = minimumBalance; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getLastTransactionDate() { return lastTransactionDate; }
    public void setLastTransactionDate(LocalDateTime lastTransactionDate) {
        this.lastTransactionDate = lastTransactionDate;
    }

    public String getBranchCode() { return branchCode; }
    public void setBranchCode(String branchCode) { this.branchCode = branchCode; }

    public String getIfscCode() { return ifscCode; }
    public void setIfscCode(String ifscCode) { this.ifscCode = ifscCode; }

    // Fixed method for Java 11 compatibility
    private void setMinimumBalanceByType(String accountType) {
        if (accountType == null) {
            minimumBalance = new java.math.BigDecimal("0");
            return;
        }
        switch (accountType) {
            case "SAVINGS":
                minimumBalance = new java.math.BigDecimal("1000");
                break;
            case "CURRENT":
                minimumBalance = new java.math.BigDecimal("5000");
                break;
            case "FIXED_DEPOSIT":
                minimumBalance = new java.math.BigDecimal("10000");
                break;
            default:
                minimumBalance = new java.math.BigDecimal("0");
                break;
        }
    }

    public boolean isActive() {
        return "ACTIVE".equals(status);
    }

    public boolean hasSufficientBalance(BigDecimal amount) {
        return balance.subtract(amount).compareTo(minimumBalance) >= 0;
    }

    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0) {
            this.balance = this.balance.add(amount);
            this.lastTransactionDate = LocalDateTime.now();
        }
    }

    public boolean withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0 && hasSufficientBalance(amount)) {
            this.balance = this.balance.subtract(amount);
            this.lastTransactionDate = LocalDateTime.now();
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", type='" + accountType + '\'' +
                ", balance=" + balance +
                ", status='" + status + '\'' +
                '}';
    }
}