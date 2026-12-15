package gui;

import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;
import javax.swing.*;

import theater.*;
import ticketing.*;

// SnacksPanel is a JPanel with a MainFrame, a ticket, and JComponents
// It displays theater details, snacks and counters, and whether there's an additional fee
// It has a "Home" button and a "Confirm Purchase" button
public class SnacksPanel extends JPanel {
    private final MainFrame mainFrame;

    private Ticket ticket;

    private final JPanel menuPanel;
    private JLabel theaterDetails;
    private final JPanel snacksPanel;
    private JLabel extraFee;

    // Set up the default components for SnacksPanel
    public SnacksPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(10, 20));

        menuPanel = new JPanel(new GridBagLayout());
        theaterDetails = new JLabel();
        snacksPanel = new JPanel(new GridLayout(0, 1));
        extraFee = new JLabel();

        theaterDetails.setHorizontalAlignment(SwingConstants.CENTER);
        extraFee.setHorizontalAlignment(SwingConstants.CENTER);

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        menuPanel.add(theaterDetails, c);
        menuPanel.add(snacksPanel, c);
        menuPanel.add(extraFee, c);

        JPanel navigationPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
        JButton homeButton = new JButton("Home");
        JButton confirmButton = new JButton("Confirm Purchase");

        navigationPanel.add(homeButton);
        navigationPanel.add(confirmButton);

        add(menuPanel, BorderLayout.CENTER);
        add(navigationPanel, BorderLayout.SOUTH);

        HomeListener homel = new HomeListener(mainFrame);
        SnacksConfirmListener snackl = new SnacksConfirmListener();

        homeButton.addActionListener(homel);
        confirmButton.addActionListener(snackl);
    }

    // Update the components based on ticket's Theater
    public void refresh(Ticket ticket) {
        this.ticket = ticket;
        Theater theater = ticket.getScreening().getTheater();

        if (theater instanceof OutdoorTheater) {
            theaterDetails.setText("Delivery menu for " + theater.getName() + " (" + theater.getCity() + ")");
        }
        else {
            theaterDetails.setText("Concession menu for " + theater.getName() + " (" + theater.getCity() + ")");
        }

        snacksPanel.removeAll();

        for (Snack snack : theater.getMenu()) {
            JLabel snackLabel = new JLabel();
            SpinnerNumberModel model = new SpinnerNumberModel(0, 0, 99, 1);
            JSpinner snackCount = new JSpinner(model);

            snackLabel.setText(snack.getName() + ": " + String.format("$%.2f", snack.getPrice()));

            JPanel snackPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
            snackPanel.add(snackLabel);
            snackPanel.add(snackCount);

            snacksPanel.add(snackPanel);
        }

        if (theater instanceof OutdoorTheater) {
            extraFee.setText("Any delivery has an extra " + String.format("$%.2f", Delivery.deliveryFee)
                    + " delivery fee.");
        }
        else {
            extraFee.setText("No extra fee.");
        }
    }

    // Upon selecting at least one Snack, allows you to complete a purchase
    // This adds the selected Snacks to the ticket, saves everything, then takes you to the Manage Bookings tab
    public void buy(List<Snack> snacks) {
        if (snacks.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select at least one snack.");
        }
        else {
            double total = ticket.getScreening().getTheater().buySnacks(snacks);

            int choice = JOptionPane.showConfirmDialog(this, "Buy selected snacks for "
                    + String.format("$%.2f", total) + "?", "Buy snacks", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(this, "You bought the selected snacks for "
                        + String.format("$%.2f", total) + ".");
                ticket.getSnacks().addAll(snacks);
                mainFrame.saveData();
                mainFrame.manageBookings();
            }
        }
    }

    // SnacksConfirmListener is an ActionListener
    // Upon pressing the "Confirm Purchase" button, it creates a List of Snacks based on each counter
    // It calls buy() on these selected Snacks
    private class SnacksConfirmListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            Theater theater = ticket.getScreening().getTheater();
            List<Snack> selectedSnacks = new ArrayList<Snack>();

            for (int i = 0; i < theater.getMenu().size(); i++) {
                JPanel snackPanel = (JPanel) snacksPanel.getComponent(i);
                JSpinner snackCount = (JSpinner) snackPanel.getComponent(1);

                for (int j = 0; j < (int) snackCount.getValue(); j++) {
                    selectedSnacks.add(theater.getMenu().get(i));
                }
            }

            buy(selectedSnacks);
        }
    }
}
