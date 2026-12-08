package ticketing;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import theater.*;
import customer.*;

public class TicketingSystem {
    private List<Movie> movies;
    private List<Theater> theaters;
    private List<Customer> customers;

    private int ticketID;

    public TicketingSystem() {

    }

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
        return input == null || input.isBlank();
    }

    public boolean addAccount(String name, String email) {
        //validate input
        if (!validateInput(name) || !validateInput(email)) { return false; }

        //check customer doesn't already exist
        for (Customer customer : customers) {
            if (customer.getEmail().equalsIgnoreCase(email)) { 
                return false; 
            }
        }

        //create and add customer
        Customer customer = new Customer(name, email);
        customers.add(customer);

        return true;
    }

    public boolean addMovie(String name, String genre, String rating, int runtime, LocalDate releaseDate) {
        //validate input
        if (!validateInput(name) || !validateInput(genre) || !validateInput(rating)) { return false; }

        //check movie doesn't already exist
        for (Movie movie : movies) {
            if (movie.getName().equalsIgnoreCase(name)) { 
                return false; 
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
            default:
                return false;
        }

        //create and add movie
        Movie movie = new Movie(name, genre, movieRating, runtime, releaseDate);
        movies.add(movie);

        return true;
    }

    public boolean addTheater(Theater theater) {
        //validate input
        if (theater == null) { return false; }

        //check theater doesn't already exist
        for (Theater t : theaters) {
            if (theater.getName().equalsIgnoreCase(t.getName()) && theater.getCity().equalsIgnoreCase(t.getCity())) { 
                return false; 
            }
        }

        //add theater
        theaters.add(theater);
        return true;
    }

    //screenings belong to theater but they can be created here
    public boolean scheduleScreening(Movie movie, Theater theater, LocalDateTime showTime) {
        //validate input
        if (movie == null || theater == null || showTime == null) { return false; }
        if (showTime.isBefore(LocalDateTime.now())) { return false; }
        if (!theaters.contains(theater)) { return false; }

        //add screening to theater
        Screening screening = new Screening(movie, theater, showTime);
        theater.addScreening(screening);
        
        return true;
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

    /* Query Methods
     * These metods are used when a user is navigating from the search page or navigating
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
}
