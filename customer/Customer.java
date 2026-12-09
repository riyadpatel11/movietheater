package customer;

import java.util.List;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;

import bookable.Bookable;
import ticketing.Ticket;

// Represent a user of our online booking system. Has a name and an email
// Customer can upgrade to preferred status to receive access to more benefits
public class Customer implements Serializable {
    public static final int MIN_PASSWORD_LENGTH = 8;

    private String name;
    private final String email;
    private String password;
    private CustomerService service;
    private final List<Ticket> tickets;

    // constructor creates customer with access to basic services
    public Customer(String name, String email, String password) {
        this.name = validatedName(name);

        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email: " + email);
        }

        if (!isValidPassword(password)) {
            throw new IllegalArgumentException("Password must be at least " + MIN_PASSWORD_LENGTH + " characters with no space");
        }

        this.email = email.trim();
        this.password = password;
        this.service = new BasicService();
        this.tickets = new ArrayList<>();
    }

    //
    // Accessor and mutator methods
    //

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = validatedName(name);
    }

    public String getEmail() {
        return email;
    }

    public CustomerService getService() {
        return service;
    }

    public List<Ticket> getTickets() {
        return Collections.unmodifiableList(tickets);
    }


    // true if the customer is a preferred customer
    public boolean isPreferred() {
        return service instanceof PreferredService;
    }

    // method to upgrade the customer to Preferred service. Booking system is to handle the charging
    public boolean upgradeToPreferred() {
        if (isPreferred()) {
            return false;
        }

        service = new PreferredService();
        return true;
    }

    // method to calculate what a customer would pay for a given bookable object (applies service benefits)
    public double getPriceFor(Bookable bookable) {
        return service.calculateTicketPrice(bookable.getPrice());
    }

    //
    // Password related methods
    //

    public boolean checkPassword(String attempt) {
        return password.equals(attempt);
    }

    // chnages and returns true if correct current was given and new password is valid
    public boolean changePassword(String currentPassword, String newPassword) {
        if (!checkPassword(currentPassword) || !isValidPassword(newPassword)) {
            return false;
        }

        password = newPassword;
        return true;
    }

    // Methods related to tickets

    public void addTicket(Ticket ticket) {
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket cannot be null");
        }
        tickets.add(ticket);
    }

    public boolean removeTicket(Ticket ticket) {
        return tickets.remove(ticket);
    }
 


    // check if the entered name is non-empty
    private static String validatedName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        return name.trim();
    }

    // basic email check taht uses a rgex expression to determine if a valid email is entered
    private static boolean isValidEmail(String email) {
        return email != null && email.trim().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+");
    }

    // password validity check
    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= MIN_PASSWORD_LENGTH && !password.contains(" ");
    }

    // equal if same email
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }

        if (!(other instanceof Customer)) {
            return false;
        }

        return email.equals(((Customer)other).email);
    }

    public int hashCode() {
        return email.hashCode();
    }


    public String toString() {
        return name + " <" + email + "> (" + service.getTierName() + ")";
    }
}
