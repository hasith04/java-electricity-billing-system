# PowerGrid — Modern Electricity Billing System

A desktop **Electricity Billing System (EBS)** built with Java Swing and MySQL. PowerGrid provides a clean, modern UI for managing customers, calculating bills, generating printable statements, and viewing billing history.

## Features

- **Secure login** — Admin authentication against a MySQL `login` table
- **Dashboard** — Overview of total customers, bills generated, and revenue
- **Customer management** — Register new customers and view all customer records
- **Bill calculation** — Compute charges from units consumed and save bills by meter and month
- **Bill generation** — Print-ready electricity bills with customer, tax, and usage details
- **Last bill lookup** — View the most recent bill for any customer
- **Pay bill** — Quick link to an online payment portal

## Tech Stack

| Layer        | Technology                          |
| ------------ | ----------------------------------- |
| Language     | Java 8+                             |
| UI           | Java Swing + [FlatLaf](https://www.formdev.com/flatlaf/) 3.5.4 |
| Database     | MySQL                               |
| JDBC Driver  | MySQL Connector/J 9.6.0             |

## Prerequisites

Before running the app, make sure you have:

1. **Java JDK 8 or later** — Verify with:
   ```bash
   java -version
   javac -version
   ```

2. **MySQL Server** — Running locally on the default port (`3306`)

3. **Dependencies included in this repo:**
   - `lib/flatlaf-3.5.4.jar`
   - `mysql-connector-j-9.6.0/mysql-connector-j-9.6.0.jar`

## Database Setup

Create the `ebs` database and required tables in MySQL. You can run this in the MySQL command line or Workbench:

```sql
CREATE DATABASE IF NOT EXISTS ebs;
USE ebs;

CREATE TABLE login (
  username VARCHAR(50) PRIMARY KEY,
  password VARCHAR(50)
);

CREATE TABLE emp (
  name VARCHAR(100),
  meter_number VARCHAR(20) PRIMARY KEY,
  address VARCHAR(200),
  state VARCHAR(50),
  city VARCHAR(50),
  email VARCHAR(100),
  phone VARCHAR(20)
);

CREATE TABLE bill (
  meter_number VARCHAR(20),
  month VARCHAR(20),
  units INT,
  amount INT
);

CREATE TABLE tax (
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

-- Default admin login
INSERT INTO login VALUES ('admin', 'admin');

-- Sample tax / tariff data used on generated bills
INSERT INTO tax VALUES ('Urban', 'Digital', '3-Phase', 'Domestic', '30', '50', '30', '100', '45');
```

## Configuration

Database credentials are **not** stored in source code. Copy the example config and set your local MySQL password:

```bat
copy db.properties.example db.properties
```

Edit `db.properties`:

```properties
db.url=jdbc:mysql://localhost/ebs
db.user=root
db.password=your_mysql_password_here
```

`db.properties` is listed in `.gitignore` and will not be committed to GitHub.

## How to Run

### Windows (recommended)

Double-click `run.bat`, or run from the project root:

```bat
run.bat
```

The script will:
1. Compile all Java sources into the `out/` folder
2. Launch the PowerGrid application

### Manual compile and run

From the project root:

**Windows:**
```bat
javac -encoding UTF-8 -cp "lib\flatlaf-3.5.4.jar;mysql-connector-j-9.6.0\mysql-connector-j-9.6.0.jar" -d out -sourcepath src src\App.java src\db\*.java src\theme\*.java src\ui\*.java src\ui\panels\*.java

java -cp "out;lib\flatlaf-3.5.4.jar;mysql-connector-j-9.6.0\mysql-connector-j-9.6.0.jar" App
```

**Linux / macOS:**
```bash
javac -encoding UTF-8 -cp "lib/flatlaf-3.5.4.jar:mysql-connector-j-9.6.0/mysql-connector-j-9.6.0.jar" -d out -sourcepath src src/App.java src/db/*.java src/theme/*.java src/ui/*.java src/ui/panels/*.java

java -cp "out:lib/flatlaf-3.5.4.jar:mysql-connector-j-9.6.0/mysql-connector-j-9.6.0.jar" App
```

## Usage

1. Start MySQL and ensure the `ebs` database is set up.
2. Run `run.bat` (or compile and run manually).
3. Sign in with the default credentials:
   - **Username:** `admin`
   - **Password:** `admin`
4. Use the sidebar to navigate between dashboard, customer, and billing features.

## Project Structure

```
modern-ebs/
├── run.bat                          # Compile and launch script (Windows)
├── db.properties.example            # Database config template (copy to db.properties)
├── setup.sql                        # MySQL schema and seed data
├── .gitignore
├── lib/
│   └── flatlaf-3.5.4.jar            # Modern Swing look-and-feel
├── mysql-connector-j-9.6.0/
│   └── mysql-connector-j-9.6.0.jar  # MySQL JDBC driver
├── out/                             # Compiled .class files (generated)
└── src/
    ├── App.java                     # Application entry point
    ├── db/
    │   └── DatabaseConnection.java  # MySQL connection handler
    ├── theme/
    │   ├── Theme.java               # Colors, fonts, spacing
    │   └── UIComponents.java        # Reusable UI widgets
    └── ui/
        ├── SplashScreen.java
        ├── LoginFrame.java
        ├── MainFrame.java
        └── panels/
            ├── HomePanel.java
            ├── NewCustomerPanel.java
            ├── CustomerDetailsPanel.java
            ├── CalculateBillPanel.java
            ├── GenerateBillPanel.java
            ├── LastBillPanel.java
            └── PayBillPanel.java
```

## Troubleshooting

| Problem | Solution |
| ------- | -------- |
| `Database connection failed: com.mysql.cj.jdbc.Driver` | Ensure `mysql-connector-j-9.6.0.jar` exists and the classpath in `run.bat` is correct |
| `Could not connect to database` | Start MySQL and confirm the `ebs` database exists |
| Login fails with valid credentials | Check that the `login` table has a matching row |
| Compilation errors | Confirm JDK 8+ is installed and on your `PATH` |

## License

This project was built as an internship / learning project. Use and modify freely for educational purposes.
