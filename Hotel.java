import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Hotel {
    private List<Room> rooms;
    private HashMap<Integer, Customer> customers;
    private List<Booking> bookings;
    private int nextCustomerId = 1;
    private int nextBookingId = 1;

    public Hotel() {
        rooms = new ArrayList<>();
        customers = new HashMap<>();
        bookings = new ArrayList<>();
        seedRooms();
    }

    private void seedRooms() {
        // Sample rooms
        rooms.add(new Room(101, "Single", 50));
        rooms.add(new Room(102, "Single", 50));
        rooms.add(new Room(103, "Single", 55));
        rooms.add(new Room(201, "Double", 80));
        rooms.add(new Room(202, "Double", 85));
        rooms.add(new Room(301, "Suite", 150));
        rooms.add(new Room(302, "Suite", 180));
    }

    public Customer addCustomer(String name, String phone, String email) {
        Customer c = new Customer(nextCustomerId++, name, phone, email);
        customers.put(c.getId(), c);
        return c;
    }

    public List<Room> getRooms() { return rooms; }

    public List<Room> getAvailableRooms() {
        List<Room> available = new ArrayList<>();
        for (Room r : rooms) if (r.isAvailable()) available.add(r);
        return available;
    }

    public void displayAvailableRooms() {
        System.out.println("Room  | Type       |   Price  | Status");
        System.out.println("------+------------+----------+---------");
        for (Room r : rooms) {
            if (r.isAvailable()) System.out.println(r);
        }
    }

    public Booking bookRoom(int roomNumber, Customer customer, int nights) {
        Room room = findRoom(roomNumber);
        if (room == null) return null;
        if (!room.isAvailable()) return null;
        room.setAvailable(false);
        Booking booking = new Booking(nextBookingId++, customer, room, nights);
        bookings.add(booking);
        return booking;
    }

    private Room findRoom(int roomNumber) {
        for (Room r : rooms) if (r.getRoomNumber() == roomNumber) return r;
        return null;
    }

    public void displayAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        System.out.println("All Bookings:");
        System.out.println("-----------------------------------------------");
        for (Booking b : bookings) {
            System.out.println(b);
        }
    }

    public boolean checkoutByRoom(int roomNumber) {
        Booking found = null;
        for (Booking b : bookings) {
            if (b.getRoom().getRoomNumber() == roomNumber && !b.isCheckedOut()) {
                found = b;
                break;
            }
        }
        if (found == null) return false;
        found.setCheckedOut(true);
        found.getRoom().setAvailable(true);
        return true;
    }

    public List<Customer> searchCustomerByName(String name) {
        List<Customer> results = new ArrayList<>();
        String q = name.toLowerCase();
        for (Customer c : customers.values()) {
            if (c.getName().toLowerCase().contains(q)) results.add(c);
        }
        return results;
    }

    public Booking searchBookingByRoom(int roomNumber) {
        for (Booking b : bookings) {
            if (b.getRoom().getRoomNumber() == roomNumber && !b.isCheckedOut()) return b;
        }
        return null;
    }

    public Customer getCustomerById(int id) { return customers.get(id); }
}
