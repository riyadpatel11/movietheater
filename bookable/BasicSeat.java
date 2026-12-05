package bookable;
import java.util.Arrays;
import java.util.List;

// Standard basic seat in an indoor theater. Extends Seat
public class BasicSeat extends Seat {
    public static final double DEFAULT_PRICE = 12.0;

    private static final List<String> AMENITIES = Arrays.asList("Standard seat", "Cup holder");

    // cosntructor that uses default price
    public BasicSeat(char row, int number) {
        this(row, number, DEFAULT_PRICE);
    }

    // cosntructor with custom price
    public BasicSeat(char row, int number, double price) {
        super(row, number, price);
    }

    //
    // Overriden abstract Seat methods
    //

    public String getCategory() {
        return "Basic";
    }

    public List<String> getAmenities() {
        return AMENITIES;
    }
}
