package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.time.LocalDate;

import theater.*;
import ticketing.*;

public class SearchPanel extends JPanel {
    private final MainFrame mainFrame;

    private final JTextField searchBar;
    private final JPanel moviesPanel;
    private final JPanel theatersPanel;

    public static Movie[] testMovies = {
            new Movie("The Hunger Games",
                    "Action",
                    MovieRating.PG13,
                    142,
                    LocalDate.of(2026, 12, 1),
                    new ImageIcon("images/HungerGamesPoster.jpg"))};

    public static Theater[] testTheaters = {
            new IndoorTheater("Regal Cinema",
                    "Boston",
                    new ArrayList<>(),
                    new ArrayList<>(),
                    new ArrayList<>())};

    public SearchPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(10, 20));

        searchBar = new JTextField(null, 16);
        JButton searchButton = new JButton("Search");

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
        searchPanel.add(searchBar);
        searchPanel.add(searchButton);

        moviesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        showAllMovies();

        theatersPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        showAllTheaters();

        add(searchPanel, BorderLayout.NORTH);
        add(moviesPanel, BorderLayout.CENTER);
        add(theatersPanel, BorderLayout.SOUTH);

        SearchListener searchl = new SearchListener();
        searchButton.addActionListener(searchl);
    }

    public void showAllMovies() {
        moviesPanel.removeAll();

        for (Movie movie : testMovies) {
            JButton movieButton = new JButton(movie.getName(), movie.getIcon());
            movieButton.setVerticalTextPosition(SwingConstants.BOTTOM);
            movieButton.setHorizontalTextPosition(SwingConstants.CENTER);
            moviesPanel.add(movieButton);

            MovieListener moviel = new MovieListener();
            movieButton.addActionListener(moviel);
        }

        revalidate();
        repaint();
    }

    public void showAllTheaters() {
        theatersPanel.removeAll();

        for (Theater theater : testTheaters) {
            JButton theaterButton = new JButton(theater.getName());
            theatersPanel.add(theaterButton);

            TheaterListener theaterl = new TheaterListener();
            theaterButton.addActionListener(theaterl);
        }

        revalidate();
        repaint();
    }

    public void showSearchedMovies() {
        moviesPanel.removeAll();

        for (Movie movie : testMovies) {
            if (movie.getName().toLowerCase().contains(searchBar.getText().toLowerCase())) {
                JButton movieButton = new JButton(movie.getName(), movie.getIcon());
                movieButton.setVerticalTextPosition(SwingConstants.BOTTOM);
                movieButton.setHorizontalTextPosition(SwingConstants.CENTER);
                moviesPanel.add(movieButton);

                MovieListener moviel = new MovieListener();
                movieButton.addActionListener(moviel);
            }
        }

        revalidate();
        repaint();
    }

    public void showSearchedTheaters() {
        theatersPanel.removeAll();

        for (Theater theater : testTheaters) {
            if (theater.getName().toLowerCase().contains(searchBar.getText().toLowerCase())
            || theater.getCity().toLowerCase().contains(searchBar.getText().toLowerCase())) {
                JButton theaterButton = new JButton(theater.getName());
                theatersPanel.add(theaterButton);

                TheaterListener theaterl = new TheaterListener();
                theaterButton.addActionListener(theaterl);
            }
        }

        revalidate();
        repaint();
    }

    class MovieListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            System.out.println(((JButton) e.getSource()).getText());
        }
    }

    class TheaterListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            System.out.println(((JButton) e.getSource()).getText());
        }
    }

    class SearchListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (searchBar.getText().isEmpty()) {
                showAllMovies();
                showAllTheaters();
            }
            else {
                showSearchedMovies();
                showSearchedTheaters();
            }
        }
    }
}
