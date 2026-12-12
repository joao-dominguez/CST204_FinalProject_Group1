import java.sql.SQLException;
import java.util.Scanner;

/** Interactive menu launcher for the NEXTGEAR Dealership JDBC exercises. */
public class CST204Application {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("==============================================");
        System.out.println("   Welcome to NEXTGEAR Dealership");
        System.out.println("==============================================");

        while (running) {
            System.out.println("\nSelect an option to run:");
            System.out.println("  1. Initialize / Verify Database (CST204DatabaseSetup)");
            System.out.println("  2. Search Used Vehicles < $30,000 (CST204Connect)");
            System.out.println("  3. Run CRUD Operations Demo (CST204CRUD)");
            System.out.println("  4. Test Read-Only Connection (CST204ReadOnly)");
            System.out.println("  5. Exit");
            System.out.print("Enter your choice (1-5): ");

            String choice = scanner.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "1":
                    try {
                        CST204DatabaseSetup.ensureDatabase();
                        System.out.println("Database setup check complete.");
                    } catch (SQLException ex) {
                        System.err.println("Database setup error: " + ex.getMessage());
                    }
                    break;

                case "2":
                    CST204Connect.main(new String[0]);
                    break;

                case "3":
                    CST204CRUD.main(new String[0]);
                    break;

                case "4":
                    CST204ReadOnly.main(new String[0]);
                    System.out.println("\n--- Summary of Attempted Row Changes (CST204ReadOnly) ---");
                    System.out.println("  * BLOCKED UPDATE: Attempted to update VehicleID 'V101' price to $1, but failed due to read-only mode.");
                    break;

                case "5":
                    System.out.println("Exiting NEXTGEAR Dealership Application. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                    break;
            }
        }

        scanner.close();
    }
}
