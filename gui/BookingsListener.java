package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// BookingsListener is an ActionListener
// Upon detecting an action, it takes you to the Manage Bookings tab
public class BookingsListener implements ActionListener {
    private MainFrame mainFrame;

    public BookingsListener(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
    }

    public void actionPerformed(ActionEvent e) {
        mainFrame.manageBookings();
    }
}
