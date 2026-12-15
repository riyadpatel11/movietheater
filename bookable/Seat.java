package bookable;

import java.util.List;

// A seat in an indoor theater represented by a letter row and seat number.
// Abstract class since every seat belongs to one of three categories:
// basic, enhanced and luxury. They have different prices and services.
// All three have their own dedicated classes that extend Seat. Extends Bookable.
public abstract class Seat extends Bookable {
    private final char row;
    private final int number;


    protected Seat(char row, int number, double price) {
        super(price);

        if (!Character.isLetter(row)) {
            throw new IllegalArgumentException("Seat row must be a letter: " + row);
        }

        if (number < 1) {
            throw new IllegalArgumentException("Seat number must be 1 or higher: " + number);
        }

        this.row = Character.toUpperCase(row);
        this.number = number;
    }

    // Accessor methods

    public char getRow() {
        return row;
    }

    public int getNumber() {
        return number;
    }

     // Overridden abstract methods from Bookable

    public String getId() {
        return "" + row + number;
    }

    public String getLabel() {
        return getCategory() + " Seat " + getId();
    }

    //
    // Abstract methods of Seat
    //

    // category of a seat shown to customers
    public abstract String getCategory();

    // Amenities that come with the seat
    public abstract List<String> getAmenities();
}
