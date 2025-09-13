package com.bank.frontend.controllers;

import com.bank.frontend.utils.AlertUtils;
import com.bank.frontend.utils.SessionManager;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DashboardController {

    @FXML private Label userInfoLabel;
    @FXML private Button logoutButton;
    @FXML private TabPane mainTabPane;
    @FXML private Label statusLabel;
    @FXML private Label dateTimeLabel;

    // Menu items
    @FXML private MenuItem addCustomerMenuItem;
    @FXML private MenuItem viewCustomersMenuItem;
    @FXML private MenuItem createAccountMenuItem;
    @FXML private MenuItem viewAccountsMenuItem;
    @FXML private MenuItem depositMenuItem;
    @FXML private MenuItem withdrawMenuItem;
    @FXML private MenuItem transferMenuItem;
    @FXML private MenuItem transactionHistoryMenuItem;
    @FXML private MenuItem accountReportMenuItem;
    @FXML private MenuItem transactionReportMenuItem;

    private SessionManager sessionManager;

    public void initialize() {
        sessionManager = SessionManager.getInstance();

        // Set user info
        if (sessionManager.isLoggedIn()) {
            userInfoLabel.setText("Welcome, " + sessionManager.getCurrentUsername() +
                    " (" + sessionManager.getCurrentUserRole() + ")");
        }

        // Start date/time updater
        updateDateTime();

        // Set role-based permissions
        setRoleBasedPermissions();

        statusLabel.setText("Ready");
    }

    private void setRoleBasedPermissions() {
        String userRole = sessionManager.getCurrentUserRole();

        if ("CASHIER".equals(userRole)) {
            // Cashiers can't access reports
            accountReportMenuItem.setDisable(true);
            transactionReportMenuItem.setDisable(true);
        }
    }

    private void updateDateTime() {
        Platform.runLater(() -> {
            LocalDateTime now = LocalDateTime.now();
            dateTimeLabel.setText("Date: " + now.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));
        });

        // Schedule next update
        new Thread(() -> {
            try {
                Thread.sleep(1000);
                updateDateTime();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }

    @FXML
    private void handleLogout() {
        if (AlertUtils.showConfirmationAlert("Logout", "Are you sure you want to logout?")) {
            sessionManager.endSession();
            loadLoginScreen();
        }
    }

    @FXML
    private void handleAddCustomer() {
        loadTabContent("Customer Management", "/fxml/customer-management.fxml");
    }

    @FXML
    private void handleViewCustomers() {
        loadTabContent("View Customers", "/fxml/customer-management.fxml");
    }

    @FXML
    private void handleCreateAccount() {
        loadTabContent("Account Management", "/fxml/account-management.fxml");
    }

    @FXML
    private void handleViewAccounts() {
        loadTabContent("View Accounts", "/fxml/account-management.fxml");
    }

    @FXML
    private void handleDeposit() {
        statusLabel.setText("Deposit functionality - Coming Soon!");
    }

    @FXML
    private void handleWithdraw() {
        statusLabel.setText("Withdraw functionality - Coming Soon!");
    }

    @FXML
    private void handleTransfer() {
        statusLabel.setText("Transfer functionality - Coming Soon!");
    }

    @FXML
    private void handleTransactionHistory() {
        loadTabContent("Transaction History", "/fxml/transaction-history.fxml");
    }

    @FXML
    private void handleAccountReport() {
        statusLabel.setText("Account Report - Coming Soon!");
    }

    @FXML
    private void handleTransactionReport() {
        statusLabel.setText("Transaction Report - Coming Soon!");
    }

    private void loadTabContent(String tabTitle, String fxmlPath) {
        try {
            // Check if tab already exists
            for (Tab tab : mainTabPane.getTabs()) {
                if (tab.getText().equals(tabTitle)) {
                    mainTabPane.getSelectionModel().select(tab);
                    return;
                }
            }

            // Load new tab content
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent content = loader.load();

            Tab newTab = new Tab(tabTitle);
            newTab.setContent(content);
            newTab.setClosable(true);

            mainTabPane.getTabs().add(newTab);
            mainTabPane.getSelectionModel().select(newTab);

            statusLabel.setText("Loaded: " + tabTitle);

        } catch (Exception e) {
            AlertUtils.showErrorAlert("Error", "Failed to load " + tabTitle + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void loadLoginScreen() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) logoutButton.getScene().getWindow();
            Scene scene = new Scene(root, 800, 600);

            stage.setTitle("Bank Management System - Login");
            stage.setScene(scene);
            stage.setMaximized(false);
            stage.centerOnScreen();

        } catch (Exception e) {
            AlertUtils.showErrorAlert("Error", "Failed to load login screen: " + e.getMessage());
            e.printStackTrace();
        }
    }
}