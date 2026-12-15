package theater;

import java.io.Serializable;
import java.util.*;

import ticketing.*;
import bookable.*;

// A Theater has a name, a city name, a List of Screenings, and a List of Snacks
// addScreening() makes sure a new Screening is valid before adding it
public abstract class Theater implements Serializable {
    private final String name;
    private final String city;
    private List<Screening> screenings;
    private List<Snack> menu;

    public Theater(String name, String city, List<Screening> screenings, List<Snack> menu) {
        this.name = name;
        this.city = city;
        setScreenings(screenings);
        setMenu(menu);
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }

    public boolean addScreening(Screening screening) {
        //validate input
        if (screening == null) { return false; }
        if (requiresDoubleFeature() && !screening.isMultiFeature()) { return false; }

        //check for overlap
        for (Screening existing : screenings) {
            if (screening.getShowTime().isBefore(existing.getEndTime()) && screening.getEndTime().isAfter(existing.getShowTime())) {
                return false;
            }
        }
        
        screenings.add(screening);
        return true;
    }

    public void setMenu(List<Snack> menu) {
        this.menu = menu;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public List<Screening> getScreenings() {
        return screenings;
    }

    public List<Snack> getMenu() {
        return menu;
    }

    public abstract List<Bookable> getSpots();

    public abstract double buySnacks(List<Snack> snacks);

    // true if all screenings must be a double feature
    public boolean requiresDoubleFeature() {
        return false;
    }
}