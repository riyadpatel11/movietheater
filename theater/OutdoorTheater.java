package theater;

import java.util.*;

import bookable.*;
import ticketing.*;

// An OutdoorTheater is a Theater with a List of GeneralAdmissions
// It implements Delivery, which has a default method for calculating a purchase of Snacks
public class OutdoorTheater extends Theater implements Delivery {
    private List<GeneralAdmission> admissions;

    public OutdoorTheater(String name, String city, List<Screening> screenings, List<Snack> menu,
                          List<GeneralAdmission> admissions) {
        super(name, city, screenings, menu);
        setAdmissions(admissions);
    }

    public void setAdmissions(List<GeneralAdmission> admissions) {
        this.admissions = admissions;
    }

    public List<Bookable> getSpots() {
        return new ArrayList<Bookable>(admissions);
    }

    public double buySnacks(List<Snack> snacks) {
        return orderDelivery(snacks);
    }

    public boolean requiresDoubleFeature() {
        return true;
    }
}
