package gui;

import javax.swing.*;

import customer.Customer;

import java.awt.event.*;
import java.awt.*;

// Sign in Page which is the first thing a users sees when starting an application; can also sign up if doesnt have an account
public class SignInPanel extends JPanel {
    private MainFrame mainFrame;

    private JTextField emailField;
    private JPasswordField passwordField;
    
    public SignInPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(10,10));
        setBorder(BorderFactory.createEmptyBorder(60, 10,10, 10));

        JLabel title = new JLabel("Sign In", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));

        emailField = new JTextField(15);
        passwordField = new JPasswordField(15);

        JPanel panel = new JPanel(new GridLayout(2,2, 10, 20));

        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        JPanel form = new JPanel(new FlowLayout());
        form.add(panel);
    
        // sign in and create account buttons
        JButton signInButton = new JButton("Sign In");
        SignInListener signInListener = new SignInListener();
        signInButton.addActionListener(signInListener);

        JButton signUpButton = new JButton("Create an account");
        SignUpListener signUpListener = new SignUpListener();
        signUpButton.addActionListener(signUpListener);

        // pressing Enter also will sign user in
        passwordField.addActionListener(signInListener);

        JPanel footer = new JPanel(new FlowLayout());
        footer.add(signInButton);
        footer.add(signUpButton);

        // stack everything togethr
        JPanel content = new JPanel(new BorderLayout(10,10));
        content.add(title, BorderLayout.NORTH);
        content.add(form, BorderLayout.CENTER);
        content.add(footer, BorderLayout.SOUTH);
        add(content, BorderLayout.NORTH);
    }

    public void clear() {
        emailField.setText("");
        passwordField.setText("");
    }

    private void signIn() {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            showError("Please enter your email and password");
            return ;
        }

        Customer customer = mainFrame.getTicketingSystem().getCustomerByEmail(email);

        if (customer == null || !customer.checkPassword(password)) {
            showError("Incorrect email or password");
            passwordField.setText("");
            return;
        }

        clear();
        mainFrame.signIn(customer);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Sign In", JOptionPane.ERROR_MESSAGE);
    }

    // Listener used for Sign In button
    private class SignInListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            signIn();
        }
    }

    // Sign up listener
    private class SignUpListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            clear();
            mainFrame.showPage(MainFrame.SIGN_UP);
        }
    }
}
