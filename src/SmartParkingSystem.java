import java.util.Scanner;

public class SmartParkingSystem {

    static Scanner scanner = new Scanner(System.in);
    static boolean isLoggedIn = false;
    static Admin admin;
    static ParkingManager manager;

    public static void main(String[] args) {
        // Load admin credentials from file
        String[] creds = FileManager.loadAdminCredentials();
        admin = new Admin(creds[0], creds[1]);
        manager = new ParkingManager();

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║      SMART PARKING MANAGEMENT SYSTEM         ║");
        System.out.println("║              Welcome!                        ║");
        System.out.println("╚══════════════════════════════════════════════╝");


        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("  Enter choice: ");

            switch (choice) {
                case 1: adminLogin();           break;
                case 2: parkVehicle();          break;
                case 3: removeVehicle();        break;
                case 4: searchVehicle();        break;
                case 5: displayParked();        break;
                case 6: displaySlots();         break;
                case 7: revenueReport();        break;
                case 8: logout();               break;
                case 9:
                    System.out.println("\n  Thank you for using Smart Parking System. Goodbye!\n");
                    running = false;
                    break;
                default:
                    System.out.println("  ✘ Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    static void displayMenu() {
        System.out.println("\n  ══════════════════════════════════════════");
        System.out.println("               MAIN MENU");
        System.out.println("  ══════════════════════════════════════════");
        System.out.println("  1.  Admin Login");
        System.out.println("  2.  Park Vehicle");
        System.out.println("  3.  Remove Vehicle");
        System.out.println("  4.  Search Vehicle");
        System.out.println("  5.  Display Parked Vehicles");
        System.out.println("  6.  Display Available Slots");
        System.out.println("  7.  Daily Revenue Report");
        System.out.println("  8.  Logout");
        System.out.println("  9.  Exit");
        System.out.println("  ══════════════════════════════════════════");
        System.out.println("  Status: " + (isLoggedIn ? "✔ Logged In as [" + admin.getAdminId() + "]" : "✘ Not Logged In"));
    }

    static void adminLogin() {
        if (isLoggedIn) {
            System.out.println("  ✔ Already logged in.");
            return;
        }
        System.out.print("  Enter Admin ID   : ");
        String id = scanner.nextLine().trim();
        System.out.print("  Enter Password   : ");
        String pw = scanner.nextLine().trim();

        if (admin.login(id, pw)) {
            isLoggedIn = true;
            System.out.println("  ✔ Login successful! Welcome, " + id + ".");
        } else {
            System.out.println("  ✘ Invalid credentials. Access denied.");
        }
    }

    static void requireLogin() {
        if (!isLoggedIn) {
            System.out.println("  ✘ Access Denied. Please login first (Option 1).");
        }
    }

    static void parkVehicle() {
        if (!isLoggedIn) { requireLogin(); return; }
        System.out.println("\n  ── Park a Vehicle ──");
        System.out.print("  Vehicle Number : ");
        String num = scanner.nextLine().trim().toUpperCase();
        System.out.print("  Owner Name     : ");
        String owner = scanner.nextLine().trim();
        System.out.println("  Vehicle Type   : 1. Bike  2. Car  3. Van");
        int t = getIntInput("  Choose type    : ");
        String type;
        switch (t) {
            case 1: type = "bike"; break;
            case 2: type = "car";  break;
            case 3: type = "van";  break;
            default:
                System.out.println("  ✘ Invalid choice.");
                return;
        }
        manager.parkVehicle(num, owner, type);
    }

    static void removeVehicle() {
        if (!isLoggedIn) { requireLogin(); return; }
        System.out.print("\n  Enter Vehicle Number to remove: ");
        String num = scanner.nextLine().trim().toUpperCase();
        manager.removeVehicle(num);
    }

    static void searchVehicle() {
        if (!isLoggedIn) { requireLogin(); return; }
        System.out.print("\n  Enter Vehicle Number or Owner Name: ");
        String query = scanner.nextLine().trim();
        manager.searchVehicle(query);
    }

    static void displayParked() {
        if (!isLoggedIn) { requireLogin(); return; }
        manager.displayParkedVehicles();
    }

    static void displaySlots() {
        if (!isLoggedIn) { requireLogin(); return; }
        manager.displayAvailableSlots();
    }

    static void revenueReport() {
        if (!isLoggedIn) { requireLogin(); return; }
        manager.dailyRevenueReport();
    }

    static void logout() {
        if (!isLoggedIn) {
            System.out.println("  ✘ Not currently logged in.");
            return;
        }
        isLoggedIn = false;
        System.out.println("  ✔ Logged out successfully.");
    }

    static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  ✘ Please enter a valid number.");
            }
        }
    }
}