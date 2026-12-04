package bookable;
import java.util.Arrays;
import java.util.List;

// Enhanced seat in an indoor theater. Extends Seat
public class EnhancedSeat extends Seat {
    public static final double DEFAULT_PRICE = 15.0;

    private static final List<String> AMENITIES = Arrays.asList("Padded seat", "Cup holder", "Extra legroom");

    // cosntructor that uses default price
    public EnhancedSeat(char row, int number) {
        this(row, number, DEFAULT_PRICE);
    }

    // cosntructor with custom price
    public EnhancedSeat(char row, int number, double price) {
        super(row, number, price);
    }

    //
    // Overriden abstract Seat methods
    //

    public String getCategory() {
        return "Enhanced";
    }

    public List<String> getAmenities() {
        return AMENITIES;
    }
}
