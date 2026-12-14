import gui.MainFrame;
import theater.*;
import ticketing.*;

import bookable.*;
import customer.Customer;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Starts the app, called by Main
// The first time it runs it creates a new TicketingSystem with sample data.
// After that, all data gets saved and loaded upon restarting the app
public class Demo {
    public static void play() {
        MainFrame mainFrame = new MainFrame();
        TicketingSystem system = mainFrame.getTicketingSystem();

        if (system.getMovies().isEmpty()) {
            addSampleData(system);
            mainFrame.saveData();
        }

        mainFrame.setVisible(true);
    }

    private static void addSampleData(TicketingSystem system) {

        /*** MOVIES ***/
        //hunger games
        Movie theHungerGames = system.addMovie(
            "The Hunger Games", 
            "Action", 
            "PG13", 
            142,
            LocalDate.of(2012, 3, 23),
            "images/HungerGamesPoster.jpg"
        );

        //project hail mary
        Movie projectHailMary = system.addMovie(
            "Project Hail Mary",
            "Sci-Fi",
            "PG13",
            156,
            LocalDate.of(2026, 3, 20),
            "images/ProjectHailMaryPoster.jpg"
        );

        //sunrise on the reaping
        Movie sunriseOnTheReaping = system.addMovie(
            "The Hunger Games: Sunrise on the Reaping",
            "Action",
            "PG13",
            158,
            LocalDate.of(2026, 11, 20),
            "images/SunriseOnTheReaping.jpeg"
        );

        //home alone
        Movie homeAlone = system.addMovie(
            "Home Alone",
            "Comedy",
            "PG",
            102,
            LocalDate.of(1990, 11, 16),
            "images/HomeAlonePoster.jpg"
        );

        //avengers: doomsday
        Movie avengersDoomsday = system.addMovie(
            "Avengers: Doomsday",
            "Action",
            "NR",
            165,
            LocalDate.of(2026, 12, 18),
            "images/DoomsdayPoster.jpeg"
        );

        Movie polarExpress = system.addMovie(
            "The Polar Express",
            "Animation",
            "G",
            100,
            LocalDate.of(2004, 11, 10),
            "images/PolarExpressPoster.jpg"
        );

        Movie wildHorseNine = system.addMovie(
            "Wild Horse Nine",
            "Comedy",
            "R",
            118,
            LocalDate.of(2026, 11, 6),
            "images/WildHorseNinePoster.jpeg"
        );

        /*** THEATERS ***/
        Theater regal = system.addTheater(new IndoorTheater(
            "Regal Cinema", 
            "Boston",
            new ArrayList<>(), createConcessionMenu(), createSeats(8, 10))
        );

        Theater amc = system.addTheater(new IndoorTheater(
            "AMC Causeway", 
            "Boston",
            new ArrayList<>(), createConcessionMenu(), createSeats(10, 12))
        );

        Theater coolidge = system.addTheater(new IndoorTheater(
            "Coolidge Corner Theater", 
            "Brookline",
            new ArrayList<>(), createConcessionMenu(), createSeats(6, 8))
        );

        Theater bostonCommon = system.addTheater(new OutdoorTheater(
            "Boston Common", 
            "Boston",
            new ArrayList<>(), createDeliveryMenu(), createAdmissions(60))
        );

        Theater mendon = system.addTheater(new DriveInTheater(
            "Mendon Twin Drive-In", 
            "Mendon",
            new ArrayList<>(), createConcessionMenu(), createParkingSpaces(30))
        );

        /*** SCREENINGS ***/
        //regal
       system.scheduleScreening(
            projectHailMary, 
            regal,
            LocalDateTime.of(2026, 12, 15, 18, 30)
        );

        system.scheduleScreening(
            homeAlone, 
            regal,
            LocalDateTime.of(2026, 12, 16, 14, 0)
        );

        system.scheduleScreening(
            avengersDoomsday, 
            regal,
            LocalDateTime.of(2026, 12, 18, 18, 0)
        );

        system.scheduleScreening(polarExpress, regal, LocalDateTime.of(2026,12,24,15,0));
        system.scheduleScreening(wildHorseNine, regal, LocalDateTime.of(2026,12,27,19,0));


        //amc
        system.scheduleScreening(
            theHungerGames, 
            amc,
            LocalDateTime.of(2026, 12, 15, 14, 0)
        );

        system.scheduleScreening(
            sunriseOnTheReaping, 
            amc,
            LocalDateTime.of(2026, 12, 15, 18, 30)
        );

        system.scheduleScreening(
            projectHailMary, 
            amc,
            LocalDateTime.of(2026, 12, 16, 15, 0)
        );

        system.scheduleScreening(
            avengersDoomsday, 
            amc,
            LocalDateTime.of(2026, 12, 19, 19, 0)
        );

        system.scheduleScreening(theHungerGames, amc, LocalDateTime.of(2026, 12, 26, 19, 0));

        //coolidge
        system.scheduleScreening(wildHorseNine, coolidge, LocalDateTime.of(2026, 12, 17, 19, 0));
        system.scheduleScreening(projectHailMary, coolidge, LocalDateTime.of(2026, 12, 20, 19, 0));
        system.scheduleScreening(wildHorseNine, coolidge, LocalDateTime.of(2026, 12, 29, 19, 0));
        
        //boston common (outdoor) - double feature
        system.scheduleDoubleFeature(
            homeAlone, polarExpress,
            bostonCommon,
            LocalDateTime.of(2026, 12, 15, 17, 30)
        );

        system.scheduleDoubleFeature(
            homeAlone, theHungerGames,
            bostonCommon,
            LocalDateTime.of(2026, 12, 16, 17, 30)
        );

        system.scheduleDoubleFeature(theHungerGames,sunriseOnTheReaping, bostonCommon, LocalDateTime.of(2026, 12, 21, 17, 0));
        
        //mendon (drive-in) - double feature
        system.scheduleDoubleFeature(homeAlone,polarExpress, mendon, LocalDateTime.of(2026, 12, 19, 18, 0));
        system.scheduleDoubleFeature(avengersDoomsday,projectHailMary, mendon, LocalDateTime.of(2026, 12, 23, 17, 0));
        system.scheduleDoubleFeature(theHungerGames,sunriseOnTheReaping, mendon, LocalDateTime.of(2026, 12, 28, 19, 0));

        /*** CUSTOMERS ***/
        Screening wildHorseNineScreening = findScreening(coolidge, wildHorseNine);
        Screening doubleFeature = findScreening(mendon, homeAlone);
        
        addSampleCustomer(system, "Daniel", "daniel@example.com", wildHorseNineScreening, coolidge.getSpots().get(0), doubleFeature, mendon.getSpots().get(0));
        addSampleCustomer(system, "Riya", "riya@example.com", wildHorseNineScreening, coolidge.getSpots().get(1), doubleFeature, mendon.getSpots().get(1));
        addSampleCustomer(system, "Bill", "bill@example.com", wildHorseNineScreening, coolidge.getSpots().get(2), doubleFeature, mendon.getSpots().get(2));
    }


    // helper method to add customers
    private static void addSampleCustomer(TicketingSystem system, String name, String email, Screening screening,
        Bookable seat, Screening doubleFeature, Bookable parkingSpace) {

        system.addAccount(name, email, "password");
        Customer customer = system.getCustomerByEmail(email);
       
        if (screening != null) {
            system.bookSingleTicket(customer, screening, seat);
        }

        if (doubleFeature != null) {
            system.bookSingleTicket(customer, doubleFeature, parkingSpace);
        }
    }

    // helper method to find screening of a movie in a theater (to set up bookings)
    private static Screening findScreening(Theater theater, Movie movie) {
        for (Screening screening: theater.getScreenings()) {
            if (screening.getMovies().get(0) == movie) {
                return screening;
            }
        }

        return null;
    }

    // helper method to create a concession menu for a theater
    private static List<Snack> createConcessionMenu() {
        List<Snack> menu = new ArrayList<>();
        menu.add(new Snack("Small Popcorn", 6.00));
        menu.add(new Snack("Medium Popcorn", 8.00));
        menu.add(new Snack("Large Popcorn", 10.00));    
        menu.add(new Snack("Hot Dog", 6.00));
        menu.add(new Snack("M&M's", 4.50));
        menu.add(new Snack("Coca Cola", 3.00));
        menu.add(new Snack("Bottled Water", 2.00));

        return menu;
    }

    private static List<Snack> createDeliveryMenu() {
        List<Snack> menu = new ArrayList<>();
        menu.add(new Snack("Popcorn", 7.50));
        menu.add(new Snack("Pizza Slice", 5.00));
        menu.add(new Snack("Big Mac", 8.00));
        menu.add(new Snack("Gyros", 12));
        menu.add(new Snack("Lemonade", 3.50));    
        
       return menu;
    }

    // Helper methods to create Bookable spots for theaters

    // Takes number of rows and number of seats in a row
    // Last row is all Luxury seats, 2 rows before it are Enhanced, rest - Basic
    private static List<Seat> createSeats(int rows, int seatsInRow) {
        List<Seat> seats = new ArrayList<>();

        for (int i=0; i < rows; i++) {
            char row = (char)('A' + i);
            int rowsFromBack = rows - 1 - i;

            for (int j = 1; j <= seatsInRow; j++) {
                if (rowsFromBack == 0) {
                    seats.add(new LuxurySeat(row, j));
                } else if (rowsFromBack <= 2) {
                    seats.add(new EnhancedSeat(row, j));
                } else {
                    seats.add(new BasicSeat(row, j));
                }
            }
        }

        return seats;
    }

    // Bookables for Outdoor Theater
    private static List<GeneralAdmission> createAdmissions(int count) {
        List<GeneralAdmission> admissions = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            admissions.add(new GeneralAdmission(i));
        }

        return admissions;
    }

    // Bookables (parking spots) for Drive-in theater
    private static List<ParkingSpace> createParkingSpaces(int count) {
        List<ParkingSpace> spaces = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            spaces.add(new ParkingSpace(i));
        }

        return spaces;
    }
}
