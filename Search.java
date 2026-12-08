import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import ticketing.*;

public class Search extends JFrame {
    private final JTextField searchBar;
    private final JButton searchButton;
    private final JPanel searchPanel;
    private JPanel moviesPanel;

    public static Movie[] testMovies = {
            new Movie("The Hunger Games",
                    "Action",
                    MovieRating.PG13,
                    142,
                    new Date(),
                    new ImageIcon("images/HungerGamesPoster.jpg")),
    };

    public Search() {
        setTitle("Search for movie, genre, cinema, city, or release year");
        setSize(500, 500);
        setLocation(200, 100);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        searchBar = new JTextField(null, 16);
        searchButton = new JButton("Search");

        searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
        searchPanel.add(searchBar);
        searchPanel.add(searchButton);

        moviesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        showAllMovies();

        JPanel panel = new JPanel(new BorderLayout(10, 20));

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(moviesPanel, BorderLayout.CENTER);
        add(panel);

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
        }

        revalidate();
        repaint();
    }

    public void showSearchedMovies() {
        moviesPanel.removeAll();

        for (Movie movie : testMovies) {
            if (movie.getName().contains(searchBar.getText())) {
                JButton movieButton = new JButton(movie.getName(), movie.getIcon());
                movieButton.setVerticalTextPosition(SwingConstants.BOTTOM);
                movieButton.setHorizontalTextPosition(SwingConstants.CENTER);
                moviesPanel.add(movieButton);
            }
        }

        revalidate();
        repaint();
    }

    class SearchListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            System.out.println(searchBar.getText().length());

            if (searchBar.getText().isEmpty()) {
                showAllMovies();
            }
            else {
                showSearchedMovies();
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new Search();
        frame.setVisible(true);
    }
}
