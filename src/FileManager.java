import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private static final String ADMIN_FILE = "admin.txt";
    private static final String VEHICLE_FILE = "vehicles.txt";
    private static final String REVENUE_FILE = "revenue.txt";

    // Loads admin credentials. If file doesn't exist, it creates default credentials.
    public static String[] loadAdminCredentials() {
        File file = new File(ADMIN_FILE);
        if (!file.exists()) {
            // Default setup: ID is 'admin', Password is 'admin123'
            return new String[]{"admin", "admin123"};
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine();
            if (line != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    return parts;
                }
            }
        } catch (IOException e) {
            System.out.println("   Error reading admin credentials. Using defaults.");
        }
        return new String[]{"admin", "admin123"};
    }

    // Appends a new vehicle record when a vehicle enters
    public static void saveVehicleRecord(Vehicle vehicle) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(VEHICLE_FILE, true))) {
            bw.write(vehicle.toFileString());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("   System error: Could not save vehicle record to disk.");
        }
    }

    // Updates an existing vehicle record with exit times and final fees upon removal
    public static void updateVehicleRecord(Vehicle targetVehicle) {
        List<String> records = new ArrayList<>();
        File file = new File(VEHICLE_FILE);

        if (!file.exists()) return;

        // Read all existing logs
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                // If this line belongs to our target vehicle and is marked "Still Parked"
                if (parts.length > 0 && parts[0].equalsIgnoreCase(targetVehicle.getVehicleNumber()) && line.contains("Still Parked")) {
                    records.add(targetVehicle.toFileString()); // Swap with updated structural line
                } else {
                    records.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("  ⚠ System error: Could not process tracking logs.");
        }

        // Write the records back out cleanly
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, false))) {
            for (String record : records) {
                bw.write(record);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("  ⚠ System error: Database rewrite failed.");
        }
    }

    // Appends single payment transactional logs to record system revenue histories
    public static void saveRevenueReport(String date, double fee) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(REVENUE_FILE, true))) {
            bw.write(date + "," + fee);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("  ⚠ System error: Revenue data tracking failed.");
        }
    }

    // Pulls sequential historical collection lists back into dynamic storage matrices
    public static List<String> loadRevenueReports() {
        List<String> records = new ArrayList<>();
        File file = new File(REVENUE_FILE);

        if (!file.exists()) return records;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                records.add(line);
            }
        } catch (IOException e) {
            System.out.println("  ⚠ System error: Operational metric collections failed to load.");
        }
        return records;
    }
}