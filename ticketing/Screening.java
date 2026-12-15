package ticketing;

import java.util.*;
import java.io.Serializable;
import java.time.*;

import bookable.*;
import theater.*;

/*
 * Screening: Represents a scheduled movie showing at a theater, storing its
 * movies, theater, showtime, and reserved seats. Supports single and double
 * features, calculates screening duration and availability, and manages seat
 * reservations and cancellations.
*/
public class Screening implements Serializable {
    private List<Movie> movies;
    private Theater theater;
    private LocalDateTime showTime;
    private List<Bookable> reserved;
    
    public Screening(Movie movie, Theater theater, LocalDateTime showTime) {
        movies = new ArrayList<>();
        addMovie(movie);

        this.theater = theater;
        this.showTime = showTime;

        reserved = new ArrayList<>();
    }

    //getters
    public List<Movie> getMovies()     { return new ArrayList<>(movies); }
    public Theater getTheater()        { return theater; }
    public LocalDateTime getShowTime() { return showTime; }
    
    //helpers
    public boolean addMovie(Movie movie) {
        if (movie == null) return false;
        if (movies.contains(movie)) return false;

        movies.add(movie);
        return true;
    }

    public boolean isMultiFeature() { return movies.size() > 1; }
    
    public int getTotalRuntime() {
        int totalRuntime = 0; 

        for (Movie movie : movies) {
            totalRuntime += movie.getRuntime();
        }

        return totalRuntime;
    }

    public LocalDateTime getEndTime() {
        return showTime.plusMinutes(getTotalRuntime());
    }

    public boolean hasStarted() {
        return LocalDateTime.now().isAfter(showTime);
    }

    public List<Bookable> getAvailableBookables() { 
        List<Bookable> availableBookables = new ArrayList<>(theater.getSpots());

        availableBookables.removeAll(reserved);
        return availableBookables; 
    }

    public int getAvailableCount() {
        return getAvailableBookables().size();
    }

    public boolean isSoldOut() {
        return getAvailableCount() == 0;
    }

    public boolean isAvailable(Bookable spot) {
        List<Bookable> spots = theater.getSpots();

        return spots.contains(spot) && !reserved.contains(spot);
    }

    public boolean reserve(Bookable spot) {
        //if spot is already reserved, return false
        //otherwise, add it to the reserved list 
        //and return true
        if (!isAvailable(spot)) { return false; }

        reserved.add(spot);
        return true;
    }

    public boolean cancel(Bookable spot) {
        return reserved.remove(spot);
    }
}
