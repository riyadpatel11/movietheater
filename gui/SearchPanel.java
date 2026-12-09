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

        moviesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        showAllMovies();

        theatersPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        showAllTheaters();

        add(searchPanel, BorderLayout.NORTH);
        add(moviesPanel, BorderLayout.CENTER);
        add(theatersPanel, BorderLayout.SOUTH);

        HomeListener homel = new HomeListener();
        SearchListener searchl = new SearchListener();
        AccountListener accountl = new AccountListener();

        homeButton.addActionListener(homel);
        searchButton.addActionListener(searchl);
        accountButton.addActionListener(accountl);
    }

    public void showAllMovies() {
        moviesPanel.removeAll();

        for (Movie movie : mainFrame.getTicketingSystem().getMovies()) {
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

        for (Theater theater : mainFrame.getTicketingSystem().getTheaters()) {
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

        for (Movie movie : mainFrame.getTicketingSystem().searchMovieByNameGenreReleaseYear(searchBar.getText())) {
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

    public void showSearchedTheaters() {
        theatersPanel.removeAll();

        for (Theater theater : mainFrame.getTicketingSystem().searchTheaterByNameCity(searchBar.getText())) {
            JButton theaterButton = new JButton(theater.getName());
            theatersPanel.add(theaterButton);

            TheaterListener theaterl = new TheaterListener();
            theaterButton.addActionListener(theaterl);
        }

        revalidate();
        repaint();
    }

    class MovieListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            System.out.println("This button should take you to the Booking page for "
                    + ((JButton) e.getSource()).getText());
        }
    }

    class TheaterListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            System.out.println("This button should take you to the Booking(?) page for "
                    + ((JButton) e.getSource()).getText());
        }
    }

    class HomeListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            System.out.println("This button should take you to the Browse page");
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

    class AccountListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            mainFrame.showPage("account");
        }
    }
}
