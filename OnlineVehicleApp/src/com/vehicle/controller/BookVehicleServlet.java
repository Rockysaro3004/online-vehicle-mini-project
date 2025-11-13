package com.vehicle.controller;

import com.vehicle.model.Booking;
import com.vehicle.store.DataStore;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;

@WebServlet(name = "BookVehicleServlet", urlPatterns = {"/bookVehicle"})
public class BookVehicleServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int vehicleId = Integer.parseInt(request.getParameter("vehicleId"));
        String customerName = request.getParameter("customerName");
        String contact = request.getParameter("contact");
        String dateStr = request.getParameter("date");

        Date bookingDate = Date.valueOf(dateStr);
        Booking b = DataStore.createBooking(vehicleId, customerName, contact, bookingDate);
        boolean ok = DataStore.addBooking(b);

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/viewVehicles.jsp?msg=Booked");
        } else {
            response.sendRedirect(request.getContextPath() + "/bookVehicle.jsp?vehicleId=" + vehicleId + "&error=1");
        }
    }
}
