package hotelreservation.service;

import hotelreservation.model.Customer;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class CustomerService {
    private static final CustomerService INSTANCE = new CustomerService();

    private final Map<String, Customer> customers = new HashMap<>();

    private CustomerService() {
    }

    public static CustomerService getInstance() {
        return INSTANCE;
    }

    public void addCustomer(String email, String firstName, String lastName) {
        String key = email == null ? null : email.trim().toLowerCase();
        if (key == null || key.isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (customers.containsKey(key)) {
            throw new IllegalArgumentException("A customer with this email already exists");
        }
        Customer customer = new Customer(firstName, lastName, key);
        customers.put(key, customer);
    }

    public Customer getCustomer(String customerEmail) {
        if (customerEmail == null) {
            return null;
        }
        return customers.get(customerEmail.trim().toLowerCase());
    }

    public Collection<Customer> getAllCustomers() {
        return Collections.unmodifiableCollection(customers.values());
    }
}
