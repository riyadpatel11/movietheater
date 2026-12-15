package theater;

import java.util.*;

import bookable.*;
import ticketing.*;

// A DriveInTheater is a Theater with a List of ParkingSpaces
// It implements Concession, which has a default method for calculating a purchase of Snacks
public class DriveInTheater extends Theater implements Concession {
    private List<ParkingSpace> spaces;

    public DriveInTheater(String name, String city, List<Screening> screenings, List<Snack> menu,
                          List<ParkingSpace> spaces) {
        super(name, city, screenings, menu);
        setSpaces(spaces);
    }

    public void setSpaces(List<ParkingSpace> spaces) {
        this.spaces = spaces;
    }

    public List<Bookable> getSpots() {
        return new ArrayList<Bookable>(spaces);
    }

    public double buySnacks(List<Snack> snacks) {
        return orderConcessions(snacks);
    }

    public boolean requiresDoubleFeature() {
        return true;
    }
}
