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
            try (Connection conn = DriverManager.getConnection(CST204DatabaseSetup.JDBC_URL)) {
                String insert = "INSERT OR IGNORE INTO VEHICLE VALUES (?, ?, ?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(insert)) {
                    ps.setString(1, "V900");
                    ps.setString(2, "Accord");
                    ps.setString(3, "Used");
                    ps.setInt(4, 27000);
                    ps.setString(5, "Available");
                    System.out.println("CREATE: inserted " + ps.executeUpdate() + " row(s)");
                }

                displayVehicle(conn, "READ after INSERT");

                try (PreparedStatement ps = conn.prepareStatement(
                        "UPDATE VEHICLE SET Price = ? WHERE VehicleID = ?")) {
                    ps.setInt(1, 26000);
                    ps.setString(2, "V900");
                    System.out.println("UPDATE: changed " + ps.executeUpdate() + " row(s)");
                }
                displayVehicle(conn, "READ after UPDATE");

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

    private static void displayVehicle(Connection conn, String label) throws SQLException {
        System.out.println(label + ":");
        try (PreparedStatement ps = conn.prepareStatement(
                 "SELECT VehicleID, Model, Price FROM VEHICLE WHERE VehicleID = ?")) {
            ps.setString(1, "V900");
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.printf("  %s | %s | $%,d%n",
                        rs.getString("VehicleID"),
                        rs.getString("Model"),
                        rs.getInt("Price"));
                } else {
                    System.out.println("  No record found.");
                }
            }
        }
    }
}
