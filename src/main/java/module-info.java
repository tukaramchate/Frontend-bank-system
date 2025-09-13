// File: module-info.java
module com.bank.frontend {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;

    // FXML needs reflective access to controller + model classes
    opens com.bank.frontend to javafx.fxml;
    opens com.bank.frontend.controllers to javafx.fxml;
    opens com.bank.frontend.models to javafx.fxml;

    // Only export what external modules should compile against
    exports com.bank.frontend;
    exports com.bank.frontend.controllers;
    exports com.bank.frontend.models;
    // exports com.bank.frontend.services; // Uncomment if another module needs service APIs
    // opens com.bank.frontend.utils to javafx.fxml; // Uncomment if utils accessed reflectively
}