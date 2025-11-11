import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Hotel hotel = new Hotel();
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String line = scanner.nextLine();
            int choice = -1;
            try { choice = Integer.parseInt(line.trim()); } catch (Exception e) { choice = -1; }

            switch (choice) {
                case 1:
                    addCustomerAndBook(scanner, hotel);
                    break;
                case 2:
                    hotel.displayAvailableRooms();
                    break;
                case 3:
                    hotel.displayAllBookings();
                    break;
                case 4:
                    checkout(scanner, hotel);
                    break;
                case 5:
                    searchCustomer(scanner, hotel);
                    break;
                case 6:
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please enter a number between 1 and 6.");
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("========== Hotel Management System ==========");
        System.out.println("1. Add new customer and book room");
        System.out.println("2. Display available rooms");
        System.out.println("3. Display all bookings");
        System.out.println("4. Checkout (mark room as available)");
        System.out.println("5. Search customer by name or room number");
        System.out.println("6. Exit");
        System.out.println("=============================================");
    }

    private static void addCustomerAndBook(Scanner scanner, Hotel hotel) {
        System.out.println("-- Add Customer --");
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Phone: ");
        String phone = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        Customer customer = hotel.addCustomer(name, phone, email);
        System.out.println("Customer added: " + customer);

        List<Room> available = hotel.getAvailableRooms();
        if (available.isEmpty()) {
            System.out.println("No rooms available for booking.");
            return;
        }

        System.out.println("-- Available Rooms --");
        hotel.displayAvailableRooms();
        System.out.print("Enter room number to book: ");
        int roomNumber = readInteger(scanner);
        System.out.print("Enter number of nights: ");
        int nights = readInteger(scanner);

        Booking booking = hotel.bookRoom(roomNumber, customer, nights);
        if (booking == null) {
            System.out.println("Booking failed. Room may not exist or is already booked.");
        } else {
            System.out.println("Booking successful:");
            System.out.println(booking);
        }
    }

    private static void checkout(Scanner scanner, Hotel hotel) {
        System.out.print("Enter room number to checkout: ");
        int roomNumber = readInteger(scanner);
        boolean ok = hotel.checkoutByRoom(roomNumber);
        if (ok) System.out.println("Checkout completed. Room " + roomNumber + " is now available.");
        else System.out.println("No active booking found for room " + roomNumber + ".");
    }

    private static void searchCustomer(Scanner scanner, Hotel hotel) {
        System.out.println("Search by: 1) Name  2) Room number");
        System.out.print("Choose 1 or 2: ");
        int opt = readInteger(scanner);
        if (opt == 1) {
            System.out.print("Enter (part of) customer name: ");
            String name = scanner.nextLine().trim();
            List<Customer> results = hotel.searchCustomerByName(name);
            if (results.isEmpty()) System.out.println("No customers found with that name.");
            else {
                System.out.println("Matches:");
                for (Customer c : results) System.out.println(c);
            }
        } else if (opt == 2) {
            System.out.print("Enter room number: ");
            int roomNumber = readInteger(scanner);
            Booking b = hotel.searchBookingByRoom(roomNumber);
            if (b == null) System.out.println("No active booking found for room " + roomNumber + ".");
            else System.out.println("Booking found: " + b + " | Customer details: " + b.getCustomer());
        } else {
            System.out.println("Invalid search option.");
        }
    }

    private static int readInteger(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
