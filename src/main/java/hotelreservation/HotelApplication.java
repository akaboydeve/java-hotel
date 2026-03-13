package hotelreservation;

import hotelreservation.model.FreeRoom;
import hotelreservation.model.Room;
import hotelreservation.model.RoomType;
import hotelreservation.ui.MainMenu;
import hotelreservation.api.AdminResource;

import java.util.Arrays;
import java.util.Scanner;

public class HotelApplication {
    public static void main(String[] args) {
        seedRooms();
        try (Scanner scanner = new Scanner(System.in)) {
            new MainMenu(scanner).start();
        }
    }

    private static void seedRooms() {
        AdminResource adminResource = AdminResource.getInstance();
        adminResource.addRoom(Arrays.asList(
                new Room("101", 100.0, RoomType.SINGLE),
                new Room("102", 150.0, RoomType.DOUBLE),
                new FreeRoom("103", RoomType.SINGLE)
        ));
    }
}
