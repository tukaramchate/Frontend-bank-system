// File: src/main/java/com/bank/frontend/BankManagementApplication.java
package com.bank.frontend;

import com.bank.frontend.utils.DatabaseConnection;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.net.URL;

public class BankManagementApplication extends Application {

    private static final String LOGIN_FXML = "/com/bank/frontend/fxml/login.fxml";

    @Override
    public void start(Stage stage) {
        try {
            if (!DatabaseConnection.testConnection()) {
                showErrorDialog("Database Connection Error",
                        "Cannot connect to database. Check `database.properties`.");
                return;
            }

            Parent root = loadFXMLOrFail(LOGIN_FXML);
            Scene scene = new Scene(root, 800, 600);

            stage.setTitle("Bank Management System - Login");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.centerOnScreen();
            stage.show();

        } catch (Exception ex) {
            ex.printStackTrace();
            showErrorDialog("Startup Error", "Application failed to launch.\n" + ex.getMessage());
        }
    }

    private Parent loadFXMLOrFail(String path) throws Exception {
        URL url = getClass().getResource(path);
        if (url == null) {
            throw new IllegalStateException(
                    "FXML not found at: " + path + " (expected in `src/main/resources" + path + "`)");
        }
        System.out.println("Loaded FXML: " + path);
        return new FXMLLoader(url).load();
    }

    private void showErrorDialog(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}