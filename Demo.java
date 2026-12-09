import gui.MainFrame;
import theater.IndoorTheater;

import javax.swing.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class Demo {
    public static void play() {
        MainFrame mainFrame = new MainFrame();
        mainFrame.getTicketingSystem().addMovie("The Hunger Games", "Action", "PG13", 142,
                LocalDate.of(2026, 12, 1),
                new ImageIcon("images/HungerGamesPoster.jpg"));
        mainFrame.getTicketingSystem().addTheater(new IndoorTheater("Regal Cinema", "Boston",
                new ArrayList<>(), new ArrayList<>(), new ArrayList<>()));
        mainFrame.setVisible(true);
    }
}
