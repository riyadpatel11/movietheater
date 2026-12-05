package theater;

import java.util.*;
import ticketing.*;
import bookable.*;

public class OutdoorTheater extends Theater implements Delivery {
    private List<GeneralAdmission> admissions;

    public OutdoorTheater(String name, String city, List<Screening> screenings, List<Snack> menu,
                          List<GeneralAdmission> admissions) {
        super(name, city, screenings, menu);
        setAdmissions(admissions);
    }

    public OutdoorTheater() {
        super();
        setAdmissions(new ArrayList<GeneralAdmission>());
    }

    public void setAdmissions(List<GeneralAdmission> admissions) {
        this.admissions = admissions;
    }

    public List<Bookable> getSpots() {
        return new ArrayList<Bookable>(admissions);
    }

    public List<Snack> orderDelivery() {
        // WIP, will consult group
        return new ArrayList<Snack>();
    }
}
