package com.bank.frontend.controllers;

import com.bank.frontend.models.Account;
import com.bank.frontend.services.AccountService;
import com.bank.frontend.utils.AlertUtils;
import com.bank.frontend.utils.ValidationUtils;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.math.BigDecimal;
import java.util.List;

public class AccountController {

    private static final BigDecimal MIN_SAVINGS = new BigDecimal("1000");
    private static final BigDecimal MIN_CURRENT = new BigDecimal("5000");
    private static final BigDecimal MIN_FD = new BigDecimal("10000");

    @FXML private TextField customerIdField;
    @FXML private TextField accountNumberField;
    @FXML private ComboBox<String> accountTypeComboBox;
    @FXML private TextField initialDepositField;
    @FXML private TextField branchCodeField;

    @FXML private Button createAccountButton;
    @FXML private Button clearFormButton;

    @FXML private TextField searchAccountField;
    @FXML private Button searchButton;
    @FXML private Button refreshButton;

    @FXML private TableView<Account> accountsTable;
    @FXML private TableColumn<Account, String> accountNumberColumn;
    @FXML private TableColumn<Account, Integer> customerIdColumn;
    @FXML private TableColumn<Account, String> accountTypeColumn;
    @FXML private TableColumn<Account, BigDecimal> balanceColumn;
    @FXML private TableColumn<Account, String> statusColumn;

    private AccountService accountService;
    private ObservableList<Account> accountsList;

    public void initialize() {
        accountService = new AccountService();
        accountsList = FXCollections.observableArrayList();
        setupTableColumns();
        setupComboBoxes();
        loadAccounts();
        accountNumberField.setEditable(false);
        accountNumberField.setPromptText("Auto-generated");
    }

    private void setupTableColumns() {
        accountNumberColumn.setCellValueFactory(new PropertyValueFactory<>("accountNumber"));
        customerIdColumn.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        accountTypeColumn.setCellValueFactory(new PropertyValueFactory<>("accountType"));
        balanceColumn.setCellValueFactory(new PropertyValueFactory<>("balance"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        accountsTable.setItems(accountsList);
    }

    private void setupComboBoxes() {
        accountTypeComboBox.getItems().addAll("SAVINGS", "CURRENT", "FIXED_DEPOSIT");
    }

    @FXML
    private void handleCreateAccount() {
        if (validateFields()) {
            Account account = createAccountFromFields();
            try {
                boolean success = accountService.createAccount(account);
                if (success) {
                    AlertUtils.showSuccessAlert("Success",
                            "Account created successfully!\nAccount Number: " + account.getAccountNumber());
                    handleClearForm();
                    loadAccounts();
                } else {
                    AlertUtils.showErrorAlert("Error", "Failed to create account");
                }
            } catch (Exception e) {
                AlertUtils.showErrorAlert("Error", "An error occurred: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void handleClearForm() {
        customerIdField.clear();
        accountNumberField.clear();
        accountTypeComboBox.setValue(null);
        initialDepositField.clear();
        branchCodeField.clear();
    }

    @FXML
    private void handleSearchAccount() {
        String searchText = searchAccountField.getText().trim();
        if (ValidationUtils.isNotEmpty(searchText)) {
            try {
                List<Account> searchResults = accountService.searchAccounts(searchText);
                accountsList.setAll(searchResults);
            } catch (Exception e) {
                AlertUtils.showErrorAlert("Error", "Search failed: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            loadAccounts();
        }
    }

    @FXML
    private void handleRefresh() {
        searchAccountField.clear();
        loadAccounts();
        handleClearForm();
    }

    private boolean validateFields() {
        if (!ValidationUtils.isValidUserId(customerIdField.getText())) {
            AlertUtils.showErrorAlert("Validation Error", "Please enter a valid Customer ID");
            customerIdField.requestFocus();
            return false;
        }
        if (accountTypeComboBox.getValue() == null) {
            AlertUtils.showErrorAlert("Validation Error", "Please select an account type");
            accountTypeComboBox.requestFocus();
            return false;
        }
        if (!ValidationUtils.isValidAmount(initialDepositField.getText())) {
            AlertUtils.showErrorAlert("Validation Error", "Please enter a valid initial deposit amount");
            initialDepositField.requestFocus();
            return false;
        }
        if (!ValidationUtils.isNotEmpty(branchCodeField.getText())) {
            AlertUtils.showErrorAlert("Validation Error", "Please enter branch code");
            branchCodeField.requestFocus();
            return false;
        }

        BigDecimal initialDeposit = new BigDecimal(initialDepositField.getText());
        String accountType = accountTypeComboBox.getValue();
        BigDecimal minBalance = getMinimumBalance(accountType);

        if (initialDeposit.compareTo(minBalance) < 0) {
            AlertUtils.showErrorAlert("Validation Error",
                    "Initial deposit must be at least ₹" + minBalance + " for " + accountType + " account");
            initialDepositField.requestFocus();
            return false;
        }
        return true;
    }

    // Java 11 compatible switch
    private BigDecimal getMinimumBalance(String accountType) {
        if (accountType == null) return BigDecimal.ZERO;
        switch (accountType) {
            case "SAVINGS":
                return MIN_SAVINGS;
            case "CURRENT":
                return MIN_CURRENT;
            case "FIXED_DEPOSIT":
                return MIN_FD;
            default:
                return BigDecimal.ZERO;
        }
    }

    private Account createAccountFromFields() {
        Account account = new Account();
        account.setCustomerId(Integer.parseInt(customerIdField.getText()));
        account.setAccountType(accountTypeComboBox.getValue());
        account.setBalance(new BigDecimal(initialDepositField.getText()));
        account.setBranchCode(ValidationUtils.sanitizeInput(branchCodeField.getText()));
        account.setIfscCode("BANK" + branchCodeField.getText());
        account.setAccountNumber(accountService.generateAccountNumber());
        return account;
    }

    private void loadAccounts() {
        try {
            List<Account> accounts = accountService.getAllAccounts();
            accountsList.setAll(accounts);
        } catch (Exception e) {
            AlertUtils.showErrorAlert("Error", "Failed to load accounts: " + e.getMessage());
            e.printStackTrace();
        }
    }
}