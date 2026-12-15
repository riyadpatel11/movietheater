package gui;

import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.List;
import javax.swing.*;

import bookable.*;
import customer.Customer;
import persistence.DataStore;
import theater.*;
import ticketing.*;

// Main window of the map
public class MainFrame extends JFrame{
    public final static String ACCOUNT = "account";
    public final static String SIGN_IN = "sign-in";
    public final static String SIGN_UP = "sign-up";
    public final static String SEARCH = "search";
    public final static String BROWSE = "browse";
    public final static String SCREENINGS = "screenings";
    public final static String MAKEBOOKING = "makebooking";
    public final static String CONFIRMATION = "confirmation";
    public final static String SNACKS = "snacks";

    private final CardLayout cardLayout;
    private final JPanel cards;

    private final SignInPanel signInPanel;
    private final SignUpPanel signUpPanel;
    private final SearchPanel searchPanel;
    private final AccountPanel accountPanel;
    private final BrowsePanel browsePanel;
    private final ScreeningsPanel screeningsPanel;
    private final MakeBookingPanel makeBookingPanel;
    private final ConfirmationPanel confirmationPanel;
    private final SnacksPanel snacksPanel;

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
        browsePanel = new BrowsePanel(this);
        screeningsPanel = new ScreeningsPanel(this);
        makeBookingPanel = new MakeBookingPanel(this);
        confirmationPanel = new ConfirmationPanel(this);
        snacksPanel = new SnacksPanel(this);

        cards.add(signInPanel, SIGN_IN);
        cards.add(signUpPanel, SIGN_UP);
        cards.add(searchPanel, SEARCH);
        cards.add(accountPanel, ACCOUNT);
        cards.add(browsePanel, BROWSE);
        cards.add(screeningsPanel, SCREENINGS);
        cards.add(makeBookingPanel, MAKEBOOKING);
        cards.add(confirmationPanel, CONFIRMATION);
        cards.add(snacksPanel, SNACKS);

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
        browse();
    }

    public void signOut() {
        customer = null;
        signInPanel.clear();
        signUpPanel.clear();
        showPage(SIGN_IN);
    }

    public void browse() {
        browsePanel.refresh();
        showPage(BROWSE);
    }

    public void search() {
        searchPanel.refresh();
        showPage(SEARCH);
    }

    public void screenings(Movie movie) {
        screeningsPanel.refresh(movie);
        showPage(SCREENINGS);
    }

    public void booking(Screening screening) {
        makeBookingPanel.refresh(screening);
        showPage(MAKEBOOKING);
    }

    public void account() {
        accountPanel.refresh();
        showPage(ACCOUNT);
    }

    public void manageBookings() {
        accountPanel.getTabs().setSelectedIndex(1);
        account();
    }

    public void confirmation(Screening screening, List<Ticket> tickets) {
        confirmationPanel.refresh(screening, tickets);
        showPage(CONFIRMATION);
    }

    public void snacks(Ticket ticket) {
        snacksPanel.refresh(ticket);
        showPage(SNACKS); //MARK: UPDATE
    }

    // helper function that saves all data to file, uses DataLoader.save()
    // pages call it after changing any data in the system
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
