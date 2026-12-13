package gui;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

import ticketing.Movie;

/*
 * Browse Page/Home Page for GUI: This is the first page that the user sees after signing in. 
 * Presents a list of Movies so a user can see what is available. Clicking on a movie will 
 * take you to the Screenings page. The Browse page also contains a header with the search 
 * button and the account button.
 */
public class BrowsePanel extends JPanel {
    private final MainFrame mainFrame;
    private final JPanel resultsPanel;

    public BrowsePanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        //NORTH: header
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton searchButton = new JButton("Search");
        JButton accountButton = new JButton("Account");
        searchButton.addActionListener(e -> mainFrame.showPage(MainFrame.SEARCH));
        accountButton.addActionListener(e -> mainFrame.showPage(MainFrame.ACCOUNT));
        
        header.add(new JLabel("Browse Movies"));
        header.add(searchButton, BorderLayout.EAST);
        header.add(accountButton, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        //CENTER: scroll pane
        resultsPanel = new JPanel(new GridLayout(0, 3, 10, 10));
        add(new JScrollPane(resultsPanel), BorderLayout.CENTER);
    }

    //standardize poster size
    private ImageIcon resizePoster(ImageIcon original) {
        Image image = original.getImage().getScaledInstance(160, 240, Image.SCALE_SMOOTH);

        return new ImageIcon(image);
    }

    //load the movies and fix them into the center of the button so
    //they look uniform and can be clickable
    public void refresh() {
        resultsPanel.removeAll();

        for (Movie movie : mainFrame.getTicketingSystem().getMovies()) {
            JButton movieButton = new JButton(movie.getName(), resizePoster(movie.getIcon()));
            
            movieButton.setPreferredSize(new Dimension(190, 290));
            movieButton.setVerticalTextPosition(SwingConstants.BOTTOM);
            movieButton.setHorizontalTextPosition(SwingConstants.CENTER);
            movieButton.addActionListener(new MovieListener(movie));
            
            resultsPanel.add(movieButton);
        }

        resultsPanel.revalidate();
        resultsPanel.repaint();
    }

    //listener used for each movie button
    private class MovieListener implements ActionListener {
        private final Movie movie;

        public MovieListener(Movie movie) { this.movie = movie; }

        public void actionPerformed(ActionEvent e) {
            mainFrame.screenings(movie);
        }
    }
}
