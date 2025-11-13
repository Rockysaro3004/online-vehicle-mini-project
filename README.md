# 🚗 Online Vehicle Booking System

A comprehensive vehicle booking application with multiple deployment options - Desktop GUI and Web Application.

## 📋 Features

- **Vehicle Management**: Add, view, and manage vehicles
- **Booking System**: Book vehicles with customer details and dates
- **Multiple Interfaces**: Desktop Swing GUI and Web Application
- **In-Memory Storage**: No database setup required
- **User-Friendly**: Clean, intuitive interface

## 🚀 Quick Start (Desktop Application) - **RECOMMENDED**

### Prerequisites
- Java 8 or higher installed
- Git (optional, for cloning)

### Installation Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/Rockysaro3004/online-vehicle-mini-project.git
   cd online-vehicle-mini-project
   ```

2. **Compile the application**
   ```bash
   # Windows
   javac -cp "src" -d "build\classes" src\com\vehicle\model\*.java src\com\vehicle\store\*.java src\com\vehicle\swing\*.java
   
   # Linux/Mac
   javac -cp "src" -d "build/classes" src/com/vehicle/model/*.java src/com/vehicle/store/*.java src/com/vehicle/swing/*.java
   ```

3. **Run the application**
   ```bash
   # Windows
   java -cp "build\classes" com.vehicle.swing.VehicleSwingApp
   
   # Linux/Mac
   java -cp "build/classes" com.vehicle.swing.VehicleSwingApp
   ```

4. **Start using the application!**
   - The desktop application window will open
   - Pre-loaded with sample vehicles (Toyota Corolla, Honda Civic, Ford Focus)
   - Click "Add Vehicle" to add new vehicles
   - Select a vehicle and click "Book Selected Vehicle" to make bookings

## 🌐 Web Application Setup (Alternative)

### Prerequisites
- Java 8+
- Apache Tomcat 9/10
- IDE (Eclipse/IntelliJ) with web development support

### Installation Steps

1. **Import project**
   - Import as Dynamic Web Project in Eclipse/IntelliJ

2. **Setup Tomcat**
   - Install Apache Tomcat 9 (recommended)
   - Add Tomcat server to your IDE

3. **Deploy and run**
   - Right-click project → Run As → Run on Server (Tomcat)
   - Open http://localhost:8080/OnlineVehicleApp/

### Web URLs
- `/` → Home page
- `/viewVehicles` → List all vehicles
- `/addVehicle.jsp` → Add vehicle form
- `/bookVehicle.jsp?vehicleId=ID` → Booking form

## 📁 Project Structure

```
OnlineVehicleApp/
├── src/com/vehicle/
│   ├── swing/              # Desktop Swing Application ⭐
│   │   └── VehicleSwingApp.java
│   ├── fx/                 # JavaFX Application (Future)
│   ├── controller/         # Web Servlets
│   ├── model/              # Data Models (Vehicle, Booking)
│   └── store/              # In-Memory Data Storage
├── WebContent/             # Web Application Files
│   ├── *.jsp              # JSP Pages
│   └── WEB-INF/           # Web Configuration
├── build/                  # Compiled Classes
└── README.md              # This file
```

## 💻 Technology Stack

### Desktop Application
- **Java Swing** - GUI Framework
- **Java 8+** - Programming Language
- **In-Memory Storage** - No database required

### Web Application
- **JSP + Servlets** - Web Framework
- **Apache Tomcat** - Application Server
- **Bootstrap 5** - CSS Framework
- **In-Memory DataStore** - No MySQL required

## 🎯 Usage Guide

### Desktop Application
1. **View Vehicles**: All vehicles are displayed in a table
2. **Add Vehicle**: Click "Add Vehicle" button, fill form, and submit
3. **Book Vehicle**: Select a vehicle, click "Book Selected Vehicle", fill booking details
4. **Refresh**: Click "Refresh" to update the vehicle list

### Sample Data
The application comes pre-loaded with:
- Toyota Corolla 2019 - $45.00/day
- Honda Civic 2020 - $55.00/day  
- Ford Focus 2018 - $40.00/day

## 🔧 Troubleshooting

### Common Issues

1. **"java command not found"**
   - Ensure Java is installed and added to PATH
   - Check: `java -version`

2. **Compilation errors**
   - Ensure you're in the correct directory
   - Check Java version compatibility

3. **Application doesn't start**
   - Verify all .class files are generated in build/classes
   - Check for any error messages in console

### Build Directory
If the `build/classes` directory doesn't exist, create it:
```bash
# Windows
mkdir build\classes

# Linux/Mac  
mkdir -p build/classes
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## 📝 Notes

- **Data Persistence**: Uses in-memory storage - data resets on application restart
- **No Database Required**: Perfect for quick demos and testing
- **Cross-Platform**: Runs on Windows, Linux, and macOS
- **Lightweight**: Minimal dependencies, fast startup

## 📄 License

This project is open source and available under the MIT License.

## 👨‍💻 Author

**Rockysaro3004**
- GitHub: [@Rockysaro3004](https://github.com/Rockysaro3004)

---

**Happy Vehicle Booking! 🚗💨**
