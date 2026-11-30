import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Creates a fresh classroom practice database if one does not already exist. */
public final class CST204DatabaseSetup {
    public static final String DB_FILE = "CST204_Week13_Lab.db";
    public static final String JDBC_URL = "jdbc:sqlite:" + DB_FILE;

    private CST204DatabaseSetup() { }

    public static void ensureDatabase() throws SQLException {
        try (Connection conn = DriverManager.getConnection(JDBC_URL)) {
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS VEHICLE (
                        VehicleID TEXT PRIMARY KEY,
                        Model TEXT NOT NULL,
                        Condition TEXT NOT NULL,
                        Price INTEGER NOT NULL CHECK (Price > 0),
                        Availability TEXT NOT NULL
                            CHECK (Availability IN ('Available', 'Sold'))
                    )
                    """);
            }

            int count;
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM VEHICLE")) {
                count = rs.getInt(1);
            }

            if (count == 0) {
                String sql = "INSERT INTO VEHICLE (VehicleID, Model, Condition, Price, Availability) "
                           + "VALUES (?, ?, ?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    String[][] seeds = {
                        {"V101", "RAV4", "Used", "28000", "Available"},
                        {"V102", "Civic", "Used", "22000", "Available"},
                        {"V103", "Corolla", "New", "31000", "Available"}
                    };
                    for (String[] row : seeds) {
                        ps.setString(1, row[0]);
                        ps.setString(2, row[1]);
                        ps.setString(3, row[2]);
                        ps.setInt(4, Integer.parseInt(row[3]));
                        ps.setString(5, row[4]);
                        ps.executeUpdate();
                    }
                }
            }
        }
    }
}
