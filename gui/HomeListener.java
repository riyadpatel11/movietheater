package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// HomeListener is an ActionListener with a MainFrame
// Upon detecting an action, it takes you to the Home (Browse) page
public class HomeListener implements ActionListener {
    private final MainFrame mainFrame;

    public HomeListener(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
    }

    public void actionPerformed(ActionEvent e) {
        mainFrame.browse();
    }
}
