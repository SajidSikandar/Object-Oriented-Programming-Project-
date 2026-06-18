public class ParkingSlot {
    private int slotNumber;
    private boolean occupiedStatus;

    public ParkingSlot(int slotNumber) {
        this.slotNumber = slotNumber;
        this.occupiedStatus = false;
    }

    public void assignSlot() {
        if (!occupiedStatus) {
            occupiedStatus = true;
            System.out.println("  ✔ Slot " + slotNumber + " assigned successfully.");
        } else {
            System.out.println("  ✘ Slot " + slotNumber + " is already occupied.");
        }
    }

    public void freeSlot() {
        occupiedStatus = false;
        System.out.println("  ✔ Slot " + slotNumber + " is now free.");
    }

    public int getSlotNumber()     { return slotNumber; }
    public boolean isOccupied()    { return occupiedStatus; }
    public void setOccupied(boolean status) { occupiedStatus = status; }
}