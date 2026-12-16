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

        System.out.println("\nUser: Admin");
            
        while (running) {
            // 1 User's application options
            System.out.println("\nSelect an option to run:");
            System.out.println("  1. Read-Only Database Connection.");
            System.out.println("  2. Search Vechicles by Condition and Price.");
            System.out.println("  3. Update and Delete a Test Vehicle.");
            System.out.println("  4. Read-Only Database Connection.");
            System.out.println("  5. Exit");
            System.out.print("Enter your choice (1-5): ");

            String choice = scanner.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "1":
                    CST204Retrieve.main(new String[0]); // Read Table Entities
                    break;

                case "2":
                    CST204Connect.main(new String[0]); // Search Used Vehicles < $30,000
                    CST204Retrieve.main(new String[1]); // Search New Vehicles < $20,000
                    break;

                case "3":
                    CST204CRUD.main(new String[0]); // Update and Delete a Test Vehicle
                    break;

                case "4":
                    CST204ReadOnly.main(new String[0]); // Read-only Option
                    break;

                case "5":
                    System.out.println("Exiting NEXTGEAR Dealership Application. Goodbye!"); // Exit the application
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

