package com.vehicle.fx.controller;

import com.vehicle.model.Vehicle;
import com.vehicle.store.DataStore;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class VehicleListController {
    
    @FXML
    private TableView<Vehicle> vehicleTable;
    
    @FXML
    private TableColumn<Vehicle, Integer> idColumn;
    
    @FXML
    private TableColumn<Vehicle, String> nameColumn;
    
    @FXML
    private TableColumn<Vehicle, String> modelColumn;
    
    @FXML
    private TableColumn<Vehicle, Double> priceColumn;
    
    @FXML
    private Button bookButton;
    
    private ObservableList<Vehicle> vehicleList;
    
    @FXML
    private void initialize() {
        // Set up table columns
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        modelColumn.setCellValueFactory(new PropertyValueFactory<>("model"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        
        // Load data
        loadVehicles();
        
        // Enable book button only when a vehicle is selected
        bookButton.setDisable(true);
        vehicleTable.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldSelection, newSelection) -> {
                bookButton.setDisable(newSelection == null);
            }
        );
    }
    
    private void loadVehicles() {
        vehicleList = FXCollections.observableArrayList(DataStore.getVehicles());
        vehicleTable.setItems(vehicleList);
    }
    
    @FXML
    private void handleBookVehicle() {
        Vehicle selectedVehicle = vehicleTable.getSelectionModel().getSelectedItem();
        if (selectedVehicle != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/BookVehicleView.fxml"));
                VBox root = loader.load();
                
                BookVehicleController controller = loader.getController();
                controller.setVehicle(selectedVehicle);
                
                Stage stage = new Stage();
                stage.setTitle("Book Vehicle - " + selectedVehicle.getName());
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.setScene(new Scene(root, 400, 300));
                stage.show();
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    @FXML
    private void handleRefresh() {
        loadVehicles();
    }
}
