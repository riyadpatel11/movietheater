package gui;

import java.awt.*;
import java.awt.event.*;
import java.io.*;

import javax.swing.*;

import customer.Customer;
import ticketing.TicketingSystem;

// Main window of the map
public class MainFrame extends JFrame{
    private final static String ACCOUNT = "account";
    private final static String SIGN_IN = "sign-in";

    private final CardLayout cardLayout;
    private final JPanel cards;
    private final SearchPanel searchPanel;
    private final AccountPanel accountPanel;
    private final TicketingSystem ticketingSystem;

    private final SignInPanel signInPanel;

    private Customer customer;

    public MainFrame() {
        super("Movie Theater");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 800);

        ticketingSystem = new TicketingSystem();

        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);

        // Add pages
        searchPanel = new SearchPanel(this);
        accountPanel = new AccountPanel(this);
        signInPanel = new SignInPanel(this);

        cards.add(tempSignInPage(), "sign-in");
        cards.add(searchPanel, "search");
        cards.add(accountPanel, "account");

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

    public void signIn(Customer customer) throws IOException, ClassNotFoundException{
        this.customer = customer;
        accountPanel.refresh();
        searchPanel.showAllMovies();
        searchPanel.showAllTheaters();
        showPage("search");
    }

    public void signOut() {
        customer = null;
       showPage(SIGN_IN);
    }

    // REPLACE
    private JPanel tempSignInPage() {
        JPanel panel = new JPanel(new GridBagLayout());
        JButton button = new JButton("Sign In");
        button.addActionListener(new TempSignInListener());
        panel.add(button);
        return panel;
    }

    private class TempSignInListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try{
                signIn(new Customer("Daniel", "daniel@example.com", "password"));
            } catch (Exception ex) {
                System.out.println("Boom" + ex.getMessage());
            }
            
        }
    }
}
