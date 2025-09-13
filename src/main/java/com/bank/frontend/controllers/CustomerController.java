package com.bank.frontend.controllers;

import com.bank.frontend.models.Customer;
import com.bank.frontend.services.CustomerService;
import com.bank.frontend.utils.AlertUtils;
import com.bank.frontend.utils.ValidationUtils;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.List;

public class CustomerController {

    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private TextField emailField;
    @FXML private TextField phoneField;
    @FXML private TextArea addressArea;
    @FXML private TextField cityField;
    @FXML private TextField stateField;
    @FXML private TextField pinCodeField;
    @FXML private DatePicker dobDatePicker;
    @FXML private ComboBox<String> idProofTypeComboBox;
    @FXML private TextField idProofNumberField;

    @FXML private Button saveCustomerButton;
    @FXML private Button updateCustomerButton;
    @FXML private Button clearCustomerButton;

    @FXML private TextField searchCustomerField;
    @FXML private Button searchCustomerButton;
    @FXML private Button refreshCustomerButton;

    @FXML private TableView<Customer> customersTable;
    @FXML private TableColumn<Customer, Integer> customerIdColumn;
    @FXML private TableColumn<Customer, String> nameColumn;
    @FXML private TableColumn<Customer, String> emailColumn;
    @FXML private TableColumn<Customer, String> phoneColumn;

    private CustomerService customerService;
    private ObservableList<Customer> customersList;
    private Customer selectedCustomer;

    public void initialize() {
        customerService = new CustomerService();
        customersList = FXCollections.observableArrayList();

        setupTableColumns();
        setupComboBoxes();
        loadCustomers();
        setupTableSelection();
    }

    private void setupTableColumns() {
        customerIdColumn.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        nameColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getFullName()));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));

        customersTable.setItems(customersList);
    }

    private void setupComboBoxes() {
        idProofTypeComboBox.getItems().addAll("AADHAR", "PAN", "PASSPORT", "VOTER_ID", "DRIVING_LICENSE");
    }

    private void setupTableSelection() {
        customersTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                selectedCustomer = newSelection;
                populateFields(newSelection);
                updateCustomerButton.setDisable(false);
            }
        });
    }

    private void populateFields(Customer customer) {
        firstNameField.setText(customer.getFirstName());
        lastNameField.setText(customer.getLastName());
        emailField.setText(customer.getEmail());
        phoneField.setText(customer.getPhone());
        addressArea.setText(customer.getAddress());
        cityField.setText(customer.getCity());
        stateField.setText(customer.getState());
        pinCodeField.setText(customer.getPinCode());
        dobDatePicker.setValue(customer.getDateOfBirth());
        idProofTypeComboBox.setValue(customer.getIdProofType());
        idProofNumberField.setText(customer.getIdProofNumber());
    }

    @FXML
    private void handleSaveCustomer() {
        if (validateFields()) {
            Customer customer = createCustomerFromFields();

            try {
                boolean success = customerService.addCustomer(customer);
                if (success) {
                    AlertUtils.showSuccessAlert("Success", "Customer saved successfully!");
                    handleClearForm();
                    loadCustomers();
                } else {
                    AlertUtils.showErrorAlert("Error", "Failed to save customer");
                }
            } catch (Exception e) {
                AlertUtils.showErrorAlert("Error", "An error occurred: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void handleUpdateCustomer() {
        if (selectedCustomer != null && validateFields()) {
            Customer customer = createCustomerFromFields();
            customer.setCustomerId(selectedCustomer.getCustomerId());

            try {
                boolean success = customerService.updateCustomer(customer);
                if (success) {
                    AlertUtils.showSuccessAlert("Success", "Customer updated successfully!");
                    handleClearForm();
                    loadCustomers();
                } else {
                    AlertUtils.showErrorAlert("Error", "Failed to update customer");
                }
            } catch (Exception e) {
                AlertUtils.showErrorAlert("Error", "An error occurred: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void handleClearForm() {
        firstNameField.clear();
        lastNameField.clear();
        emailField.clear();
        phoneField.clear();
        addressArea.clear();
        cityField.clear();
        stateField.clear();
        pinCodeField.clear();
        dobDatePicker.setValue(null);
        idProofTypeComboBox.setValue(null);
        idProofNumberField.clear();

        selectedCustomer = null;
        updateCustomerButton.setDisable(true);
        customersTable.getSelectionModel().clearSelection();
    }

    @FXML
    private void handleSearchCustomer() {
        String searchText = searchCustomerField.getText().trim();
        if (ValidationUtils.isNotEmpty(searchText)) {
            try {
                List<Customer> searchResults = customerService.searchCustomers(searchText);
                customersList.setAll(searchResults);
            } catch (Exception e) {
                AlertUtils.showErrorAlert("Error", "Search failed: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            loadCustomers();
        }
    }

    @FXML
    private void handleRefresh() {
        searchCustomerField.clear();
        loadCustomers();
        handleClearForm();
    }

    private boolean validateFields() {
        if (!ValidationUtils.isValidName(firstNameField.getText())) {
            AlertUtils.showErrorAlert("Validation Error", "Please enter a valid first name");
            firstNameField.requestFocus();
            return false;
        }

        if (!ValidationUtils.isValidName(lastNameField.getText())) {
            AlertUtils.showErrorAlert("Validation Error", "Please enter a valid last name");
            lastNameField.requestFocus();
            return false;
        }

        if (!ValidationUtils.isValidEmail(emailField.getText())) {
            AlertUtils.showErrorAlert("Validation Error", "Please enter a valid email address");
            emailField.requestFocus();
            return false;
        }

        if (!ValidationUtils.isValidPhone(phoneField.getText())) {
            AlertUtils.showErrorAlert("Validation Error", "Please enter a valid 10-digit phone number");
            phoneField.requestFocus();
            return false;
        }

        if (!ValidationUtils.isNotEmpty(addressArea.getText())) {
            AlertUtils.showErrorAlert("Validation Error", "Please enter address");
            addressArea.requestFocus();
            return false;
        }

        if (!ValidationUtils.isValidPinCode(pinCodeField.getText())) {
            AlertUtils.showErrorAlert("Validation Error", "Please enter a valid 6-digit PIN code");
            pinCodeField.requestFocus();
            return false;
        }

        if (dobDatePicker.getValue() == null || dobDatePicker.getValue().isAfter(LocalDate.now().minusYears(18))) {
            AlertUtils.showErrorAlert("Validation Error", "Customer must be at least 18 years old");
            dobDatePicker.requestFocus();
            return false;
        }

        return true;
    }

    private Customer createCustomerFromFields() {
        Customer customer = new Customer();
        customer.setFirstName(ValidationUtils.sanitizeInput(firstNameField.getText()));
        customer.setLastName(ValidationUtils.sanitizeInput(lastNameField.getText()));
        customer.setEmail(ValidationUtils.sanitizeInput(emailField.getText()));
        customer.setPhone(ValidationUtils.sanitizeInput(phoneField.getText()));
        customer.setAddress(ValidationUtils.sanitizeInput(addressArea.getText()));
        customer.setCity(ValidationUtils.sanitizeInput(cityField.getText()));
        customer.setState(ValidationUtils.sanitizeInput(stateField.getText()));
        customer.setPinCode(ValidationUtils.sanitizeInput(pinCodeField.getText()));
        customer.setDateOfBirth(dobDatePicker.getValue());
        customer.setIdProofType(idProofTypeComboBox.getValue());
        customer.setIdProofNumber(ValidationUtils.sanitizeInput(idProofNumberField.getText()));
        return customer;
    }

    private void loadCustomers() {
        try {
            List<Customer> customers = customerService.getAllCustomers();
            customersList.setAll(customers);
        } catch (Exception e) {
            AlertUtils.showErrorAlert("Error", "Failed to load customers: " + e.getMessage());
            e.printStackTrace();
        }
    }
}