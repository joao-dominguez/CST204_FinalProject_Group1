import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Wednesday: create, read, update and delete a test vehicle. */
public class CST204CRUD {
    public static void main(String[] args) {
        try {
            CST204DatabaseSetup.ensureDatabase();
            
            // Modify Code to Match our Database Schema and Insert a Test Vehicle
            try (Connection conn = DriverManager.getConnection(CST204DatabaseSetup.JDBC_URL)) {
                // CREATE: Match all 9 columns in the VEHICLE schema
                String insert = "INSERT OR IGNORE INTO VEHICLE "
                              + "(VehicleID, Make, Model, Year, Price, FuelType, Chassis, Purpose, Condition) "
                              + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(insert)) {
                    ps.setString(1, "V900");      // VehicleID
                    ps.setString(2, "Honda");     // Make
                    ps.setString(3, "Accord");    // Model
                    ps.setInt(4, 2023);           // Year (must be > 1885)
                    ps.setDouble(5, 27000.00);    // Price (must be > 0)
                    ps.setString(6, "Petrol");    // FuelType
                    ps.setString(7, "Sedan");     // Chassis
                    ps.setString(8, "Personal");  // Purpose
                    ps.setString(9, "Used");      // Condition (NOT NULL)
                    System.out.println("CREATE: inserted " + ps.executeUpdate() + " row(s)");
                }

                displayVehicle(conn, "READ after INSERT");

                // UPDATE command
                try (PreparedStatement ps = conn.prepareStatement(
                        "UPDATE VEHICLE SET Price = ? WHERE VehicleID = ?")) {
                    ps.setDouble(1, 26000.00);
                    ps.setString(2, "V900");
                    System.out.println("UPDATE: changed " + ps.executeUpdate() + " row(s)");
                }
                displayVehicle(conn, "READ after UPDATE");

                // DELETE command
                try (PreparedStatement ps = conn.prepareStatement(
                        "DELETE FROM VEHICLE WHERE VehicleID = ?")) {
                    ps.setString(1, "V900");
                    System.out.println("DELETE: deleted " + ps.executeUpdate() + " row(s)");
                }
                displayVehicle(conn, "READ after DELETE");
            }
        } catch (SQLException ex) {
            System.err.println("Database error: " + ex.getMessage());
        }
    }

    // SELECT command to display the test vehicle
    private static void displayVehicle(Connection conn, String label) throws SQLException {
        System.out.println(label + ":");
        try (PreparedStatement ps = conn.prepareStatement(
                 "SELECT VehicleID, Year, Make, Model, Condition, Price FROM VEHICLE WHERE VehicleID = ?")) {
            ps.setString(1, "V900");
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.printf("  %s | %d %s %s (%s) | $%,.2f%n",
                        rs.getString("VehicleID"),
                        rs.getInt("Year"),
                        rs.getString("Make"),
                        rs.getString("Model"),
                        rs.getString("Condition"),
                        rs.getDouble("Price"));
                } else {
                    System.out.println("  No record found.");
                }
            }
        }
    }
}
