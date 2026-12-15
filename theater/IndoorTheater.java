package theater;

import java.util.*;

import bookable.*;
import ticketing.*;

// An IndoorTheater is a Theater that has a List of Seats
// It implements Concession, which has a default method for calculating a purchase of Snacks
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
