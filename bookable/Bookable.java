package bookable;

import java.io.Serializable;

// Abstract class that represents anything a customer can book for a screening:
// a seat in an indoor theater, parking spot at a drive-in theater or a general
// admission spot at an outdoor theater.
// Bookable holds what every bookable object has in common such as price
public abstract class Bookable implements Serializable {
    private double price;

    // constructor to be called by subclasses
    protected Bookable(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }

        this.price = price;
    }

    // Accessor methods for fields
    public double getPrice() {
        return price;
    }


    public String toString() {

        return getLabel() + " (" + String.format("$%.2f", price) + ")";
    }

    //
    // Abstract methods
    //

    // Id of object within its theater
    public abstract String getId();

    // Readable name given to the GUI
    public abstract String getLabel();

}
