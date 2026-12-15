package bookable;

// A parking spot for a car at a drive-in theater. Extends Bookable
public class ParkingSpace extends Bookable {
    public static final double DEFAULT_PRICE = 15.0;

    private final int number;

    // constructor with just a number, sets default price
    public ParkingSpace(int number) {
        this(number, DEFAULT_PRICE);
    }

    // constructor based on number and price
    public ParkingSpace(int number, double price) {
        super(price);

        if (number < 1) {
            throw new IllegalArgumentException("Parking space number must be 1 or higher: " + number);
        }

        this.number = number;
    }

    // accessor for number
    public int getNumber() {
        return number;
    }

    // Overridden abstract methods

    public String getId() {
        return "P" + number;
    }

    public String getLabel() {
        return "Parking Space " + number;
    }
}
