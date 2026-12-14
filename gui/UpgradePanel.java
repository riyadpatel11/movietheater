package gui;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

import customer.BasicService;
import customer.Customer;
import customer.CustomerService;
import customer.PreferredService;

// Upgrade to preferred tab in AccountPanel
public class UpgradePanel extends JPanel{
    private MainFrame mainFrame;
    private AccountPanel accountPanel;
    
    private JLabel statusLabel;
    private JButton upgradeButton;

    public UpgradePanel(MainFrame mainFrame, AccountPanel accountPanel) {
        this.mainFrame = mainFrame;
        this.accountPanel = accountPanel;

        setLayout(new BorderLayout(10,10));

        // tier of customer now
        statusLabel = new JLabel();
        add(statusLabel, BorderLayout.NORTH);


        JPanel panel = new JPanel(new GridLayout(1, 2));
        

        panel.add(createTierPanel(new BasicService()));
        panel.add(createTierPanel(new PreferredService()));

        // upgrade button
        upgradeButton = new JButton("Upgrade Tier ($" + PreferredService.UPGRADE_PRICE + ")");
        UpgradeListener upgradeListener = new UpgradeListener();
        upgradeButton.addActionListener(upgradeListener);
        JPanel footer = new JPanel(new FlowLayout());
        footer.add(upgradeButton);

        
        add(panel);
        add(footer, BorderLayout.SOUTH);
    }

    // helper method to create a panel for a tier listing its benefits
    private JPanel createTierPanel(CustomerService tier) {
        JPanel tierPanel = new JPanel();
        tierPanel.setLayout(new BoxLayout(tierPanel, BoxLayout.Y_AXIS));
        tierPanel.setBorder(BorderFactory.createTitledBorder(tier.getTierName()));

        for (String benefit: tier.getBenefits()) {
            tierPanel.add(new JLabel("- " + benefit));
        }


        return tierPanel;
    }

    public void refresh() {
        
        Customer customer = mainFrame.getCustomer();
        if (customer == null) {
            return;
        }

        if (customer.isPreferred()) {
            upgradeButton.setVisible(false);
            statusLabel.setText("You are a Preferred member.");
        } else {
            upgradeButton.setVisible(true);
            statusLabel.setText("You are a Basic member. Upgrade to unlock discounts and free cancellation policy.");
        }

    }

    private void upgrade() {
        int choice = JOptionPane.showConfirmDialog(this, "Upgrade to preferred for $" + PreferredService.UPGRADE_PRICE + "?", "Upgrade", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            mainFrame.getCustomer().upgradeToPreferred();
            mainFrame.saveData();
            JOptionPane.showMessageDialog(this, "Welcome to Preferred membership!");
            accountPanel.refresh();
        }
    }

    // Listener used for Upgrade button
    private class UpgradeListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            upgrade();
        }
    }
}
