package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BookingsListener implements ActionListener {
    private MainFrame mainFrame;

    public BookingsListener(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
    }

    public void actionPerformed(ActionEvent e) {
        mainFrame.manageBookings();
    }
}
