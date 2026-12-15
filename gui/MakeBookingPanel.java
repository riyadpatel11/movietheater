package gui;

import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import javax.swing.*;

import ticketing.*;
import bookable.*;

/*
 * MakeBooking Page for GUI: This is the page where the user can select a seat or
 * multiple seats to book for a screening. This page is available once a user selects
 * a screening. The user can also return to the Screenings page from here or continue 
 * to the Snacks page after they have selected at least one seat. 
 */
public class MakeBookingPanel extends JPanel {
    private final MainFrame mainFrame;

    private Screening screening;
    private final List<Bookable> selectedSeats;

    private final JPanel seatsPanel;
    private final JPanel screenPanel;
    private final JPanel theaterPanel;
    private final JLabel availableLabel;
    private final JLabel selectedLabel;
    private final JLabel screenLabel;
    private final JButton confirmButton;

    public MakeBookingPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        selectedSeats = new ArrayList<>();

        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        //NORTH: header
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backButton = new JButton("Back");
        JButton homeButton = new JButton("Home");
        confirmButton = new JButton("Confirm");
        
        backButton.addActionListener(e -> mainFrame.showPage(MainFrame.SCREENINGS));
        homeButton.addActionListener(e -> mainFrame.browse());
        confirmButton.addActionListener(new MakeBookingListener());

        //create the seat counters to display in the header
        JPanel counters = new JPanel(new GridLayout(2, 1));
        availableLabel = new JLabel();
        selectedLabel = new JLabel();

        counters.add(availableLabel);
        counters.add(selectedLabel);

        //add buttons and counters to header
        header.add(homeButton, BorderLayout.WEST);
        header.add(backButton, BorderLayout.WEST);
        header.add(counters, BorderLayout.EAST);
        header.add(confirmButton, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        //CENTER: theater seating
        //add a panel and label to indicate where the screen is
        screenPanel = new JPanel();
        seatsPanel = new JPanel();
        screenLabel = new JLabel("SCREEN");

        screenPanel.setBackground(Color.DARK_GRAY);
        screenPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        screenLabel.setForeground(Color.WHITE);
        screenLabel.setFont(new Font("Arial", Font.BOLD, 16));

        screenPanel.add(screenLabel);

        //combine the screen and the seats into one panel
        theaterPanel = new JPanel(new BorderLayout(10, 10));
        theaterPanel.add(screenPanel, BorderLayout.NORTH);
        theaterPanel.add(new JScrollPane(seatsPanel), BorderLayout.CENTER);

        add(theaterPanel, BorderLayout.CENTER);
    }

    public void refresh(Screening screening) {
        this.screening = screening;
        selectedSeats.clear();

        seatsPanel.removeAll();
        confirmButton.setEnabled(false); //gray out until a seat is selected

        List<Bookable> allSeats = screening.getTheater().getSpots();
        List<Bookable> availableSeats = screening.getAvailableBookables();

        //for an indoor theater, group seats by row
        if (!allSeats.isEmpty() && allSeats.get(0) instanceof Seat) { 
            seatsPanel.setLayout(new BoxLayout(seatsPanel, BoxLayout.Y_AXIS));

            Map<Character, List<Bookable>> rows = new TreeMap<>();

            for (Bookable seat : allSeats) {
                Seat indoorSeat = (Seat) seat;

                rows.computeIfAbsent(indoorSeat.getRow(), k -> new ArrayList<>()).add(seat);
            }

            //create a separate panel for each row
            for (Map.Entry<Character, List<Bookable>> entry : rows.entrySet()) {
                JPanel rowPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));

                //add row label
                rowPanel.add(new JLabel("Row " + entry.getKey()));

                //add all seats belonging to this row
                for (Bookable seat : entry.getValue()) {
                    rowPanel.add(createSeatButton(seat, availableSeats));
                }

                seatsPanel.add(rowPanel);
            }
        } else {
            //drive-in and outdoor theaters have a grid layout instead 
            seatsPanel.setLayout(new GridLayout(0, 8, 8, 8));

            for (Bookable seat : allSeats) {
                seatsPanel.add(createSeatButton(seat, availableSeats));
            }
        }

        seatsPanel.revalidate();
        seatsPanel.repaint();

        availableLabel.setText("Available: " + screening.getAvailableCount() + " / " + screening.getTheater().getSpots().size());
        selectedLabel.setText("Selected: " + selectedSeats.size() + " | Remaining selection capacity: " + (screening.getAvailableCount() - selectedSeats.size()));
    }

    //creates the seat with the right color
    private JButton createSeatButton(Bookable seat, List<Bookable> availableSeats) {
        JButton seatButton = new JButton(seat.getId());

        if (availableSeats.contains(seat)) {
            seatButton.setBackground(getSeatColor(seat));
            seatButton.setOpaque(true);
            seatButton.setBorderPainted(false);

            seatButton.addActionListener(e -> toggleSeat(seat, seatButton));
        } else {
            seatButton.setBackground(Color.LIGHT_GRAY);
            seatButton.setOpaque(true);
            seatButton.setEnabled(false);
        }

        double price = mainFrame.getCustomer().getPriceFor(seat);
        seatButton.setToolTipText(String.format("%s - $%.2f", seat.getLabel(), price));

        return seatButton;
    }

    //manage seat color to display between basic, enhanced, and luxury seating options for indoor theater
    private Color getSeatColor(Bookable seat) {
        if (seat instanceof LuxurySeat) {
            return new Color(255, 215, 0); //gold
        } else if (seat instanceof EnhancedSeat) {
            return new Color(128, 0, 128); //purple
        }
        else if (seat instanceof BasicSeat) {
            return new Color(144, 238, 144); //green
        }

        return Color.LIGHT_GRAY;
    }

    private void toggleSeat(Bookable seat, JButton seatButton) {
        //remove seat from selection if unselected and toggle color
        if (selectedSeats.contains(seat)) {
            selectedSeats.remove(seat);
            seatButton.setBackground(getSeatColor(seat));
        } else {
            int availableCount = screening.getAvailableCount();

            //prevent selecting more seats than there are available
            if (selectedSeats.size() >= availableCount) {
                JOptionPane.showMessageDialog(this, "You cannot select more seats than are available.");
                return;
            }

            //add seat to selection and toggle color
            selectedSeats.add(seat);
            seatButton.setBackground(new Color(100, 149, 237));
        }

        //display the availability
        availableLabel.setText("Available: " + screening.getAvailableCount() + " / " + screening.getTheater().getSpots().size());
        selectedLabel.setText("Selected: " + selectedSeats.size() + " | Remaining selection capacity: " + (screening.getAvailableCount() - selectedSeats.size()));

        //keep button grayed out until they select a seat so selection is never empty
        confirmButton.setEnabled(!selectedSeats.isEmpty());
    }
    
    //navigate to the confirmation page
    private class MakeBookingListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            List<Ticket> tickets = mainFrame.getTicketingSystem().bookGroupTickets(mainFrame.getCustomer(), screening,
                    new ArrayList<>(selectedSeats));

            mainFrame.saveData();
            mainFrame.confirmation(screening, tickets);
        }
    }
}
