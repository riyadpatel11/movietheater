package gui;

import javax.swing.*;

import customer.Customer;
import ticketing.TicketingSystem;

import java.awt.event.*;
import java.awt.*;

// Sign up Page where a user can create an account and automatically sign in
// Saves the customer in persistent storage
public class SignUpPanel extends JPanel {
    private MainFrame mainFrame;

    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField repeatField;
    
    public SignUpPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(10,10));
        setBorder(BorderFactory.createEmptyBorder(60, 10,10, 10));

        JLabel title = new JLabel("Create an Account", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));

        nameField = new JTextField(15);
        emailField = new JTextField(15);
        passwordField = new JPasswordField(15);
        repeatField = new JPasswordField(15);

        JPanel panel = new JPanel(new GridLayout(4,2, 10, 20));

        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel("Repeat password:"));
        panel.add(repeatField);

        JPanel form = new JPanel(new FlowLayout());
        form.add(panel);

        JLabel hint = new JLabel("Password must be at least " + Customer.MIN_PASSWORD_LENGTH + " characters with no spaces.", SwingConstants.CENTER);
    
        // create account button and go back button
        JButton createButton = new JButton("Create an account");
        CreateListener createListener = new CreateListener();
        createButton.addActionListener(createListener);

        JButton backButton = new JButton("Back");
        BackListener backListener = new BackListener();
        backButton.addActionListener(backListener);

        JPanel footer = new JPanel(new FlowLayout());
        footer.add(createButton);
        footer.add(backButton);

        JPanel bottom = new JPanel(new FlowLayout());
        bottom.add(hint, BorderLayout.NORTH);
        bottom.add(footer, BorderLayout.CENTER);

        // stack everything together
        JPanel content = new JPanel(new BorderLayout(10,10));
        content.add(title, BorderLayout.NORTH);
        content.add(form, BorderLayout.CENTER);
        content.add(bottom, BorderLayout.SOUTH);
        add(content, BorderLayout.NORTH);
    }

    public void clear() {
        nameField.setText("");
        emailField.setText("");
        passwordField.setText("");
        repeatField.setText("");
    }

    private void createAccount() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        String repeat = new String(repeatField.getPassword());

        TicketingSystem system = mainFrame.getTicketingSystem();

        // do all the checks
        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || repeat.isEmpty()) {
            showError("Cannot leave empty fields.");
        } else if (!Customer.isValidEmail(email)) {
            showError("Please enter a valid email address.");
        } else if (system.getCustomerByEmail(email) != null) {
            showError("An account with this email already exists.");
        } else if (!Customer.isValidPassword(password)) {
            showError("Password must be at least " + Customer.MIN_PASSWORD_LENGTH + " characters with no spaces.");
        } else if (!password.equals(repeat)) {
            showError("Passwords do not match.");
        } else if (system.addAccount(name, email, password)) {
            mainFrame.saveData(); // immediately save
            JOptionPane.showMessageDialog(this, "Account created. Welcome, " + name + "!");
            clear();
            mainFrame.signIn(system.getCustomerByEmail(email));
        } else {
            showError("Account could not be created");
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Create an account", JOptionPane.ERROR_MESSAGE);
    }

    // Listener used for Sign In button
    private class CreateListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            createAccount();
        }
    }

    // Sign up listener
    private class BackListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            clear();
            mainFrame.showPage(MainFrame.SIGN_IN);
        }
    }
}
