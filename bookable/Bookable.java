package bookable;
// Abstract class that represents anything a customer can book for a screening:
// a seat in an inoor theater, parking spot at a drive-in theater or a general
// admission spot at an outdoor theater.
// Bookable holds what every bookable object has in common, such as price,
// availability and reservation logic.
public abstract class Bookable {
    private double price;
    private boolean available;

    // constructor to be called by subclasses
    protected Bookable(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }

        this.price = price;
        this.available = true;
    }

    // Accessor methods for fields
    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }


    // Methods to reserve/cancel
    public boolean reserve() {
        if (!available) {
            return false;
        }

        available = false;
        return true;
    }

    public boolean cancelReservation() {
        if (available) {
            return false;
        }
        
        available = true;
        return true;
    }

    public String toString() {
        String status;
        if (available) {
            status = "available";
        } else {
            status = "reserved";
        }

        return getLabel() + " ($" + price + ", " + status + ")";
    }

    //
    // Abstract methods
    //

    // Id of object within its screening
    public abstract String getId();

    // Readbale name given to the GUI
    public abstract String getLabel();

}
