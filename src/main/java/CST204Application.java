import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Creates a fresh classroom practice database if one does not already exist. */
public final class CST204DatabaseSetup {
    public static final String DB_FILE = "CARDEALERSHIP.db";
    public static final String JDBC_URL = "jdbc:sqlite:" + DB_FILE;

    private CST204DatabaseSetup() { }

    public static void ensureDatabase() throws SQLException {
        // Create VEHICLE table if it does not already exist.
        try (Connection conn = DriverManager.getConnection(JDBC_URL)) {
            try (Statement stmt = conn.createStatement()) {
                // 1. VEHICLE table
                stmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS VEHICLE (
                        VehicleID VARCHAR(10) PRIMARY KEY,
                        Make VARCHAR(30) NOT NULL,
                        Model VARCHAR(30) NOT NULL,
                        Year INT NOT NULL CHECK (Year > 1885),
                        Price DECIMAL(10,2) NOT NULL CHECK (Price > 0),
                        FuelType VARCHAR(20),
                        Chassis VARCHAR(20),
                        Purpose VARCHAR(20),
                        Condition VARCHAR(20) NOT NULL
                    );
                """);
                // 2. CUSTOMER table
                stmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS CUSTOMER (
                        CustomerID VARCHAR(10) PRIMARY KEY,
                        FirstName VARCHAR(30) NOT NULL,
                        LastName VARCHAR(30) NOT NULL,
                        Phone VARCHAR(20),
                        City VARCHAR(30)
                    );
                """);

                // 3. SALE table
                stmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS SALE (
                        SaleID VARCHAR(10) PRIMARY KEY,
                        SaleDate DATE,
                        VehicleID VARCHAR(10),
                        CustomerID VARCHAR(10),
                        SalePrice DECIMAL(10,2),
                        FOREIGN KEY (VehicleID) REFERENCES VEHICLE(VehicleID),
                        FOREIGN KEY (CustomerID) REFERENCES CUSTOMER(CustomerID)
                    );
                """);

                // 4. EMPLOYEE table
                stmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS EMPLOYEE (
                        EmployeeID VARCHAR(10) PRIMARY KEY,
                        FirstName VARCHAR(30) NOT NULL,
                        LastName VARCHAR(30) NOT NULL
                    );
                """);

                // 1. SERVICETYPE
                stmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS SERVICETYPE (
                        ServiceTypeID VARCHAR(10) PRIMARY KEY,
                        ServiceName VARCHAR(50) NOT NULL,
                        StandardCost DECIMAL(10, 2) NOT NULL
                    );
                """);

                // 2. SERVICE
                stmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS SERVICE (
                        ServiceID VARCHAR(10) PRIMARY KEY,
                        ServiceDate DATE NOT NULL,
                        TotalCost DECIMAL(10, 2) NOT NULL,
                        VehicleID VARCHAR(10) NOT NULL,
                        CustomerID VARCHAR(10) NOT NULL,
                        EmployeeID VARCHAR(10) NOT NULL,
                        ServiceTypeID VARCHAR(10) NOT NULL,
                        FOREIGN KEY (VehicleID) REFERENCES VEHICLE(VehicleID),
                        FOREIGN KEY (CustomerID) REFERENCES CUSTOMER(CustomerID),
                        FOREIGN KEY (EmployeeID) REFERENCES EMPLOYEE(EmployeeID),
                        FOREIGN KEY (ServiceTypeID) REFERENCES SERVICE_TYPE(ServiceTypeID)
                    );
                """);

            }

            // 1. Check and insert 1 record into VEHICLE
            int count;
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM VEHICLE")) {
                count = rs.getInt(1);
            }

            if (count == 0) {
                String sql = "INSERT INTO VEHICLE (VehicleID, Price, Make, Model, Year, FuelType, Chassis, Purpose, Condition) "
                           + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    String[][] seeds = {
                        {"V001", "14000", "Toyota", "Corolla", "2026", "Petrol", "Sedan:", "Personal", "New"},
                    };

                    for (String[] row : seeds) {
                        ps.setString(1, row[0]);
                        ps.setInt(2, Integer.parseInt(row[1]));
                        ps.setString(3, row[2]);
                        ps.setString(4, row[3]);
                        ps.setString(5, row[4]);
                        ps.setString(6, row[5]);
                        ps.setString(7, row[6]);
                        ps.setString(8, row[7]);
                        ps.setString(9, row[8]);
                        ps.executeUpdate();
                    }
                }
            }

            // 2. Check and insert 1 record into CUSTOMER
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM CUSTOMER")) {
                count = rs.getInt(1);
            }
            if (count == 0) {
                String sql = "INSERT INTO CUSTOMER (CustomerID, FirstName, LastName, Phone, City) "
                           + "VALUES (?, ?, ?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, "C001");
                    ps.setString(2, "Maya");
                    ps.setString(3, "Patel");
                    ps.setString(4, "908-555-0101");
                    ps.setString(5, "Edison");
                    ps.executeUpdate();
                }
            }

            // 3. Check and insert 1 record into SALE
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM SALE")) {
                count = rs.getInt(1);
            }
            if (count == 0) {
                String sql = "INSERT INTO SALE (SaleID, SaleDate, VehicleID, CustomerID, SalePrice) "
                           + "VALUES (?, ?, ?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, "S001");
                    ps.setString(2, "2026-09-11");
                    ps.setString(3, "V001");
                    ps.setString(4, "C001");
                    ps.setDouble(5, 14500.00);
                    ps.executeUpdate();
                }
            }

            // 4. Check and insert 1 record into EMPLOYEE
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM EMPLOYEE")) {
                count = rs.getInt(1);
            }
            if (count == 0) {
                String sql = "INSERT INTO EMPLOYEE (EmployeeID, FirstName, LastName) "
                           + "VALUES (?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, "E001");
                    ps.setString(2, "Marcos");
                    ps.setString(3, "Gonzalez");
                    ps.executeUpdate();
                }
            }
        }
    }
}
