package com.vehicle.swing;

import com.vehicle.model.Vehicle;
import com.vehicle.model.Booking;
import com.vehicle.store.DataStore;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class VehicleSwingApp extends JFrame {
    private JTable vehicleTable;
    private DefaultTableModel tableModel;
    
    public VehicleSwingApp() {
        setTitle("Online Vehicle App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        initializeComponents();
        loadVehicles();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        
        // Title panel
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel("Online Vehicle Booking System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);
        
        // Table panel
        String[] columnNames = {"ID", "Name", "Model", "Price/Day"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        vehicleTable = new JTable(tableModel);
        vehicleTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(vehicleTable);
        add(scrollPane, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton addVehicleBtn = new JButton("Add Vehicle");
        addVehicleBtn.addActionListener(e -> showAddVehicleDialog());
        
        JButton bookVehicleBtn = new JButton("Book Selected Vehicle");
        bookVehicleBtn.addActionListener(e -> bookSelectedVehicle());
        
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> loadVehicles());
        
        buttonPanel.add(addVehicleBtn);
        buttonPanel.add(bookVehicleBtn);
        buttonPanel.add(refreshBtn);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void loadVehicles() {
        tableModel.setRowCount(0);
        List<Vehicle> vehicles = DataStore.getVehicles();
        
        for (Vehicle vehicle : vehicles) {
            Object[] row = {
                vehicle.getId(),
                vehicle.getName(),
                vehicle.getModel(),
                String.format("$%.2f", vehicle.getPrice())
            };
            tableModel.addRow(row);
        }
    }
    
    private void showAddVehicleDialog() {
        JDialog dialog = new JDialog(this, "Add Vehicle", true);
        dialog.setSize(400, 200);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JTextField nameField = new JTextField(20);
        JTextField modelField = new JTextField(20);
        JTextField priceField = new JTextField(20);
        
        gbc.gridx = 0; gbc.gridy = 0;
        dialog.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        dialog.add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        dialog.add(new JLabel("Model:"), gbc);
        gbc.gridx = 1;
        dialog.add(modelField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        dialog.add(new JLabel("Price per day:"), gbc);
        gbc.gridx = 1;
        dialog.add(priceField, gbc);
        
        JPanel buttonPanel = new JPanel();
        JButton addBtn = new JButton("Add");
        JButton cancelBtn = new JButton("Cancel");
        
        addBtn.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                String model = modelField.getText().trim();
                String priceText = priceField.getText().trim();
                
                if (name.isEmpty() || model.isEmpty() || priceText.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "All fields are required!");
                    return;
                }
                
                double price = Double.parseDouble(priceText);
                if (price <= 0) {
                    JOptionPane.showMessageDialog(dialog, "Price must be greater than 0!");
                    return;
                }
                
                Vehicle vehicle = new Vehicle(name, model, price);
                DataStore.addVehicle(vehicle);
                
                JOptionPane.showMessageDialog(dialog, "Vehicle added successfully!");
                loadVehicles();
                dialog.dispose();
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter a valid price!");
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(addBtn);
        buttonPanel.add(cancelBtn);
        
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        dialog.add(buttonPanel, gbc);
        
        dialog.setVisible(true);
    }
    
    private void bookSelectedVehicle() {
        int selectedRow = vehicleTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a vehicle to book!");
            return;
        }
        
        int vehicleId = (Integer) tableModel.getValueAt(selectedRow, 0);
        String vehicleName = (String) tableModel.getValueAt(selectedRow, 1);
        String vehicleModel = (String) tableModel.getValueAt(selectedRow, 2);
        
        showBookingDialog(vehicleId, vehicleName, vehicleModel);
    }
    
    private void showBookingDialog(int vehicleId, String vehicleName, String vehicleModel) {
        JDialog dialog = new JDialog(this, "Book Vehicle", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JLabel infoLabel = new JLabel("Booking: " + vehicleName + " " + vehicleModel);
        infoLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        JTextField nameField = new JTextField(20);
        JTextField contactField = new JTextField(20);
        JTextField dateField = new JTextField(20);
        dateField.setText(LocalDate.now().plusDays(1).toString()); // Default to tomorrow
        
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        dialog.add(infoLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        dialog.add(new JLabel("Your Name:"), gbc);
        gbc.gridx = 1;
        dialog.add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        dialog.add(new JLabel("Contact:"), gbc);
        gbc.gridx = 1;
        dialog.add(contactField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        dialog.add(new JLabel("Date (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1;
        dialog.add(dateField, gbc);
        
        JPanel buttonPanel = new JPanel();
        JButton bookBtn = new JButton("Confirm Booking");
        JButton cancelBtn = new JButton("Cancel");
        
        bookBtn.addActionListener(e -> {
            try {
                String customerName = nameField.getText().trim();
                String contact = contactField.getText().trim();
                String dateText = dateField.getText().trim();
                
                if (customerName.isEmpty() || contact.isEmpty() || dateText.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "All fields are required!");
                    return;
                }
                
                LocalDate bookingDate = LocalDate.parse(dateText);
                if (bookingDate.isBefore(LocalDate.now())) {
                    JOptionPane.showMessageDialog(dialog, "Booking date cannot be in the past!");
                    return;
                }
                
                Booking booking = DataStore.createBooking(vehicleId, customerName, contact, Date.valueOf(bookingDate));
                DataStore.addBooking(booking);
                
                JOptionPane.showMessageDialog(dialog, 
                    "Vehicle booked successfully!\n" +
                    "Booking ID: " + booking.getId() + "\n" +
                    "Vehicle: " + vehicleName + "\n" +
                    "Date: " + bookingDate);
                
                dialog.dispose();
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(bookBtn);
        buttonPanel.add(cancelBtn);
        
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        dialog.add(buttonPanel, gbc);
        
        dialog.setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Use default look and feel
            
            new VehicleSwingApp().setVisible(true);
        });
    }
}
