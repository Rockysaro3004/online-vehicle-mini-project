<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Book Vehicle</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="styles.css">
</head>
<body class="container py-5">
<h2 class="mb-4">Book Vehicle</h2>
<a class="btn btn-secondary mb-3" href="index.jsp">Home</a>
<% String vehicleId = request.getParameter("vehicleId"); %>
<% if (request.getParameter("error") != null) { %>
    <div class="alert alert-danger">Failed to book vehicle. Try again.</div>
<% } %>
<form method="post" action="bookVehicle" class="row g-3">
    <input type="hidden" name="vehicleId" value="<%= vehicleId == null ? "" : vehicleId %>">
    <div class="col-md-4">
        <label class="form-label">Your Name</label>
        <input type="text" name="customerName" class="form-control" required>
    </div>
    <div class="col-md-4">
        <label class="form-label">Contact</label>
        <input type="text" name="contact" class="form-control" required>
    </div>
    <div class="col-md-4">
        <label class="form-label">Booking Date</label>
        <input type="date" name="date" class="form-control" required>
    </div>
    <div class="col-12">
        <button class="btn btn-primary" type="submit">Confirm Booking</button>
        <a class="btn btn-outline-secondary" href="viewVehicles">Back to Vehicles</a>
    </div>
</form>
</body>
</html>
