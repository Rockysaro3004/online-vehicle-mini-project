package com.vehicle.model;

import java.sql.Date;

public class Booking {
    private int id;
    private int vehicleId;
    private String customerName;
    private String contact;
    private Date date;

    public Booking() {}

    public Booking(int vehicleId, String customerName, String contact, Date date) {
        this.vehicleId = vehicleId;
        this.customerName = customerName;
        this.contact = contact;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
