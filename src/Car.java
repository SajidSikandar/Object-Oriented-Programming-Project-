public class Car extends Vehicle {
    private static final int HOURLY_RATE = 50;

    public Car(String vehicleNumber, String ownerName, int slotNumber) {
        super(vehicleNumber, ownerName, slotNumber);
        this.vehicleType = "Car";
    }

    @Override
    public double calculateFee() { return getHoursParked() * HOURLY_RATE; }

    @Override
    public int getHourlyRate() { return HOURLY_RATE; }
}