package com.vehicle.fx.controller;

import com.vehicle.model.Booking;
import com.vehicle.model.Vehicle;
import com.vehicle.store.DataStore;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.Date;
import java.time.LocalDate;

public class BookVehicleController {
    
    @FXML
    private Label vehicleInfoLabel;
    
    @FXML
    private TextField customerNameField;
    
    @FXML
    private TextField contactField;
    
    @FXML
    private DatePicker datePicker;
    
    private Vehicle selectedVehicle;
    
    public void setVehicle(Vehicle vehicle) {
        this.selectedVehicle = vehicle;
        vehicleInfoLabel.setText(String.format("Booking: %s %s - $%.2f/day", 
            vehicle.getName(), vehicle.getModel(), vehicle.getPrice()));
    }
    
    @FXML
    private void handleConfirmBooking() {
        try {
            String customerName = customerNameField.getText().trim();
            String contact = contactField.getText().trim();
            LocalDate selectedDate = datePicker.getValue();
            
            if (customerName.isEmpty() || contact.isEmpty() || selectedDate == null) {
                showAlert("Error", "All fields are required!");
                return;
            }
            
            if (selectedDate.isBefore(LocalDate.now())) {
                showAlert("Error", "Booking date cannot be in the past!");
                return;
            }
            
            Date bookingDate = Date.valueOf(selectedDate);
            Booking booking = DataStore.createBooking(
                selectedVehicle.getId(), 
                customerName, 
                contact, 
                bookingDate
            );
            
            boolean success = DataStore.addBooking(booking);
            
            if (success) {
                showAlert("Success", "Vehicle booked successfully!\n" +
                    "Booking ID: " + booking.getId() + "\n" +
                    "Vehicle: " + selectedVehicle.getName() + "\n" +
                    "Date: " + selectedDate);
                closeWindow();
            } else {
                showAlert("Error", "Failed to book vehicle!");
            }
            
        } catch (Exception e) {
            showAlert("Error", "An error occurred: " + e.getMessage());
        }
    }
    
    @FXML
    private void handleCancel() {
        closeWindow();
    }
    
    private void closeWindow() {
        Stage stage = (Stage) customerNameField.getScene().getWindow();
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
