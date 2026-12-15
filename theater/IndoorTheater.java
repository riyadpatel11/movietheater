package theater;

import java.util.*;

import bookable.*;
import ticketing.*;

public class IndoorTheater extends Theater implements Concession {
    private List<Seat> seats;

    public IndoorTheater(String name, String city, List<Screening> screenings, List<Snack> menu, List<Seat> seats) {
        super(name, city, screenings, menu);
        setSeats(seats);
    }

    public void setSeats(List<Seat> seats) {
        this.seats = seats;
    }

    public List<Bookable> getSpots() {
        return new ArrayList<Bookable>(seats);
    }

    public double buySnacks(List<Snack> snacks) {
        return orderConcessions(snacks);
    }
}
