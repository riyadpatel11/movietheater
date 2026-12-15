package gui;

import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;
import javax.swing.*;

import theater.*;
import ticketing.*;

// A SearchPanel is a JPanel with a MainFrame and JComponents
// It has a "Home" button, a search bar, a "Search" button, and an "Account" button
// It displays Movies and Theaters based on the search bar contents
//
public class SearchPanel extends JPanel {
    private final MainFrame mainFrame;

    private final JTextField searchBar;
    private final JPanel moviesPanel;
    private final JPanel theatersPanel;

    // Set up the default components
    public SearchPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(10, 20));

        JButton homeButton = new JButton("Home");
        searchBar = new JTextField(null, 16);
        JButton searchButton = new JButton("Search");
        JButton accountButton = new JButton("Account");

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
        searchPanel.add(homeButton);
        searchPanel.add(searchBar);
        searchPanel.add(searchButton);
        searchPanel.add(accountButton);

        moviesPanel = new JPanel(new GridLayout(1, 0, 10, 10));
        showAllMovies();

        theatersPanel = new JPanel(new GridLayout(1, 0, 10, 10));
        showAllTheaters();

        add(searchPanel, BorderLayout.NORTH);
        add(new JScrollPane(moviesPanel), BorderLayout.CENTER);
        add(new JScrollPane(theatersPanel), BorderLayout.SOUTH);

        HomeListener homel = new HomeListener(mainFrame);
        SearchListener searchl = new SearchListener();
        AccountListener accountl = new AccountListener();

        homeButton.addActionListener(homel);
        searchButton.addActionListener(searchl);
        accountButton.addActionListener(accountl);
    }

    // Normalize all poster sizes
    private ImageIcon resizePoster(ImageIcon original) {
        Image image = original.getImage().getScaledInstance(160, 240, Image.SCALE_SMOOTH);

        return new ImageIcon(image);
    }

    // Show all Movies
    public void showAllMovies() {
        moviesPanel.removeAll();

        for (Movie movie : mainFrame.getTicketingSystem().getMovies()) {
            String movieDetails = "<html>" + movie.getName() + "<br>" + movie.getGenre() + "<br>" + movie.getRating() + "<br>"
                    + movie.getReleaseDate().getYear() + "</html>";
            JButton movieButton = new JButton(movieDetails, resizePoster(movie.getIcon()));
            movieButton.setPreferredSize(new Dimension(190, 290));
            movieButton.setVerticalTextPosition(SwingConstants.BOTTOM);
            movieButton.setHorizontalTextPosition(SwingConstants.CENTER);
            moviesPanel.add(movieButton);

            MovieListener moviel = new MovieListener(mainFrame, movie);
            movieButton.addActionListener(moviel);
        }

        revalidate();
        repaint();
    }

    // Show all Theaters
    public void showAllTheaters() {
        theatersPanel.removeAll();

        for (Theater theater : mainFrame.getTicketingSystem().getTheaters()) {
            String theaterDetails = "<html>" + theater.getName() + "<br>(" + theater.getCity() + ")</html>";
            JButton theaterButton = new JButton(theaterDetails);
            theaterButton.setPreferredSize(new Dimension(100, 100));
            theatersPanel.add(theaterButton);

            TheaterListener theaterl = new TheaterListener(theater);
            theaterButton.addActionListener(theaterl);
        }

        revalidate();
        repaint();
    }

    // Show each Movie whose name/genre contains the search bar contents, or whose release year matches the contents
    public void showSearchedMovies() {
        moviesPanel.removeAll();

        for (Movie movie : mainFrame.getTicketingSystem().searchMovieByNameGenreReleaseYear(searchBar.getText())) {
            String movieDetails = "<html>" + movie.getName() + "<br>" + movie.getGenre() + "<br>"
                    + movie.getRating() + "<br>" + movie.getReleaseDate().getYear() + "</html>";
            JButton movieButton = new JButton(movieDetails, resizePoster(movie.getIcon()));
            movieButton.setPreferredSize(new Dimension(190, 290));
            movieButton.setVerticalTextPosition(SwingConstants.BOTTOM);
            movieButton.setHorizontalTextPosition(SwingConstants.CENTER);
            moviesPanel.add(movieButton);

            MovieListener moviel = new MovieListener(mainFrame, movie);
            movieButton.addActionListener(moviel);
        }

        revalidate();
        repaint();
    }

    // Show each Theater whose name or city contains the search bar contents
    public void showSearchedTheaters() {
        theatersPanel.removeAll();

        for (Theater theater : mainFrame.getTicketingSystem().searchTheaterByNameCity(searchBar.getText())) {
            String theaterDetails = "<html>" + theater.getName() + "<br>(" + theater.getCity() + ")</html>";
            JButton theaterButton = new JButton(theaterDetails);
            theaterButton.setPreferredSize(new Dimension(100, 100));
            theatersPanel.add(theaterButton);

            TheaterListener theaterl = new TheaterListener(theater);
            theaterButton.addActionListener(theaterl);
        }

        revalidate();
        repaint();
    }

    // Set to defaults
    public void refresh() {
        searchBar.setText("");
        showAllMovies();
        showAllTheaters();
    }

    // TheaterListener is an ActionListener
    // Upon pressing a Theater, this changes the search bar to match the Theater name and city
    // It also displays the Movies that have Showings at the Theater
    class TheaterListener implements ActionListener {
        private final Theater theater;

        public TheaterListener(Theater theater) {
            this.theater = theater;
        }

        public void actionPerformed(ActionEvent e) {
            moviesPanel.removeAll();

            searchBar.setText(theater.getName() + " (" + theater.getCity() + ")");
            List<Movie> movies = new ArrayList<Movie>();

            for (Screening screening : theater.getScreenings()) {
                for (Movie movie : screening.getMovies()) {
                    if (!movies.contains(movie)) {
                        movies.add(movie);
                    }
                }
            }

            for (Movie movie : movies) {
                String movieDetails = "<html>" + movie.getName() + "<br>" + movie.getGenre() + "<br>"
                        + movie.getRating() + "<br>" + movie.getReleaseDate().getYear() + "</html>";
                JButton movieButton = new JButton(movieDetails, resizePoster(movie.getIcon()));
                movieButton.setPreferredSize(new Dimension(190, 290));
                movieButton.setVerticalTextPosition(SwingConstants.BOTTOM);
                movieButton.setHorizontalTextPosition(SwingConstants.CENTER);
                moviesPanel.add(movieButton);

                MovieListener moviel = new MovieListener(mainFrame, movie);
                movieButton.addActionListener(moviel);
            }

            revalidate();
            repaint();
        }
    }

    // SearchListener is an ActionListener
    // If the search bar is empty, it calls refresh()
    // Otherwise, it shows searched Movies and Theaters
    class SearchListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (searchBar.getText().isEmpty()) {
                refresh();
            }
            else {
                showSearchedMovies();
                showSearchedTheaters();
            }
        }
    }

    // AccountListener is an ActionListener
    // Upon pressing the "Account" button, it takes you to the Account page
    private class AccountListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            mainFrame.account();
        }
    }
}
