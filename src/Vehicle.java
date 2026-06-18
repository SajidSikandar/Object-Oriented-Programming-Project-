import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public abstract class Vehicle {
    protected String vehicleNumber;
    protected String ownerName;
    protected String vehicleType;
    protected LocalDateTime entryTime;
    protected LocalDateTime exitTime;
    protected int slotNumber;

    public Vehicle(String vehicleNumber, String ownerName, int slotNumber) {
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
        this.slotNumber = slotNumber;
        this.entryTime = LocalDateTime.now();
        this.exitTime = null;
    }

    public abstract double calculateFee();
    public abstract int getHourlyRate();

    public void displayDetails() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println("┌─────────────────────────────────────────────┐");
        System.out.println("│           VEHICLE DETAILS                   │");
        System.out.println("├─────────────────────────────────────────────┤");
        System.out.printf("│  Slot No      : %-28s│%n", slotNumber);
        System.out.printf("│  Vehicle No   : %-28s│%n", vehicleNumber);
        System.out.printf("│  Owner Name   : %-28s│%n", ownerName);
        System.out.printf("│  Vehicle Type : %-28s│%n", vehicleType);
        System.out.printf("│  Entry Time   : %-28s│%n", entryTime.format(fmt));
        if (exitTime != null) {
            System.out.printf("│  Exit Time    : %-28s│%n", exitTime.format(fmt));
            System.out.printf("│  Hours Parked : %-28s│%n", String.format("%.2f hrs", getHoursParked()));
            System.out.printf("│  Fee          : Rs. %-24s│%n", String.format("%.2f", calculateFee()));
        }
        System.out.println("└─────────────────────────────────────────────┘");
    }

    public double getHoursParked() {
        LocalDateTime end = (exitTime != null) ? exitTime : LocalDateTime.now();
        long minutes = ChronoUnit.MINUTES.between(entryTime, end);
        return Math.max(1, (double) minutes / 60);
    }

    public String getVehicleNumber() { return vehicleNumber; }
    public String getOwnerName()     { return ownerName; }
    public String getVehicleType()   { return vehicleType; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime()  { return exitTime; }
    public int getSlotNumber()       { return slotNumber; }

    public void setExitTime(LocalDateTime exitTime) { this.exitTime = exitTime; }

    public String toFileString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String exit = (exitTime != null) ? exitTime.format(fmt) : "Still Parked";
        return vehicleNumber + "," + ownerName + "," + vehicleType + ","
                + entryTime.format(fmt) + "," + exit + "," + String.format("%.2f", calculateFee())
                + "," + slotNumber;
    }
}