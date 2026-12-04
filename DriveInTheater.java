import java.util.*;

public class DriveInTheater extends Theater implements Concession {
    private List<ParkingSpace> spaces;

    public DriveInTheater(String name, String city, List<Screening> screenings, List<Snack> menu,
                          List<ParkingSpace> spaces) {
        super(name, city, screenings, menu);
        setSpaces(spaces);
    }

    public IndoorTheater() {
        super();
        setSpaces(new ArrayList<ParkingSpace>());
    }

    public void setSpaces(List<ParkingSpace> spaces) {
        this.spaces = spaces;
    }

    public List<Bookable> getSpots() {
        return spaces;
    }

    public List<Snack> buyItems() {
        // WIP, will consult group
        return new ArrayList<Snack>();
    }
}
