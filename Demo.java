import gui.MainFrame;
import theater.*;
import ticketing.*;

import javax.swing.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Demo {
    public static void play() {
        MainFrame mainFrame = new MainFrame();

        ImageIcon icon = new ImageIcon("images/SunriseOnTheReaping.jpg");
        System.out.println(icon.getIconWidth());
        System.out.println(icon.getIconHeight());

        /*** MOVIES ***/
        //hunger games
        Movie theHungerGames = mainFrame.getTicketingSystem().addMovie(
            "The Hunger Games", 
            "Action", 
            "PG13", 
            142,
            LocalDate.of(2026, 12, 1),
            "images/HungerGamesPoster.jpg"
        );

        //project hail mary
        Movie projectHailMary = mainFrame.getTicketingSystem().addMovie(
            "Project Hail Mary",
            "Sci-Fi",
            "PG13",
            156,
            LocalDate.of(2026, 3, 20),
            "images/ProjectHailMaryPoster.jpg"
        );

        //sunrise on the reaping
        Movie sunriseOnTheReaping = mainFrame.getTicketingSystem().addMovie(
            "The Hunger Games: Sunrise on the Reaping",
            "Action",
            "PG13",
            158,
            LocalDate.of(2026, 11, 20),
            "images/SunriseOnTheReaping.jpg"
        );

        //home alone
        Movie homeAlone = mainFrame.getTicketingSystem().addMovie(
            "Home Alone",
            "Comedy",
            "PG",
            102,
            LocalDate.of(1990, 11, 16),
            "images/HomeAlonePoster.jpg"
        );

        //avengers: doomsday
        Movie avengersDoomsday = mainFrame.getTicketingSystem().addMovie(
            "Avengers: Doomsday",
            "Action",
            "NR",
            165,
            LocalDate.of(2026, 12, 18),
            "images/DoomsdayPoster.jpg"
        );

        /*** THEATERS ***/
        Theater regal = mainFrame.getTicketingSystem().addTheater(new IndoorTheater(
            "Regal Cinema", 
            "Boston",
            new ArrayList<>(), new ArrayList<>(), new ArrayList<>())
        );

        Theater amc = mainFrame.getTicketingSystem().addTheater(new IndoorTheater(
            "AMC Theaters", 
            "Boston",
            new ArrayList<>(), new ArrayList<>(), new ArrayList<>())
        );

        Theater bostonCommon = mainFrame.getTicketingSystem().addTheater(new OutdoorTheater(
            "Boston Common", 
            "Boston",
            new ArrayList<>(), new ArrayList<>(), new ArrayList<>())
        );

        /*** SCREENINGS ***/
        //regal
        mainFrame.getTicketingSystem().scheduleScreening(
            projectHailMary, 
            regal,
            LocalDateTime.of(2026, 12, 15, 18, 30)
        );

        mainFrame.getTicketingSystem().scheduleScreening(
            homeAlone, 
            regal,
            LocalDateTime.of(2026, 12, 16, 14, 0)
        );

        mainFrame.getTicketingSystem().scheduleScreening(
            avengersDoomsday, 
            regal,
            LocalDateTime.of(2026, 12, 16, 18, 0)
        );


        //amc
        mainFrame.getTicketingSystem().scheduleScreening(
            theHungerGames, 
            amc,
            LocalDateTime.of(2026, 12, 15, 14, 0)
        );

        mainFrame.getTicketingSystem().scheduleScreening(
            sunriseOnTheReaping, 
            amc,
            LocalDateTime.of(2026, 12, 15, 18, 30)
        );

        mainFrame.getTicketingSystem().scheduleScreening(
            projectHailMary, 
            amc,
            LocalDateTime.of(2026, 12, 16, 15, 0)
        );

        mainFrame.getTicketingSystem().scheduleScreening(
            avengersDoomsday, 
            amc,
            LocalDateTime.of(2026, 12, 17, 19, 0)
        );


        //boston common
        mainFrame.getTicketingSystem().scheduleScreening(
            homeAlone, 
            bostonCommon,
            LocalDateTime.of(2026, 12, 15, 17, 30)
        );

        mainFrame.getTicketingSystem().scheduleScreening(
            homeAlone, 
            bostonCommon,
            LocalDateTime.of(2026, 12, 16, 17, 30)
        );
    
        mainFrame.setVisible(true);
    }
}
