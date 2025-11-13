-- Database and tables
CREATE DATABASE IF NOT EXISTS vehicle_db;
USE vehicle_db;

CREATE TABLE IF NOT EXISTS vehicles (
  id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(50),
  model VARCHAR(50),
  price DECIMAL(10,2)
);

CREATE TABLE IF NOT EXISTS bookings (
  id INT PRIMARY KEY AUTO_INCREMENT,
  vehicle_id INT,
  customer_name VARCHAR(50),
  contact VARCHAR(20),
  date DATE,
  FOREIGN KEY (vehicle_id) REFERENCES vehicles(id)
);

-- Sample data
INSERT INTO vehicles(name, model, price) VALUES
 ('Toyota Corolla','2019',45.00),
 ('Honda Civic','2020',55.00),
 ('Ford Focus','2018',40.00);
