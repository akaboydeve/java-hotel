package hotelreservation.ui;

import hotelreservation.api.AdminResource;
import hotelreservation.model.FreeRoom;
import hotelreservation.model.IRoom;
import hotelreservation.model.Room;
import hotelreservation.model.RoomType;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class AdminMenu {
    private final AdminResource adminResource = AdminResource.getInstance();
    private final Scanner scanner;

    public AdminMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\nAdmin Menu");
            System.out.println("1. See all customers");
            System.out.println("2. See all rooms");
            System.out.println("3. See all reservations");
            System.out.println("4. Add a room");
            System.out.println("5. Back to main menu");
            System.out.print("Select an option: ");

            String input = scanner.nextLine();
            try {
                switch (input) {
                    case "1":
                        printCollection(adminResource.getAllCustomers());
                        break;
                    case "2":
                        printCollection(adminResource.getAllRooms());
                        break;
                    case "3":
                        adminResource.displayAllReservations();
                        break;
                    case "4":
                        addRooms();
                        break;
                    case "5":
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid menu option.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input: " + e.getMessage());
            }
        }
    }

    private void addRooms() {
        List<IRoom> rooms = new ArrayList<>();
        boolean adding = true;
        while (adding) {
            System.out.print("Room Number: ");
            String roomNumber = scanner.nextLine();
            System.out.print("Price: ");
            double price = Double.parseDouble(scanner.nextLine());
            System.out.print("Room Type (SINGLE/DOUBLE): ");
            RoomType roomType = RoomType.valueOf(scanner.nextLine().trim().toUpperCase(Locale.US));

            IRoom room = Double.compare(price, 0.0) == 0
                    ? new FreeRoom(roomNumber, roomType)
                    : new Room(roomNumber, price, roomType);
            rooms.add(room);

            System.out.print("Add another room? (y/n): ");
            adding = "y".equalsIgnoreCase(scanner.nextLine());
        }

        adminResource.addRoom(rooms);
        System.out.println("Rooms added successfully.");
    }

    private void printCollection(Collection<?> items) {
        if (items.isEmpty()) {
            System.out.println("No data found.");
            return;
        }
        items.forEach(System.out::println);
    }
}
