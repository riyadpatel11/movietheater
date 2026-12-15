package bookable;

import java.util.Arrays;
import java.util.List;

// Most expensive luxury seat in an indoor theater. Extends Seat
public class LuxurySeat extends Seat {
    public static final double DEFAULT_PRICE = 25.0;

    private static final List<String> AMENITIES = Arrays.asList("Padded seat with a recliner", "In-seat food and drink ordering",
        "Complimentary snack", "Extra legroom");

    // constructor that uses default price
    public LuxurySeat(char row, int number) {
        this(row, number, DEFAULT_PRICE);
    }

    // constructor with custom price
    public LuxurySeat(char row, int number, double price) {
        super(row, number, price);
    }

    //
    // Overridden abstract Seat methods
    //

    public String getCategory() {
        return "Luxury";
    }

    public List<String> getAmenities() {
        return AMENITIES;
    }
}
