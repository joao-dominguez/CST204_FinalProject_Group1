import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Friday: experience an actually read-only SQLite connection. */
public class CST204ReadOnly {
    public static void main(String[] args) {
        try {
            CST204DatabaseSetup.ensureDatabase();
            String readOnlyUrl = "jdbc:sqlite:file:" + CST204DatabaseSetup.DB_FILE + "?mode=ro";
            
            try (Connection conn = DriverManager.getConnection(readOnlyUrl);
                 Statement stmt = conn.createStatement()) {
                
                // Print the count of vehicles in our table.
                try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM VEHICLE")) {
                    System.out.println("SELECT allowed. Vehicle count: " + rs.getInt(1));
                }

                // Attempt to update a record with read-only permissions.
                try {
                    stmt.executeUpdate(
                        "UPDATE VEHICLE SET Price = 1 WHERE VehicleID = 'V101'");
                    System.out.println("Unexpected: update succeeded.");
                } catch (SQLException blocked) {
                    System.out.println("UPDATE blocked on read-only connection: "
                        + blocked.getMessage());
                }
            }

        } catch (SQLException ex) {
            System.err.println("Database error: " + ex.getMessage());
        }
    }
}
