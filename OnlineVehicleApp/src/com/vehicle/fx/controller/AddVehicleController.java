package com.vehicle.fx.controller;

import com.vehicle.model.Vehicle;
import com.vehicle.store.DataStore;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddVehicleController {
    
    @FXML
    private TextField nameField;
    
    @FXML
    private TextField modelField;
    
    @FXML
    private TextField priceField;
    
    @FXML
    private void handleAddVehicle() {
        try {
            String name = nameField.getText().trim();
            String model = modelField.getText().trim();
            String priceText = priceField.getText().trim();
            
            if (name.isEmpty() || model.isEmpty() || priceText.isEmpty()) {
                showAlert("Error", "All fields are required!");
                return;
            }
            
            double price = Double.parseDouble(priceText);
            if (price <= 0) {
                showAlert("Error", "Price must be greater than 0!");
                return;
            }
            
            Vehicle vehicle = new Vehicle(name, model, price);
            boolean success = DataStore.addVehicle(vehicle);
            
            if (success) {
                showAlert("Success", "Vehicle added successfully!");
                clearFields();
                closeWindow();
            } else {
                showAlert("Error", "Failed to add vehicle!");
            }
            
        } catch (NumberFormatException e) {
            showAlert("Error", "Please enter a valid price!");
        } catch (Exception e) {
            showAlert("Error", "An error occurred: " + e.getMessage());
        }
    }
    
    @FXML
    private void handleCancel() {
        closeWindow();
    }
    
    private void clearFields() {
        nameField.clear();
        modelField.clear();
        priceField.clear();
    }
    
    private void closeWindow() {
        Stage stage = (Stage) nameField.getScene().getWindow();
        stage.close();
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
