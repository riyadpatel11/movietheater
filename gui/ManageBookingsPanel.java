package gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import customer.Customer;
import theater.Snack;
import ticketing.Movie;
import ticketing.Screening;
import ticketing.Ticket;

// Manage bookings tab in AccountPanel, can view and cancel tickets
public class ManageBookingsPanel extends JPanel {
    private static final String[] COLUMN_NAMES = {"Ticket #", "Movie", "Cinema", "Time", "Spot", "Snacks", "Price"};
    private static DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("EEE MMM d, h:mm a");

    private MainFrame mainFrame;

    private DefaultTableModel tableModel;
    private JTable bookingsTable;
    private List<Ticket> tickets;

    public ManageBookingsPanel(MainFrame mainFrame, AccountPanel accountPanel) {
        this.mainFrame = mainFrame;
        this.tickets = new ArrayList<>();

        setLayout(new BorderLayout(10,10));

        tableModel = new DefaultTableModel(COLUMN_NAMES, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        bookingsTable = new JTable(tableModel);
        bookingsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        int[] widths = {60, 200, 220, 150, 120, 70};
        for (int i = 0;i < widths.length;i++) {
            bookingsTable.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }

        add(new JScrollPane(bookingsTable));

        JButton snacksButton = new JButton("Buy snacks at selected theater");
        SnacksListener snacksListener = new SnacksListener();
        snacksButton.addActionListener(snacksListener);
        
        // cancel booking button
        JButton cancelButton = new JButton("Cancel selected booking");
        CancelListener cancelListener = new CancelListener();
        cancelButton.addActionListener(cancelListener);

        JPanel footer = new JPanel(new FlowLayout());
        footer.add(snacksButton);
        footer.add(cancelButton);
        add(footer, BorderLayout.SOUTH);
    }

    public void refresh() {
        Customer customer = mainFrame.getCustomer();
        if (customer == null) {
            return ;
        }

        tableModel.setRowCount(0);
        tickets.clear();
        
        for (Ticket ticket: customer.getTickets()) {
            Screening screening = ticket.getScreening();

            Object[] row = {
                    ticket.getTicketID(),
                    getMovieNames(screening),
                    screening.getTheater().getName() + " (" + screening.getTheater().getCity() + ")",
                    screening.getShowTime().format(TIME_FORMAT),
                    ticket.getBookable().getLabel(),
                    getSnackNames(ticket.getSnacks()),
                    String.format("$%.2f", ticket.getPrice())
            };
            tableModel.addRow(row);
            tickets.add(ticket);
        }
    }

    // helper method to get movies shown in screening
    private String getMovieNames(Screening screening) {
        String names = "";
        for (Movie movie: screening.getMovies()) {
            if (!names.isEmpty()) {
                names += " + ";
            }
            names += movie.getName();
        }

        return names;
    }

    private void buySnacks(){
        int row = bookingsTable.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a booking to buy snacks for.");
            return;
        }

        Ticket ticket = tickets.get(row);
        mainFrame.snacks(ticket);
    }

    private String getSnackNames(List<Snack> snacks) {
        String names = "";

        for (Snack snack : snacks) {
            if (!names.isEmpty()) {
                names += " + ";
            }

            names += snack.getName();
        }

        return names;
    }

    // cancel a booking corresponding to a selected row in the table
    private void cancelBooking(){
        int row = bookingsTable.getSelectedRow();
        if (row<0) {
            JOptionPane.showMessageDialog(this, "Please select a booking to cancel.");
            return;
        }

        Ticket ticket = tickets.get(row);
        if (!ticket.isValid()) {
            JOptionPane.showMessageDialog(this, "This ticket cannot be cancelled because the show has already started.");
            return;
        }

        // refund depends on the tier of customer
        String refundMessage;
        if (mainFrame.getCustomer().getService().hasFreeCancellation()) {
            refundMessage = "You will get a full refund of " + String.format("$%.2f", ticket.getPrice()) + ".";
           
        } else {
            refundMessage = "Basic members do not get a refund. Upgrade to Preferred for free cancellation.";
        }

        int choice = JOptionPane.showConfirmDialog(this, "Cancel ticket #" + ticket.getTicketID() + "?\n" + refundMessage, "Cancel Booking", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            // TicketingSystem cancels the ticket and frees up the spot
            if (mainFrame.getTicketingSystem().cancelTicket(ticket)) {
                mainFrame.saveData();
                JOptionPane.showMessageDialog(this, "Successfully cancelled the booking.");
            } else {
                JOptionPane.showMessageDialog(this, "This booking could not be cancelled.");
            }

            refresh();
        }
    }

    private class SnacksListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            buySnacks();
        }
    }

    // Listener used for cancel button
    private class CancelListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            cancelBooking();
        }
    }
}
