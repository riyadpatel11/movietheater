package theater;

import java.util.*;
import ticketing.*;
import bookable.*;

public abstract class Theater {
    private String name;
    private String city;
    private List<Screening> screenings;
    private List<Snack> menu;

    public Theater(String name, String city, List<Screening> screenings, List<Snack> menu) {
        setName(name);
        setCity(city);
        setScreenings(screenings);
        setMenu(menu);
    }

    public Theater() {
        this("Theater", "Address", new ArrayList<Screening>(), new ArrayList<Snack>());
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }

    public void addScreenings(Screening screening) {
        screenings.add(screening);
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
}