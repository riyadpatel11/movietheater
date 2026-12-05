package theater;

import java.util.*;
import ticketing.*;
import bookable.*;

public class IndoorTheater extends Theater implements Concession {
    private List<Seat> seats;

    public IndoorTheater(String name, String city, List<Screening> screenings, List<Snack> menu, List<Seat> seats) {
        super(name, city, screenings, menu);
        setSeats(seats);
    }

    public IndoorTheater() {
        super();
        setSeats(new ArrayList<Seat>());
    }

    public void setSeats(List<Seat> seats) {
        this.seats = seats;
    }

    public List<Bookable> getSpots() {
        return new ArrayList<Bookable>(seats);
    }

    public List<Snack> buyItems() {
        // WIP, will consult group
        return new ArrayList<Snack>();
    }
}
