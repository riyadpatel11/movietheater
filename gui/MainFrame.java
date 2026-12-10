package gui;

import java.awt.*;
import java.awt.event.*;
import java.io.IOException;

import javax.swing.*;

import customer.Customer;
import persistence.DataStore;
import ticketing.TicketingSystem;

// Main window of the map
public class MainFrame extends JFrame{
    public final static String ACCOUNT = "account";
    public final static String SIGN_IN = "sign-in";
    public final static String SIGN_UP = "sign-up";
    public final static String SEARCH = "search";

    private final CardLayout cardLayout;
    private final JPanel cards;

    private final SignInPanel signInPanel;
    private final SignUpPanel signUpPanel;
    private final SearchPanel searchPanel;
    private final AccountPanel accountPanel;

    private final TicketingSystem ticketingSystem;
    private Customer customer;

    public MainFrame() {
        super("Movie Theater");
        setSize(1000, 800);
        setLocationRelativeTo(null);

        // load the ticketing system if a saved version exists
        TicketingSystem loaded = DataStore.load();
        if (loaded == null) {
            loaded = new TicketingSystem();
        }
        ticketingSystem = loaded;
        saveData();

        // save everything when window is closed
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new CloseListener());

        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);

        // Add pages
        searchPanel = new SearchPanel(this);
        accountPanel = new AccountPanel(this);
        signInPanel = new SignInPanel(this);
        signUpPanel = new SignUpPanel(this);

        cards.add(signInPanel, SIGN_IN);
        cards.add(signUpPanel, SIGN_UP);
        cards.add(searchPanel, SEARCH);
        cards.add(accountPanel, ACCOUNT);

        add(cards);
        showPage(SIGN_IN);
    }

    public void showPage(String name) {
        cardLayout.show(cards, name);
    }

    public Customer getCustomer() {
        return customer;
    }

    public TicketingSystem getTicketingSystem() {
        return ticketingSystem;
    }

    public void signIn(Customer customer) {
        this.customer = customer;
        accountPanel.refresh();
        searchPanel.showAllMovies();
        searchPanel.showAllTheaters();
        showPage(SEARCH);
    }

    public void signOut() {
        customer = null;
        signInPanel.clear();
        signUpPanel.clear();
        showPage(SIGN_IN);
    }

    // helper fucntion that saves all data to file, uses DataLoader.save()
    // pages call it after chnaging any data in the system
    public void saveData() {
        try {
            DataStore.save(ticketingSystem);
        } catch (IOException e) {
            System.out.println("Could not save data " + e.getMessage());
        }
    }

    // saves all of data when window is closed
    private class CloseListener extends WindowAdapter {
        public void windowClosing(WindowEvent e) {
            saveData();
            dispose();
            System.exit(0);
        }
    }
}
