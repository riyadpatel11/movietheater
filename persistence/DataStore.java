package persistence;

import java.io.*;

import ticketing.TicketingSystem;

// Saves and loads all of the app's data using Java serialization
// TicketingSystem is the overarching system of our application that holds all theaters, screenings, customers, etc.
public class DataStore {
    public static final String FILE_NAME = "theater_data.ser";

    // only has static methods
    private DataStore() {

    }

    // method to save the whole system to the file with replacement
    public static void save(TicketingSystem ticketingSystem) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(ticketingSystem);
        }
    }

    // read the saved system back from the file
    public static TicketingSystem load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (TicketingSystem)ois.readObject();
        } catch (Exception e) {
            System.out.println("Could not load " + FILE_NAME + " (" + e + ").");
            return null;
        }
    }
}
