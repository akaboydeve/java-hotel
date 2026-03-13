package hotelreservation.model;

import java.util.Date;
import java.util.Objects;

public class Reservation {
    private final Customer customer;
    private final IRoom room;
    private final Date checkInDate;
    private final Date checkOutDate;

    public Reservation(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {
        this.customer = Objects.requireNonNull(customer, "Customer is required");
        this.room = Objects.requireNonNull(room, "Room is required");
        this.checkInDate = new Date(Objects.requireNonNull(checkInDate, "Check-in date is required").getTime());
        this.checkOutDate = new Date(Objects.requireNonNull(checkOutDate, "Check-out date is required").getTime());
    }

    public Customer getCustomer() {
        return customer;
    }

    public IRoom getRoom() {
        return room;
    }

    public Date getCheckInDate() {
        return new Date(checkInDate.getTime());
    }

    public Date getCheckOutDate() {
        return new Date(checkOutDate.getTime());
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "customer=" + customer +
                ", room=" + room +
                ", checkInDate=" + checkInDate +
                ", checkOutDate=" + checkOutDate +
                '}';
    }
}
