package com.vehicle.store;

import com.vehicle.model.Booking;
import com.vehicle.model.Vehicle;

import java.sql.Date;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class DataStore {
    private static final List<Vehicle> VEHICLES = new ArrayList<>();
    private static final List<Booking> BOOKINGS = new ArrayList<>();
    private static final AtomicInteger VEHICLE_ID = new AtomicInteger(0);
    private static final AtomicInteger BOOKING_ID = new AtomicInteger(0);

    static {
        // sample seed data
        addVehicle(new Vehicle("Toyota Corolla", "2019", 45.00));
        addVehicle(new Vehicle("Honda Civic", "2020", 55.00));
        addVehicle(new Vehicle("Ford Focus", "2018", 40.00));
    }

    public static List<Vehicle> getVehicles() {
        return Collections.unmodifiableList(VEHICLES);
    }

    public static List<Booking> getBookings() {
        return Collections.unmodifiableList(BOOKINGS);
    }

    public static synchronized boolean addVehicle(Vehicle v) {
        int id = VEHICLE_ID.incrementAndGet();
        v.setId(id);
        return VEHICLES.add(v);
    }

    public static synchronized boolean addBooking(Booking b) {
        int id = BOOKING_ID.incrementAndGet();
        b.setId(id);
        return BOOKINGS.add(b);
    }

    // helper for creating booking
    public static Booking createBooking(int vehicleId, String customerName, String contact, Date date) {
        Booking b = new Booking(vehicleId, customerName, contact, date);
        return b;
    }
}
