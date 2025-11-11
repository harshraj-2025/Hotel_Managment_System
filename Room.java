public class Room {
    private int roomNumber;
    private String type;
    private double pricePerNight;
    private boolean available;

    public Room(int roomNumber, String type, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.pricePerNight = pricePerNight;
        this.available = true;
    }

    public int getRoomNumber() { return roomNumber; }
    public String getType() { return type; }
    public double getPricePerNight() { return pricePerNight; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return String.format("%5d | %-10s | %8.2f | %s",
                roomNumber, type, pricePerNight, (available ? "Available" : "Booked"));
    }
}
