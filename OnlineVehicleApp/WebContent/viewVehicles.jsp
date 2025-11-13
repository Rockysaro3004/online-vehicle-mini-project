<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.vehicle.model.Vehicle" %>
<!DOCTYPE html>
<html>
<head>
    <title>Available Vehicles</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="styles.css">
</head>
<body class="container py-5">
<h2 class="mb-4">Available Vehicles</h2>
<a class="btn btn-secondary mb-3" href="index.jsp">Home</a>
<%
    List<Vehicle> vehicles = (List<Vehicle>) request.getAttribute("vehicles");
    if (vehicles == null) {
        response.sendRedirect("viewVehicles");
        return;
    }
%>
<table class="table table-bordered table-striped">
    <thead>
    <tr>
        <th>ID</th><th>Name</th><th>Model</th><th>Price/Day</th><th>Action</th>
    </tr>
    </thead>
    <tbody>
    <%
        for (Vehicle v : vehicles) {
    %>
    <tr>
        <td><%= v.getId() %></td>
        <td><%= v.getName() %></td>
        <td><%= v.getModel() %></td>
        <td><%= v.getPrice() %></td>
        <td>
            <a class="btn btn-primary btn-sm" href="bookVehicle.jsp?vehicleId=<%= v.getId() %>">Book</a>
        </td>
    </tr>
    <%
        }
    %>
    </tbody>
</table>
</body>
</html>
