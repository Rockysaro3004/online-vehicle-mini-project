<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Vehicle</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="styles.css">
</head>
<body class="container py-5">
<h2 class="mb-4">Add Vehicle</h2>
<a class="btn btn-secondary mb-3" href="index.jsp">Home</a>
<% if (request.getParameter("error") != null) { %>
    <div class="alert alert-danger">Failed to add vehicle. Try again.</div>
<% } %>
<form method="post" action="addVehicle" class="row g-3">
    <div class="col-md-4">
        <label class="form-label">Name</label>
        <input type="text" name="name" class="form-control" required>
    </div>
    <div class="col-md-4">
        <label class="form-label">Model</label>
        <input type="text" name="model" class="form-control" required>
    </div>
    <div class="col-md-4">
        <label class="form-label">Price per day</label>
        <input type="number" step="0.01" name="price" class="form-control" required>
    </div>
    <div class="col-12">
        <button class="btn btn-success" type="submit">Add</button>
        <a class="btn btn-outline-secondary" href="viewVehicles">View Vehicles</a>
    </div>
</form>
</body>
</html>
