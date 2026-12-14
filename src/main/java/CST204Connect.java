import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Monday: connect and search vehicles through JDBC. */
public class CST204Connect {
    public static void main(String[] args) {
        try {
            CST204DatabaseSetup.ensureDatabase();

            // Connect to the database and search for used vehicles under $30,000.
            try (Connection conn = DriverManager.getConnection(CST204DatabaseSetup.JDBC_URL);
                 PreparedStatement ps = conn.prepareStatement(
                     "SELECT VehicleID, Make, Condition, Price FROM VEHICLE "
                     + "WHERE Condition = ? AND Price < ? ORDER BY Price")) {

                ps.setString(1, "Used");
                ps.setInt(2, 30000);
                
                System.out.println("Connected to CST Motors! Used vehicles under $30,000:");

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        System.out.printf("%s | %s | %s | $%,d%n",
                            rs.getString("VehicleID"),
                            rs.getString("Make"),
                            rs.getString("Condition"),
                            rs.getInt("Price"));
                    }
                }
            }
            
        } catch (SQLException ex) {
            System.err.println("Database error: " + ex.getMessage());
        }
    }
}
