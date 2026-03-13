package hotelreservation.model;

import java.util.Objects;
import java.util.regex.Pattern;

public class Customer {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    private final String firstName;
    private final String lastName;
    private final String email;

    public Customer(String firstName, String lastName, String email) {
        this.firstName = Objects.requireNonNull(firstName, "First name is required").trim();
        this.lastName = Objects.requireNonNull(lastName, "Last name is required").trim();
        String candidateEmail = Objects.requireNonNull(email, "Email is required").trim();
        if (!EMAIL_PATTERN.matcher(candidateEmail).matches()) {
            throw new IllegalArgumentException("Invalid email format");
        }
        this.email = candidateEmail;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
