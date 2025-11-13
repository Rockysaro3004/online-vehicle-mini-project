package com.vehicle.fx.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class MainController {
    
    @FXML
    private Button viewVehiclesBtn;
    
    @FXML
    private Button addVehicleBtn;
    
    @FXML
    private void initialize() {
        // Initialize any required components
    }
    
    @FXML
    private void handleViewVehicles() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/VehicleListView.fxml"));
            VBox root = loader.load();
            
            Stage stage = new Stage();
            stage.setTitle("View Vehicles");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root, 700, 500));
            stage.show();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleAddVehicle() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/AddVehicleView.fxml"));
            VBox root = loader.load();
            
            Stage stage = new Stage();
            stage.setTitle("Add Vehicle");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root, 400, 300));
            stage.show();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
