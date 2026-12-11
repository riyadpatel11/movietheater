package ticketing;

import java.io.Serializable;
import java.time.LocalDate;
import javax.swing.*;

/*
 * MARK: add comments
 */
public class Movie implements Serializable {
    private final String name;
    private final String genre;
    private final MovieRating rating;
    private final int runtime;
    private final LocalDate releaseDate;
    private final String imagePath;

    public Movie(String name, String genre, MovieRating rating, int runtime, LocalDate releaseDate, String imagePath) {
        this.name = name;
        this.genre = genre;
        this.rating = rating;
        this.runtime = runtime;
        this.releaseDate = releaseDate;
        this.imagePath = imagePath;
    }

    //getters
    public String getName()        { return name; }
    public String getGenre()       { return genre; }
    public MovieRating getRating() { return rating; }
    public int getRuntime()        { return runtime; }
    public LocalDate getReleaseDate()   { return releaseDate; }
    public ImageIcon getIcon()     { if (imagePath == null) {return null;} return new ImageIcon(imagePath); }
}