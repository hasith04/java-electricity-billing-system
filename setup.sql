CREATE DATABASE IF NOT EXISTS ebs;
USE ebs;

CREATE TABLE IF NOT EXISTS login (
  username VARCHAR(50) PRIMARY KEY,
  password VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS emp (
  name VARCHAR(100),
  meter_number VARCHAR(20) PRIMARY KEY,
  address VARCHAR(200),
  state VARCHAR(50),
  city VARCHAR(50),
  email VARCHAR(100),
  phone VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS bill (
  meter_number VARCHAR(20),
  month VARCHAR(20),
  units INT,
  amount INT
);

CREATE TABLE IF NOT EXISTS tax (
  meter_location VARCHAR(50),
  meter_type VARCHAR(50),
  phase_code VARCHAR(20),
  bill_type VARCHAR(50),
  days VARCHAR(10),
  meter_rent VARCHAR(20),
  mcb_rent VARCHAR(20),
  service_rent VARCHAR(20),
  gst VARCHAR(20)
);

INSERT IGNORE INTO login VALUES ('admin', 'admin');
INSERT IGNORE INTO tax VALUES ('Urban', 'Digital', '3-Phase', 'Domestic', '30', '50', '30', '100', '45');
