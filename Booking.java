public class Booking {
    private int bookingId;
    private Customer customer;
    private Room room;
    private int nights;
    private double totalPrice;
    private boolean checkedOut;

    public Booking(int bookingId, Customer customer, Room room, int nights) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.nights = nights;
        this.totalPrice = room.getPricePerNight() * nights;
        this.checkedOut = false;
    }

    public int getBookingId() { return bookingId; }
    public Customer getCustomer() { return customer; }
    public Room getRoom() { return room; }
    public int getNights() { return nights; }
    public double getTotalPrice() { return totalPrice; }
    public boolean isCheckedOut() { return checkedOut; }

    public void setCheckedOut(boolean checkedOut) { this.checkedOut = checkedOut; }

    @Override
    public String toString() {
        return String.format("Booking:%3d | Room:%3d | %-20s | Nights:%2d | Total: $%6.2f | %s",
                bookingId, room.getRoomNumber(), customer.getName(), nights, totalPrice,
                (checkedOut ? "Checked-out" : "Active"));
    }
}
