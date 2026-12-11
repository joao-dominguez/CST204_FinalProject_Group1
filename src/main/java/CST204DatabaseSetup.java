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
        try (Connection conn = DriverManager.getConnection(JDBC_URL)) {
            System.out.println("Create VEHICLE table if it does not already exist. Changed made by Joao Dominguez.");
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS VEHICLE (
                        VehicleID TEXT PRIMARY KEY,
                        Make TEXT NOT NULL,
                        Model TEXT NOT NULL,
                        Year INTEGER NOT NULL CHECK (Year > 1885),
                        Price INTEGER NOT NULL CHECK (Price > 0),
                        FuelType TEXT,
                        Chassis TEXT,
                        Purpose TEXT,
                        Condition TEXT NOT NULL
                    );
                    
            """);
            }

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
        }
    }
}
