package ticketing;

import java.time.LocalDate;
import java.time.LocalDateTime;

/*
 * MARK: add comments
 */
public class Movie {
    private final String name;
    private final String genre;
    private final MovieRating rating;
    private final int runtime;
    private final LocalDate releaseDate;

    public Movie(String name, String genre, MovieRating rating, int runtime, LocalDate releaseDate) {
        this.name = name;
        this.genre = genre;
        this.rating = rating;
        this.runtime = runtime;
        this.releaseDate = releaseDate;
    }

    //getters
    public String getName()        { return name; }
    public String getGenre()       { return genre; }
    public MovieRating getRating() { return rating; }
    public int getRuntime()        { return runtime; }
    public LocalDate getReleaseDate()   { return releaseDate; }
}