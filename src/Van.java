public class Van extends Vehicle {
    private static final int HOURLY_RATE = 100;

    public Van(String vehicleNumber, String ownerName, int slotNumber) {
        super(vehicleNumber, ownerName, slotNumber);
        this.vehicleType = "Van";
    }

    @Override
    public double calculateFee() { return getHoursParked() * HOURLY_RATE; }

    @Override
    public int getHourlyRate() { return HOURLY_RATE; }
}