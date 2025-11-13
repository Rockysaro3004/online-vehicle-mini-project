package com.vehicle.controller;

import com.vehicle.model.Vehicle;
import com.vehicle.store.DataStore;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "AddVehicleServlet", urlPatterns = {"/addVehicle"})
public class AddVehicleServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String model = request.getParameter("model");
        String priceStr = request.getParameter("price");

        double price = 0.0;
        try { price = Double.parseDouble(priceStr); } catch (Exception ignored) {}

        Vehicle v = new Vehicle(name, model, price);
        boolean ok = DataStore.addVehicle(v);
        if (ok) {
            response.sendRedirect(request.getContextPath() + "/viewVehicles");
        } else {
            response.sendRedirect(request.getContextPath() + "/addVehicle.jsp?error=1");
        }
    }
}
