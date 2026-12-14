package gui;

import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;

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
    private final JLabel availableLabel;
    private final JLabel selectedLabel;
    private final JButton nextButton;

    public MakeBookingPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        selectedSeats = new ArrayList<>();

        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        //NORTH: header
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backButton = new JButton("Back");
        JButton homeButton = new JButton("Home");
        nextButton = new JButton("Next");
        
        backButton.addActionListener(e -> mainFrame.showPage(MainFrame.SCREENINGS));
        homeButton.addActionListener(e -> mainFrame.browse());
        nextButton.addActionListener(new MakeBookingListener());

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
        header.add(nextButton, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        //CENTER: theater seating
        seatsPanel = new JPanel();
        add(new JScrollPane(seatsPanel), BorderLayout.CENTER);
    }

    public void refresh(Screening screening) {
        this.screening = screening;
        selectedSeats.clear();

        seatsPanel.removeAll();
        nextButton.setEnabled(false); //gray out until a seat is selected

        List<Bookable> allSeats = screening.getTheater().getSpots();
        List<Bookable> availableSeats = screening.getAvailableBookables();

        //seats are displayed in a grid that's color coded based on availability
        int columns = 8;
        seatsPanel.setLayout(new GridLayout(0, columns, 8, 8));

        for (Bookable seat : allSeats) {
            JButton seatButton = new JButton(seat.getId());

            //if seat is available, set color to green; otherwise, show as grayed out
            if (availableSeats.contains(seat)) {
                seatButton.setBackground(new Color(144, 238, 144));
                seatButton.setOpaque(true);
                seatButton.setBorderPainted(false);

                seatButton.addActionListener(e -> toggleSeat(seat, seatButton));
            } else {
                seatButton.setBackground(Color.LIGHT_GRAY);
                seatButton.setOpaque(true);
                seatButton.setEnabled(false);
            }

            seatButton.setToolTipText(seat.toString()); //shows price when you hover over a seat
            seatsPanel.add(seatButton);
        }

        availableLabel.setText("Available: " + screening.getAvailableCount() + " / " + screening.getTheater().getSpots().size());
        selectedLabel.setText("Selected: " + selectedSeats.size() + " | Remaining selection capacity: " + (screening.getAvailableCount() - selectedSeats.size()));
    }

    private void toggleSeat(Bookable seat, JButton seatButton) {
        //remove seat from selection if unselected and toggle color
        if (selectedSeats.contains(seat)) {
            selectedSeats.remove(seat);
            seatButton.setBackground(new Color(144, 238, 144));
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
        nextButton.setEnabled(!selectedSeats.isEmpty());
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
