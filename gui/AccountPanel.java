package gui;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

import customer.Customer;


// Account Page for GUI: who is signed in, upgrade panel, can change password and manage bookings
public class AccountPanel extends JPanel{
    private final MainFrame mainFrame;

    private final JLabel nameLabel;
    private final JLabel emailLabel;
    private final JLabel tierLabel;

    // keep tabs as fields to be able to refresh them
    private final UpgradePanel upgradePanel;
    private final ManageBookingsPanel bookingsPanel;
    private final ChangePasswordPanel passwordPanel;


    public AccountPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        // header: user who is signed-in
        JPanel header = new JPanel(new GridLayout(2, 1));
        JLabel title = new JLabel("My Account");

        title.setFont(title.getFont().deriveFont(Font.BOLD, 16f));

        nameLabel = new JLabel();
        emailLabel = new JLabel();
        tierLabel = new JLabel();

        JPanel info = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        info.add(nameLabel);
        info.add(emailLabel);
        info.add(tierLabel);

        header.add(title);
        header.add(info);
        add(header, BorderLayout.NORTH);

        // tabs
        upgradePanel = new UpgradePanel(mainFrame, this);
        passwordPanel = new ChangePasswordPanel(mainFrame, this);
        bookingsPanel = new ManageBookingsPanel(mainFrame, this);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Upgrade to Preferred", upgradePanel);
        tabs.addTab("Manage Bookings", bookingsPanel);
        tabs.addTab("Change Password", passwordPanel);
        
        add(tabs, BorderLayout.CENTER);

        // back and sign out button
        JButton homeButton = new JButton("Home");
        HomeListener homeListener = new HomeListener();
        homeButton.addActionListener(homeListener);

        JButton signOutButton = new JButton("Sign Out");
        SignOutListener signOutListener = new SignOutListener();
        signOutButton.addActionListener(signOutListener);

        JPanel footer = new JPanel(new FlowLayout());
        footer.add(homeButton);
        footer.add(signOutButton);
        add(footer, BorderLayout.SOUTH);

        refresh();
    }

    public void refresh() {
        Customer customer = mainFrame.getCustomer();
        if (customer == null) {
            return;
        }

        nameLabel.setText("Name: " + customer.getName());
        emailLabel.setText("Email: " + customer.getEmail());
        tierLabel.setText("Tier: " + customer.getService().getTierName());

        upgradePanel.refresh();
        bookingsPanel.refresh();
        passwordPanel.refresh();
    }

    private void signOut() {
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to sign out?", "Sign Out", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            mainFrame.signOut();
        }
    }


    // Listner used for Sign Out button
    private class SignOutListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            signOut();
        }
    }

    private class HomeListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            mainFrame.signIn(mainFrame.getCustomer());
        }
    }
}
