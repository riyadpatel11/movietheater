package theater;

import java.util.*;

import bookable.*;
import ticketing.*;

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
