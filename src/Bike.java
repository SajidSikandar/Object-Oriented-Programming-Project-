public class Bike extends Vehicle {
    private static final int HOURLY_RATE = 20;

    public Bike(String vehicleNumber, String ownerName, int slotNumber) {
        super(vehicleNumber, ownerName, slotNumber);
        this.vehicleType = "Bike";
    }

    @Override
    public double calculateFee() { return getHoursParked() * HOURLY_RATE; }

    @Override
    public int getHourlyRate() { return HOURLY_RATE; }
}