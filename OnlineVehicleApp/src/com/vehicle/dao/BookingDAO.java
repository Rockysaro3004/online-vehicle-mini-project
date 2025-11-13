package com.vehicle.dao;

import com.vehicle.model.Booking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BookingDAO {
    public boolean insert(Booking b) {
        String sql = "INSERT INTO bookings(vehicle_id, customer_name, contact, date) VALUES(?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, b.getVehicleId());
            ps.setString(2, b.getCustomerName());
            ps.setString(3, b.getContact());
            ps.setDate(4, b.getDate());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
