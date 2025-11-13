# Online Vehicle App - Short Report

## Aim
To develop a simple online vehicle web application using Java Servlets, JSP, and JDBC that allows users to view, add, and book vehicles.

## System Design
- Three-tier structure:
  - Presentation: JSPs (index, viewVehicles, addVehicle, bookVehicle) with Bootstrap.
  - Controller: Servlets (ViewVehiclesServlet, AddVehicleServlet, BookVehicleServlet).
  - Model/DAO: JavaBeans (Vehicle, Booking) and DAOs (VehicleDAO, BookingDAO) using JDBC.
- Database: MySQL `vehicle_db` with `vehicles` and `bookings` tables.
- Server: Apache Tomcat. app context path assumed `/OnlineVehicleApp`.

## Output
- View Vehicles: Table of vehicles with Book action.
- Add Vehicle: Admin form to add a vehicle.
- Book Vehicle: Form to create a booking and store it in DB.

## Conclusion
The application demonstrates a minimal, easy-to-run Java EE stack (JSP/Servlet/JDBC) implementing basic CRUD and form handling suitable for academic demonstration or small prototypes.
