import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CST204Retrieve {
    public static void main(String[] args) {
        try {
            CST204DatabaseSetup.ensureDatabase();

            try (Connection conn = DriverManager.getConnection(CST204DatabaseSetup.JDBC_URL)) {
                if (args.length == 0) {
                    displayAllVehicles(conn);
                    displayVehicleById(conn, "V001");
                }
                else{
                    searchByConditionAndPrice(conn, "New", 20000);
                }
            }

        } catch (SQLException ex) {
            System.err.println("Database error: " + ex.getMessage());
        }
    }

    public static void displayAllVehicles(Connection conn) throws SQLException {
        System.out.println("\nALL VEHICLES:");
        String sql = "SELECT VehicleID, Make, Model, Year, Price, FuelType, Chassis, Purpose, Condition FROM VEHICLE";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            boolean found = false;
            while (rs.next()) {
                found = true;
                printRow(rs);
            }
            if (!found) {
                System.out.println("No records found.");
            }
        }
    }

    public static void displayVehicleById(Connection conn, String vehicleId) throws SQLException {
        System.out.println("\nSEARCH BY ID (" + vehicleId + "):");
        String sql = "SELECT VehicleID, Make, Model, Year, Price, FuelType, Chassis, Purpose, Condition "
                   + "FROM VEHICLE WHERE VehicleID = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, vehicleId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    printRow(rs);
                } else {
                    System.out.println("No record found.");
                }
            }
        }
    }

    public static void searchByConditionAndPrice(Connection conn, String condition, int maxPrice) throws SQLException {
        System.out.println("\nSEARCH (" + condition + " vehicles under $" + maxPrice + "):");
        String sql = "SELECT VehicleID, Make, Model, Year, Price, FuelType, Chassis, Purpose, Condition "
                   + "FROM VEHICLE WHERE Condition = ? AND Price < ? ORDER BY Price";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, condition);
            ps.setInt(2, maxPrice);
            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    printRow(rs);
                }
                if (!found) {
                    System.out.println("No matching vehicles found.");
                }
            }
        }
    }

    private static void printRow(ResultSet rs) throws SQLException {
        System.out.println(
            rs.getString("VehicleID") + " | "
            + rs.getInt("Year") + " | " 
            + rs.getString("Make") + " | " 
            + rs.getString("Model") + " | $"
            + rs.getInt("Price") + " | "
            + rs.getString("FuelType") + " | "
            + rs.getString("Chassis") + " | "
            + rs.getString("Purpose") + " | "
            + rs.getString("Condition")
        );
    }
}