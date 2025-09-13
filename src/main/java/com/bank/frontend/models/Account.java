package com.bank.forntend.models;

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

    // Helper methods
    private void setMinimumBalanceByType(String accountType) {
        switch (accountType) {
            case "SAVINGS" -> this.minimumBalance = new BigDecimal("1000");
            case "CURRENT" -> this.minimumBalance = new BigDecimal("5000");
            case "FIXED_DEPOSIT" -> this.minimumBalance = new BigDecimal("10000");
            default -> this.minimumBalance = new BigDecimal("0");
        }
    }

    public boolean isActive() {
        return "ACTIVE".equals(status);
    }

    @Override
    public String toString() {
        return "Account{accountNumber='" + accountNumber + "', type='" + accountType + "', balance=" + balance + "}";
    }
}