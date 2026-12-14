package gui;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;
import javax.swing.*;

import theater.Snack;
import ticketing.*;

public class ConfirmationPanel extends JPanel {
    private final MainFrame mainFrame;

    private Screening screening;
    private List<Ticket> tickets;

    private final JPanel confirmationPanel;
    private JLabel orderConfirmation;
    private JLabel screeningDetails;
    private JLabel ticketDetails;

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

        confirmationPanel.add(orderConfirmation, BorderLayout.NORTH);
        confirmationPanel.add(screeningDetails, BorderLayout.CENTER);
        confirmationPanel.add(ticketDetails, BorderLayout.SOUTH);

        JPanel navigationPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
        JButton homeButton = new JButton("Home");
        JButton snackButton = new JButton("Snacks");

        navigationPanel.add(homeButton);
        navigationPanel.add(snackButton);

        add(confirmationPanel, BorderLayout.CENTER);
        add(navigationPanel, BorderLayout.SOUTH);

        HomeListener homel = new HomeListener();
        SnackListener snackl = new SnackListener();

        homeButton.addActionListener(homel);
        snackButton.addActionListener(snackl);
    }

    public void refresh(Screening screening, List<Ticket> tickets) {
        this.screening = screening;
        this.tickets = tickets;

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

        if (tickets.size() > 1) {
            for (int i = 1; i < tickets.size(); i++) {
                tDetails += "<br>" + tickets.get(i).getBookable().getLabel() + ": "
                        + String.format("$%.2f", tickets.get(i).getPrice());
                totalPrice += tickets.get(i).getPrice();
            }
        }

        tDetails += "<br>Total: " + String.format("$%.2f", totalPrice) + "</html>";
        ticketDetails.setText(tDetails);
    }

    class HomeListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            mainFrame.browse();
        }
    }

    class SnackListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
//            mainFrame.snacks(screening.getTheater());
        }
    }
}
