import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ParkingManager {
    private static final int TOTAL_SLOTS = 10;
    private ArrayList<ParkingSlot> slots;
    private ArrayList<Vehicle> parkedVehicles;

    public ParkingManager() {
        slots = new ArrayList<>();
        parkedVehicles = new ArrayList<>();
        for (int i = 1; i <= TOTAL_SLOTS; i++) {
            slots.add(new ParkingSlot(i));
        }
    }

    public void parkVehicle(String vehicleNumber, String ownerName, String type) {
        for (Vehicle v : parkedVehicles) {
            if (v.getVehicleNumber().equalsIgnoreCase(vehicleNumber)) {
                System.out.println("  ✘ Vehicle " + vehicleNumber + " is already parked!");
                return;
            }
        }

        ParkingSlot freeSlot = getAvailableSlot();
        if (freeSlot == null) {
            System.out.println("  ✘ FULL PARKING ALERT! No slots available.");
            return;
        }

        Vehicle vehicle;
        switch (type.toLowerCase()) {
            case "bike": vehicle = new Bike(vehicleNumber, ownerName, freeSlot.getSlotNumber()); break;
            case "car":  vehicle = new Car(vehicleNumber, ownerName, freeSlot.getSlotNumber());  break;
            case "van":  vehicle = new Van(vehicleNumber, ownerName, freeSlot.getSlotNumber());  break;
            default:
                System.out.println("  ✘ Invalid vehicle type. Use: bike, car, van");
                return;
        }

        freeSlot.assignSlot();
        parkedVehicles.add(vehicle);
        FileManager.saveVehicleRecord(vehicle);
        generateTicket(vehicle);
        checkFullParking();
    }

    public double removeVehicle(String vehicleNumber) {
        Vehicle target = null;
        for (Vehicle v : parkedVehicles) {
            if (v.getVehicleNumber().equalsIgnoreCase(vehicleNumber)) {
                target = v;
                break;
            }
        }
        if (target == null) {
            System.out.println("  ✘ Vehicle " + vehicleNumber + " not found in parking.");
            return 0;
        }

        target.setExitTime(LocalDateTime.now());
        double fee = target.calculateFee();

        for (ParkingSlot s : slots) {
            if (s.getSlotNumber() == target.getSlotNumber()) {
                s.freeSlot();
                break;
            }
        }

        parkedVehicles.remove(target);
        FileManager.updateVehicleRecord(target);

        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        FileManager.saveRevenueReport(today, fee);

        System.out.println("\n  ══════════════ PAYMENT RECEIPT ══════════════");
        target.displayDetails();
        System.out.printf("  Total Fee Charged: Rs. %.2f%n", fee);
        System.out.println("  ═════════════════════════════════════════════\n");
        return fee;
    }

    public void searchVehicle(String query) {
        boolean found = false;
        System.out.println("\n  Search Results for: \"" + query + "\"");
        for (Vehicle v : parkedVehicles) {
            if (v.getVehicleNumber().equalsIgnoreCase(query) ||
                    v.getOwnerName().toLowerCase().contains(query.toLowerCase())) {
                v.displayDetails();
                found = true;
            }
        }
        if (!found) System.out.println("  ✘ No vehicle found matching: " + query);
    }

    public void displayParkedVehicles() {
        if (parkedVehicles.isEmpty()) {
            System.out.println("  No vehicles currently parked.");
            return;
        }
        System.out.println("\n  ══════════ CURRENTLY PARKED VEHICLES ══════════");
        System.out.printf("  %-6s %-12s %-15s %-8s %-10s%n", "Slot", "Veh. No.", "Owner", "Type", "Hrs Parked");
        System.out.println("  ──────────────────────────────────────────────");
        for (Vehicle v : parkedVehicles) {
            System.out.printf("  %-6d %-12s %-15s %-8s %-10.1f%n",
                    v.getSlotNumber(), v.getVehicleNumber(),
                    v.getOwnerName(), v.getVehicleType(), v.getHoursParked());
        }
        System.out.println("  ═══════════════════════════════════════════════");
        System.out.println("  Total Parked: " + parkedVehicles.size());
    }

    public void displayAvailableSlots() {
        System.out.println("\n  ════════ PARKING SLOT STATUS ════════");
        for (ParkingSlot s : slots) {
            String status = s.isOccupied() ? "[ OCCUPIED ]" : "[  FREE     ]";
            System.out.println("  Slot " + s.getSlotNumber() + "  " + status);
        }
        System.out.println("  ══════════════════════════════════════");
        System.out.println("  Available: " + getAvailableCount() + " / " + TOTAL_SLOTS);
    }

    public void dailyRevenueReport() {
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        List<String> records = FileManager.loadRevenueReports();
        double total = 0;
        int count = 0;
        System.out.println("\n  ════════ DAILY REVENUE REPORT [" + today + "] ════════");
        for (String record : records) {
            String[] parts = record.split(",");
            if (parts.length >= 2 && parts[0].equals(today)) {
                total += Double.parseDouble(parts[1]);
                count++;
            }
        }
        System.out.printf("  Vehicles Processed : %d%n", count);
        System.out.printf("  Total Revenue      : Rs. %.2f%n", total);
        System.out.println("  ═══════════════════════════════════════════════");
    }
    private void generateTicket(Vehicle v) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        // Convert all dynamic variables into clean Strings first
        int ticketNum = v.getSlotNumber() * 100 + (int)(Math.random() * 99);
        String ticketStr = String.format("TKT-%04d", ticketNum);
        String slotStr   = String.valueOf(v.getSlotNumber());
        String numStr    = v.getVehicleNumber();
        String ownerStr  = v.getOwnerName();
        String typeStr   = v.getVehicleType();
        String rateStr   = "Rs." + v.getHourlyRate() + "/hour";
        String timeStr   = v.getEntryTime().format(fmt);

        // Perfectly aligned console print block
        System.out.println("\n  ╔══════════════════════════════════════════╗");
        System.out.println("  ║        SMART PARKING SYSTEM TICKET       ║");
        System.out.println("  ╠══════════════════════════════════════════╣");
        System.out.printf("  ║  Ticket No   : %-25s ║%n", ticketStr);
        System.out.printf("  ║  Slot No     : %-25s ║%n", slotStr);
        System.out.printf("  ║  Vehicle No  : %-25s ║%n", numStr);
        System.out.printf("  ║  Owner       : %-25s ║%n", ownerStr);
        System.out.printf("  ║  Type        : %-25s ║%n", typeStr);
        System.out.printf("  ║  Rate        : %-25s ║%n", rateStr);
        System.out.printf("  ║  Entry Time  : %-25s ║%n", timeStr);
        System.out.println("  ╠══════════════════════════════════════════╣");
        System.out.println("  ║   Please keep this ticket safe.          ║");
        System.out.println("  ╚══════════════════════════════════════════╝\n");
    }
    private ParkingSlot getAvailableSlot() {
        for (ParkingSlot s : slots) {
            if (!s.isOccupied()) return s;
        }
        return null;
    }

    private int getAvailableCount() {
        int count = 0;
        for (ParkingSlot s : slots) if (!s.isOccupied()) count++;
        return count;
    }

    private void checkFullParking() {
        if (getAvailableCount() == 0) {
            System.out.println("  ⚠ ALERT: Parking is now FULL! No more vehicles can enter.");
        }
    }
}