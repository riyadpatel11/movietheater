package gui;

import ticketing.Movie;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//listener used for each movie button
public class MovieListener implements ActionListener {
    private final MainFrame mainFrame;
    private final Movie movie;

    public MovieListener(MainFrame mainFrame, Movie movie) {
        this.mainFrame = mainFrame;
        this.movie = movie;
    }

    public void actionPerformed(ActionEvent e) {
        mainFrame.screenings(movie);
    }
}