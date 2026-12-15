package bookable;

// A general admission spot for a person at an outdoor theater. Extends Bookable
public class GeneralAdmission extends Bookable {
    public static final double DEFAULT_PRICE = 10.0;

    private final int number;

    // constructor with just a number, sets default price
    public GeneralAdmission(int number) {
        this(number, DEFAULT_PRICE);
    }

    // constructor based on number and price
    public GeneralAdmission(int number, double price) {
        super(price);

        if (number < 1) {
            throw new IllegalArgumentException("Admission number must be 1 or higher: " + number);
        }

        this.number = number;
    }

    // accessor for number
    public int getNumber() {
        return number;
    }

    // Overridden abstract methods

    public String getId() {
        return "GA" + number;
    }

    public String getLabel() {
        return "General Admission #" + number;
    }
}
