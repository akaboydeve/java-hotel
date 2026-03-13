package hotelreservation.ui;

import hotelreservation.api.HotelResource;
import hotelreservation.model.IRoom;
import hotelreservation.model.Reservation;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class MainMenu {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("MM/dd/yyyy", Locale.US);

    private final HotelResource hotelResource = HotelResource.getInstance();
    private final Scanner scanner;

    public MainMenu(Scanner scanner) {
        DATE_FORMAT.setLenient(false);
        this.scanner = scanner;
    }

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\nMain Menu");
            System.out.println("1. Find and reserve a room");
            System.out.println("2. See my reservations");
            System.out.println("3. Create an account");
            System.out.println("4. Admin");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");

            String input = scanner.nextLine();
            try {
                switch (input) {
                    case "1":
                        findAndReserveRoom();
                        break;
                    case "2":
                        seeReservations();
                        break;
                    case "3":
                        createAccount();
                        break;
                    case "4":
                        new AdminMenu(scanner).start();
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
        System.out.println("Thanks for using Hotel Reservation Application.");
    }

    private void createAccount() {
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();

        hotelResource.createACustomer(email, firstName, lastName);
        System.out.println("Account created successfully.");
    }

    private void seeReservations() {
        System.out.print("Enter customer email: ");
        String email = scanner.nextLine();
        Collection<Reservation> reservations = hotelResource.getCustomersReservations(email);
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }
        reservations.forEach(System.out::println);
    }

    private void findAndReserveRoom() throws ParseException {
        System.out.print("Enter check-in date (MM/dd/yyyy): ");
        Date checkIn = DATE_FORMAT.parse(scanner.nextLine());
        System.out.print("Enter check-out date (MM/dd/yyyy): ");
        Date checkOut = DATE_FORMAT.parse(scanner.nextLine());

        Collection<IRoom> rooms = hotelResource.findRoom(checkIn, checkOut);
        if (rooms.isEmpty()) {
            System.out.println("No rooms available for selected dates.");
            Collection<IRoom> recommended = hotelResource.findRecommendedRoom(checkIn, checkOut);
            if (recommended.isEmpty()) {
                System.out.println("No recommended rooms available 7 days later.");
            } else {
                System.out.println("Recommended rooms (7 days later):");
                recommended.forEach(System.out::println);
            }
            return;
        }

        System.out.println("Available rooms:");
        rooms.forEach(System.out::println);
        System.out.print("Would you like to book a room? (y/n): ");
        if (!"y".equalsIgnoreCase(scanner.nextLine())) {
            return;
        }

        System.out.print("Enter your email: ");
        String email = scanner.nextLine();
        System.out.print("Enter room number: ");
        String roomNumber = scanner.nextLine();

        IRoom selectedRoom = hotelResource.getRoom(roomNumber);
        if (selectedRoom == null) {
            System.out.println("Room not found.");
            return;
        }

        hotelResource.bookARoom(email, selectedRoom, checkIn, checkOut);
        System.out.println("Reservation created successfully.");
    }
}
