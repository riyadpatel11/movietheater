package ticketing;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import bookable.Bookable;
import theater.*;
import customer.*;

/*
 * TicketingSystem: Manages the movies, theaters, and customer accounts. Handles 
 * adding accounts, movies, and theaters. Also handles scheduling screenings, 
 * searching and retrieving available movies and screenings, and managing ticket 
 * bookings and cancellations.
 */
public class TicketingSystem implements Serializable {
    private List<Movie> movies;
    private List<Theater> theaters;
    private List<Customer> customers;

    private int ticketID;

    public TicketingSystem() {
        movies = new ArrayList<>();
        theaters = new ArrayList<>();
        customers = new ArrayList<>();
    }

    /* Customer Retrieval */
    public Customer getCustomerByName(String name) {
        if (!validateInput(name)) { return null; }

        for (Customer customer : customers) {
            if (customer.getName().equalsIgnoreCase(name)) { 
                return customer; 
            }
        }

        return null;
    }

    public Customer getCustomerByEmail(String email) {
        if (!validateInput(email)) { return null; }

        for (Customer customer : customers) {
            if (customer.getEmail().equalsIgnoreCase(email)) { 
                return customer; 
            }
        }

        return null;
    }

    //helper method to validate string input
    private boolean validateInput(String input) {
        return input != null && !input.trim().isEmpty();
    }

    /* Add objects */
    public boolean addAccount(String name, String email, String password) {
        //validate input
        if (!validateInput(name) || !validateInput(email) || !validateInput(password)) { return false; }

        //check customer doesn't already exist
        for (Customer customer : customers) {
            if (customer.getEmail().equalsIgnoreCase(email)) { 
                return false; 
            }
        }

        try {
            //create and add customer
            Customer customer = new Customer(name, email, password);
            customers.add(customer);
        } catch (IllegalArgumentException e) {
            return false;
        }
        
        return true;
    }

    public Movie addMovie(String name, String genre, String rating, int runtime, LocalDate releaseDate, String imagePath) {
        //validate input
        if (!validateInput(name) || !validateInput(genre) || !validateInput(rating)) { return null; }

        //check movie doesn't already exist
        for (Movie movie : movies) {
            if (movie.getName().equalsIgnoreCase(name)) { 
                return null; 
            }
        }

        MovieRating movieRating;

        //assign MovieRating
        switch (rating) {
            case "G":
                movieRating = MovieRating.G;
                break;
            case "PG":
                movieRating = MovieRating.PG;
                break;
            case "PG13":
                movieRating = MovieRating.PG13;
                break;
            case "R":
                movieRating = MovieRating.R;
                break;
            case "NR":
                movieRating = MovieRating.NR;
                break;
            default:
                return null;
        }

        //create and add movie
        Movie movie = new Movie(name, genre, movieRating, runtime, releaseDate, imagePath);
        movies.add(movie);

        return movie;
    }

    public Theater addTheater(Theater theater) {
        //validate input
        if (theater == null) { return null; }

        //check theater doesn't already exist
        for (Theater t : theaters) {
            if (theater.getName().equalsIgnoreCase(t.getName()) && theater.getCity().equalsIgnoreCase(t.getCity())) { 
                return null; 
            }
        }

        //add theater
        theaters.add(theater);
        return theater;
    }

    /* Manage Screenings */
    //screenings belong to theater but they can be created here
    public boolean scheduleScreening(Movie movie, Theater theater, LocalDateTime showTime) {
        //validate input
        if (movie == null || theater == null || showTime == null) { return false; }
        if (showTime.isBefore(LocalDateTime.now())) { return false; }
        if (!theaters.contains(theater)) { return false; }

        //add screening to theater
        Screening screening = new Screening(movie, theater, showTime);
        
        return theater.addScreening(screening);
    }

    public boolean scheduleDoubleFeature(Movie first, Movie second, Theater theater, LocalDateTime showTime) {
        //validate input
        if (first == null || second == null || first == second) { return false; }
        if (theater == null || showTime == null) { return false; }
        if (showTime.isBefore(LocalDateTime.now())) { return false; }
        if (!theaters.contains(theater)) { return false; }

        //add screening to theater
        Screening screening = new Screening(first, theater, showTime);
        screening.addMovie(second);
        
        return theater.addScreening(screening);
    }

    /* Search Methods/
     * Searches for anything from a partial to a full match.
     * If input is invalid or if no matches are found, it
     * returns an empty list.
    */
    public List<Movie> searchMovieByName(String name) {
        List<Movie> matches = new ArrayList<>();

        if (!validateInput(name)) { return matches; } //empty list

        for (Movie movie : movies) {
            if (movie.getName().toLowerCase().contains(name.toLowerCase())) {
                matches.add(movie);
            }
        }

        return matches;
    }

    public List<Movie> searchMovieByGenre(String genre) {
        List<Movie> matches = new ArrayList<>();

        if (!validateInput(genre)) { return matches; }

        for (Movie movie : movies) {
            if (movie.getGenre().toLowerCase().contains(genre.toLowerCase())) {
                matches.add(movie);
            }
        }

        return matches;
    }

    public List<Movie> searchMovieByReleaseDate(LocalDate date) {
        List<Movie> matches = new ArrayList<>();

        if (date == null) { return matches; }

        for (Movie movie : movies) {
            if (movie.getReleaseDate().equals(date)) {
                matches.add(movie);
            }
        }

        return matches;
    }

    public boolean checkMovieAgainstReleaseYear(Movie movie, String year) {
        try {
            if (movie.getReleaseDate().getYear() == Integer.parseInt(year)) {
                return true;
            }
        }
        catch (IllegalArgumentException e) {

        }

        return false;
    }

    public List<Movie> searchMovieByNameGenreReleaseYear(String query) {
        List<Movie> matches = new ArrayList<>();

        if (!validateInput(query)) { return matches; }

        for (Movie movie : movies) {
            if (movie.getName().toLowerCase().contains(query.toLowerCase())
                    || movie.getGenre().toLowerCase().contains(query.toLowerCase())
                    || checkMovieAgainstReleaseYear(movie, query)) {
                matches.add(movie);
            }
        }

        return matches;
    }

    public List<Theater> searchTheaterByName(String name) {
        List<Theater> matches = new ArrayList<>();

        if (!validateInput(name)) { return matches; } //empty list

        for (Theater theater : theaters) {
            if (theater.getName().toLowerCase().contains(name.toLowerCase())) {
                matches.add(theater);
            }
        }

        return matches;
    }

    public List<Theater> searchTheaterByCity(String city) {
        List<Theater> matches = new ArrayList<>();

        if (!validateInput(city)) { return matches; } //empty list

        for (Theater theater : theaters) {
            if (theater.getCity().toLowerCase().contains(city.toLowerCase())) {
                matches.add(theater);
            }
        }

        return matches;
    }

    public List<Theater> searchTheaterByNameCity(String query) {
        List<Theater> matches = new ArrayList<>();

        if (!validateInput(query)) { return matches; }

        for (Theater theater : theaters) {
            if (theater.getName().toLowerCase().contains(query.toLowerCase())
                    || theater.getCity().toLowerCase().contains(query.toLowerCase())) {
                matches.add(theater);
            }
        }

        return matches;
    }

    /* Query Methods
     * These methods are used when a user is navigating from the search page or navigating
     * from a movie/theater. They query the lists for the requested value and return the
     * available ones. A movie is available if the screening hasn't already passed.
     */
    //if the user clicks on a movie, show them the list of screenings for that movie
    public Map<Theater, List<Screening>> getScreeningsForMovie(Movie movie) {
        //use a map so that the list is grouped by theaters since they
        //are the ones that contain the screenings
        Map<Theater, List<Screening>> matches = new LinkedHashMap<>();

        if (movie == null) { return matches; } 

        //search every screening in every theater to return 
        //a list of available screenings for the given movie
        for (Theater theater : theaters) {
            List<Screening> available = new ArrayList<>();

            for (Screening screening : theater.getScreenings()) {
                if (screening.getMovies().contains(movie) && !screening.hasStarted()) {
                    available.add(screening);
                }
            }

            if (!available.isEmpty()) {
                //sort by time and then add to the return map
                available.sort(Comparator.comparing(Screening::getShowTime));
                matches.put(theater, available);
            }
        }

        return matches;
    }

    //if the user clicks on a theater, show them the list of movies at that theater
    public List<Movie> getMoviesForTheater(Theater theater) {
        List<Movie> matches = new ArrayList<>();

        if (theater == null) { return matches; }

        //search every movie in every screening for the given theater
        //that's still available since screening is what holds all movies
        for (Screening screening : theater.getScreenings()) {
            if (!screening.hasStarted()) {
                matches.addAll(screening.getMovies());
            }
        }

        return matches;
    }

    /* Booking Methods
     * These methods handle booking single or multiple tickets for a customer.
     * They validate the booking request, reserve the selected seats, and create
     * tickets using the customer's personal ticket price. They also handle
     * ticket cancellations by updating the ticket status and removing the
     * reservation from the screening and customer's ticket list.
    */
    public Ticket bookSingleTicket(Customer customer, Screening screening, Bookable bookable) {
        //validate input
        if (customer == null || screening == null || bookable == null) { return null; }
        if (!customers.contains(customer)) { return null; }
        if (!theaters.contains(screening.getTheater())) { return null; }
        if (screening.hasStarted()) { return null; }
        if (!screening.reserve(bookable)) { return null; }

        //create ticket
        Ticket ticket = new Ticket(ticketID++, customer.getPriceFor(bookable), TicketStatus.RESERVED, customer,
                screening, bookable, new ArrayList<Snack>());
        customer.addTicket(ticket);

        return ticket;
    }

    public List<Ticket> bookGroupTickets(Customer customer, Screening screening, List<Bookable> bookables) {
        List<Ticket> tickets = new ArrayList<>();

        //validate input
        if (customer == null || screening == null || bookables.isEmpty()) { return null; }
        if (!customers.contains(customer)) { return null; }
        if (!theaters.contains(screening.getTheater())) { return null; }
        if (screening.hasStarted()) { return null; }

        //if screening is unable to allow this reservation, return null
        for (Bookable bookable : bookables) {
            if (!screening.reserve(bookable)) { 
                return null; 
            }
        }

        //create ticket
        for (Bookable bookable : bookables) {
            Ticket ticket = new Ticket(ticketID++, customer.getPriceFor(bookable), TicketStatus.RESERVED, customer, screening, bookable, new ArrayList<Snack>());
            customer.addTicket(ticket);
            tickets.add(ticket);
        }

        return tickets;
    }

    //cancel the ticket and remove it from every list
    public boolean cancelTicket(Ticket ticket) {
        //validate input 
        if (ticket == null) { return false; }
        if (!customers.contains(ticket.getCustomer())) { return false; }
        if (ticket.getScreening().hasStarted()) { return false; }
        if (ticket.getTicketStatus() == TicketStatus.CANCELLED) { return false; }
        
        //cancel and remove ticket
        ticket.updateStatus(TicketStatus.CANCELLED);
        ticket.getScreening().cancel(ticket.getBookable());
        ticket.getCustomer().removeTicket(ticket);

        return true;
    }

    /* Basic Getter Methods */
    public List<Movie> getMovies() {
        return movies;
    }

    public List<Theater> getTheaters() {
        return theaters;
    }

    public List<Customer> getCustomers() {
        return customers;
    }
}
