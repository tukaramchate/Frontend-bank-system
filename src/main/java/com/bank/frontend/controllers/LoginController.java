package com.bank.frontend.controllers;

import com.bank.frontend.models.User;
import com.bank.frontend.services.UserService;
import com.bank.frontend.utils.AlertUtils;
import com.bank.frontend.utils.SessionManager;
import com.bank.frontend.utils.ValidationUtils;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;
    @FXML private CheckBox rememberMeCheckbox;

    private UserService userService;

    public void initialize() {
        userService = new UserService();

        // Add enter key support
        passwordField.setOnAction(e -> handleLogin());

        // Set focus to username field
        usernameField.requestFocus();
    }

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        // Validate inputs
        if (!ValidationUtils.isNotEmpty(username)) {
            AlertUtils.showErrorAlert("Login Error", "Please enter username");
            usernameField.requestFocus();
            return;
        }

        if (!ValidationUtils.isNotEmpty(password)) {
            AlertUtils.showErrorAlert("Login Error", "Please enter password");
            passwordField.requestFocus();
            return;
        }

        // Authenticate user
        try {
            User user = userService.authenticateUser(username, password);

            if (user != null && user.isActive()) {
                // Start session
                SessionManager.getInstance().startSession(user);

                // Show success message
                AlertUtils.showSuccessAlert("Login Successful",
                        "Welcome, " + user.getUsername() + "!");

                // Load dashboard
                loadDashboard();

            } else {
                AlertUtils.showErrorAlert("Login Failed",
                        "Invalid username or password, or account is inactive");
                clearFields();
            }

        } catch (Exception e) {
            AlertUtils.showErrorAlert("Login Error",
                    "An error occurred during login: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void loadDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/dashboard.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) loginButton.getScene().getWindow();
            Scene scene = new Scene(root, 1200, 800);

            stage.setTitle("Bank Management System - Dashboard");
            stage.setScene(scene);
            stage.setMaximized(true);

        } catch (Exception e) {
            AlertUtils.showErrorAlert("Error", "Failed to load dashboard: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void clearFields() {
        usernameField.clear();
        passwordField.clear();
        usernameField.requestFocus();
    }
}