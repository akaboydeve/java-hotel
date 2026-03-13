package hotelreservation.service;

import hotelreservation.model.Customer;
import hotelreservation.model.IRoom;
import hotelreservation.model.Reservation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReservationService {
    private static final ReservationService INSTANCE = new ReservationService();

    private final Map<String, IRoom> rooms = new HashMap<>();
    private final List<Reservation> reservations = new ArrayList<>();

    private ReservationService() {
    }

    public static ReservationService getInstance() {
        return INSTANCE;
    }

    public void addRoom(IRoom room) {
        if (room == null) {
            throw new IllegalArgumentException("Room cannot be null");
        }
        String roomNumber = room.getRoomNumber();
        if (rooms.containsKey(roomNumber)) {
            throw new IllegalArgumentException("Duplicate room number: " + roomNumber);
        }
        rooms.put(roomNumber, room);
    }

    public IRoom getARoom(String roomId) {
        return rooms.get(roomId);
    }

    public Reservation reserveRoom(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {
        validateDateRange(checkInDate, checkOutDate);
        if (customer == null || room == null) {
            throw new IllegalArgumentException("Customer and room are required");
        }
        if (isRoomBooked(room, checkInDate, checkOutDate)) {
            throw new IllegalStateException("Room is not available for selected dates");
        }
        Reservation reservation = new Reservation(customer, room, checkInDate, checkOutDate);
        reservations.add(reservation);
        return reservation;
    }

    public Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate) {
        validateDateRange(checkInDate, checkOutDate);
        return rooms.values().stream()
                .filter(room -> !isRoomBooked(room, checkInDate, checkOutDate))
                .collect(Collectors.toList());
    }

    public Collection<IRoom> findRecommendedRooms(Date checkInDate, Date checkOutDate, int daysLater) {
        Date shiftedIn = new Date(checkInDate.getTime() + daysLater * 24L * 60 * 60 * 1000);
        Date shiftedOut = new Date(checkOutDate.getTime() + daysLater * 24L * 60 * 60 * 1000);
        return findRooms(shiftedIn, shiftedOut);
    }

    public Collection<Reservation> getCustomersReservation(Customer customer) {
        if (customer == null) {
            return Collections.emptyList();
        }
        return reservations.stream()
                .filter(r -> r.getCustomer().getEmail().equalsIgnoreCase(customer.getEmail()))
                .collect(Collectors.toList());
    }

    public void printAllReservation() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }
        reservations.forEach(System.out::println);
    }

    public Collection<IRoom> getAllRooms() {
        return Collections.unmodifiableCollection(rooms.values());
    }

    private void validateDateRange(Date checkInDate, Date checkOutDate) {
        if (checkInDate == null || checkOutDate == null) {
            throw new IllegalArgumentException("Check-in and check-out dates are required");
        }
        Date today = truncateToDay(new Date());
        Date in = truncateToDay(checkInDate);
        Date out = truncateToDay(checkOutDate);

        if (!out.after(in)) {
            throw new IllegalArgumentException("Check-out date must be after check-in date");
        }
        if (in.before(today)) {
            throw new IllegalArgumentException("Check-in date cannot be in the past");
        }
        long diff = out.getTime() - in.getTime();
        if (diff < 24L * 60 * 60 * 1000) {
            throw new IllegalArgumentException("Reservation must be at least 1 day");
        }
    }

    private boolean isRoomBooked(IRoom room, Date newCheckIn, Date newCheckOut) {
        return reservations.stream()
                .filter(reservation -> reservation.getRoom().getRoomNumber().equals(room.getRoomNumber()))
                .anyMatch(reservation -> reservation.getCheckInDate().before(newCheckOut)
                        && reservation.getCheckOutDate().after(newCheckIn));
    }

    private Date truncateToDay(Date value) {
        long millisInDay = 24L * 60 * 60 * 1000;
        return new Date((value.getTime() / millisInDay) * millisInDay);
    }
}
