package com.vehicle.controller;

import com.vehicle.model.Vehicle;
import com.vehicle.store.DataStore;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ViewVehiclesServlet", urlPatterns = {"/viewVehicles"})
public class ViewVehiclesServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Vehicle> vehicles = DataStore.getVehicles();
        request.setAttribute("vehicles", vehicles);
        RequestDispatcher rd = request.getRequestDispatcher("/viewVehicles.jsp");
        rd.forward(request, response);
    }
}
