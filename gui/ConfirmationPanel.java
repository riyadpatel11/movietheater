package gui;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;
import javax.swing.*;

import bookable.*;
import theater.IndoorTheater;
import ticketing.*;

// ConfirmationPanel is a JPanel with a MainFrame, a Screening, a List of Tickets, and JComponents
// It displays a confirmation for the customer, the Screening details, and the details of each Ticket
// It has a "Home" button and a "Bookings" button
public class ConfirmationPanel extends JPanel {
    private final MainFrame mainFrame;

    private Screening screening;
    private List<Ticket> tickets;

    private final JPanel confirmationPanel;
    private final JLabel orderConfirmation;
    private final JLabel screeningDetails;
    private final JLabel ticketDetails;

    // Set up the default components
    public ConfirmationPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(10, 20));

        confirmationPanel = new JPanel(new GridLayout(3, 1));
        orderConfirmation = new JLabel();
        screeningDetails = new JLabel();
        ticketDetails = new JLabel();

        orderConfirmation.setHorizontalAlignment(SwingConstants.CENTER);
        screeningDetails.setHorizontalAlignment(SwingConstants.CENTER);
        ticketDetails.setHorizontalAlignment(SwingConstants.CENTER);
        ticketDetails.setHorizontalTextPosition(SwingConstants.RIGHT);

        confirmationPanel.add(orderConfirmation, BorderLayout.NORTH);
        confirmationPanel.add(screeningDetails, BorderLayout.CENTER);
        confirmationPanel.add(ticketDetails, BorderLayout.SOUTH);

        JPanel navigationPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
        JButton homeButton = new JButton("Home");
        JButton bookingButton = new JButton("Bookings");

        navigationPanel.add(homeButton);
        navigationPanel.add(bookingButton);

        add(confirmationPanel, BorderLayout.CENTER);
        add(navigationPanel, BorderLayout.SOUTH);

        HomeListener homel = new HomeListener(mainFrame);
        BookingsListener bookingsl = new BookingsListener(mainFrame);

        homeButton.addActionListener(homel);
        bookingButton.addActionListener(bookingsl);
    }

    // Update components based on Screening and List of Tickets
    public void refresh(Screening screening, List<Ticket> tickets) {
        this.screening = screening;
        this.tickets = tickets;
        boolean indoor = screening.getTheater() instanceof IndoorTheater;

        orderConfirmation.setText("Confirmation for " + tickets.get(0).getCustomer().getName());

        String sDetails = "<html>" + screening.getMovies().get(0).getName();

        if (screening.getMovies().size() > 1) {
            for (int i = 1; i < screening.getMovies().size(); i++) {
                sDetails += " + " + screening.getMovies().get(i).getName();
            }
        }

        LocalDateTime showTime = screening.getShowTime();
        sDetails += "<br>" + showTime.format(DateTimeFormatter.ofPattern("EEE MMM d, h:mm a"));
        sDetails += "<br>" + screening.getTheater().getName() + " (" + screening.getTheater().getCity() + ")</html>";
        screeningDetails.setText(sDetails);

        String tDetails = "<html>" + tickets.get(0).getBookable().getLabel() + ": "
                + String.format("$%.2f", tickets.get(0).getPrice());
        double totalPrice = tickets.get(0).getPrice();

        if (indoor) {
            tDetails += " " + ((Seat) tickets.get(0).getBookable()).getAmenities();
        }

        if (tickets.size() > 1) {
            for (int i = 1; i < tickets.size(); i++) {
                tDetails += "<br>" + tickets.get(i).getBookable().getLabel() + ": "
                        + String.format("$%.2f", tickets.get(i).getPrice());
                totalPrice += tickets.get(i).getPrice();

                if (indoor) {
                    tDetails += " " + ((Seat) tickets.get(i).getBookable()).getAmenities();
                }
            }
        }

        tDetails += "<br>Total: " + String.format("$%.2f", totalPrice) + "</html>";
        ticketDetails.setText(tDetails);
    }
}
