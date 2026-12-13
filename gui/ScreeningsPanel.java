package gui;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.Map;
import java.util.List;
import java.time.format.DateTimeFormatter;

import ticketing.*;
import theater.*;

/*
 * Screenings Page for GUI: This is the page where a user can select a screening
 * for a movie. This page can be viewed once a movie is selected either from the
 * Browse page or the Search page. It will display a list of the available screenings
 * grouped by the theater they are available at. Selecting a screening will navigate
 * to the MakeBooking page. The user can also navigate back to the Browse page from
 * this page.
 */
public class ScreeningsPanel extends JPanel {
    private final MainFrame mainFrame;
    private final JPanel resultsPanel;
    private final JLabel movieTitle;

    public ScreeningsPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        //NORTH: header
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton homeButton = new JButton("Home");
        homeButton.addActionListener(e -> mainFrame.showPage(MainFrame.BROWSE));

        movieTitle = new JLabel();

        header.add(homeButton, BorderLayout.WEST);
        header.add(movieTitle, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);

        //CENTER: scroll pane
        resultsPanel = new JPanel();
        resultsPanel.setLayout(new BoxLayout(resultsPanel, BoxLayout.Y_AXIS));
        add(new JScrollPane(resultsPanel), BorderLayout.CENTER);
    }

    //load the screenings
    public void refresh(Movie movie) {
        resultsPanel.removeAll();

        movieTitle.setText(movie.getName());
        Map<Theater, List<Screening>> screenings = mainFrame.getTicketingSystem().getScreeningsForMovie(movie);

        //display a message if no screenings are available
        if (screenings.isEmpty()) {
            resultsPanel.add(new JLabel("No upcoming screenings available."));
        }

        //create a separate section for each theater
        for (Map.Entry<Theater, List<Screening>> entry : screenings.entrySet()) {
            JPanel theaterPanel = new JPanel();
            theaterPanel.setLayout(new BoxLayout(theaterPanel, BoxLayout.Y_AXIS));
        
            //theater name
            Theater theater = entry.getKey();
            JLabel theaterName = new JLabel(theater.getName());
            theaterPanel.add(theaterName);

            //create buttons for each screening
            for (Screening screening : entry.getValue()) {
                String showTime = screening.getShowTime().format(DateTimeFormatter.ofPattern("EEE, MMM d 'at' h:mm a"));

                JButton screeningButton = new JButton(showTime);
                screeningButton.addActionListener(new ScreeningsListener(screening));

                theaterPanel.add(screeningButton);
            }

            resultsPanel.add(theaterPanel);
        }

        resultsPanel.revalidate();
        resultsPanel.repaint();
    }

    private class ScreeningsListener implements ActionListener {
        private final Screening screening;
        
        public ScreeningsListener(Screening screening) { this.screening = screening; }

        //pass the screening into the MakeBooking page 
        public void actionPerformed(ActionEvent e) {
            mainFrame.booking(screening);
        }
    }
}
