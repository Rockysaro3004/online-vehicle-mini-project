# Online Vehicle App

A minimal JSP/Servlet/JDBC web app for viewing, adding, and booking vehicles.

## Tech
- Java 8+
- JSP + Servlets (Tomcat 9/10)
- In-memory store (no database needed)
- Bootstrap 5

## Setup
1. Import project into Eclipse/IntelliJ as a Dynamic Web Project.
2. Install Tomcat 9 (recommended for javax.*) and add it in your IDE.
3. Right-click project → Run As → Run on Server (Tomcat).
4. Open http://localhost:8080/OnlineVehicleApp/

## URLs
- `/` -> Home
- `/viewVehicles` -> List vehicles
- `/addVehicle.jsp` -> Add vehicle form (POST to `/addVehicle`)
- `/bookVehicle.jsp?vehicleId=ID` -> Booking form (POST to `/bookVehicle`)

## Notes
- This build uses an in-memory `DataStore` (no MySQL required). Data resets on server restart.
- Keep it simple: Scriptlets used to avoid extra taglib dependencies.
- To use MySQL instead, revert servlets to DAOs and configure `DBConnection`.
