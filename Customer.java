// Represent a user of our online booking system. Has a name and an email
// Customer can upgrade to preferred status to receive access to more benefits
public class Customer {
    private String name;
    private final String email;
    private CustomerService service;

    // constructor creates customer with access to basic services
    public Customer(String name, String email) {
        this.name = validatedName(name);

        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email: " + email);
        }
        this.email = email.trim();
        this.service = new BasicService();
    }

    //
    // Accessor and mutator methods
    //

    public String getName() {
        return name;
    }

    public void setName() {
        this.name = validatedName(name);
    }

    public String getEmail() {
        return email;
    }

    public CustomerService getService() {
        return service;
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



    // check if the entered name is non-empty
    private static String validatedName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        return name.trim();
    }



    public String toString() {
        return name + " <" + email + "> (" + service.getTierName() + ")";
    }
}
