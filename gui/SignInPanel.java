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
        setBorder(BorderFactory.createEmptyBorder(20, 10,10, 10));

        emailField = new JTextField(15);
        passwordField = new JPasswordField(15);

        JPanel panel = new JPanel(new GridLayout(2,2, 10, 20));

        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        JPanel form = new JPanel(new FlowLayout());
        form.add(panel);

       
        // sign in button
        JButton signInButton = new JButton("Sign In");
        SignInListener signInListener = new SignInListener();
        signInButton.addActionListener(signInListener);
        JPanel footer = new JPanel(new FlowLayout());
        footer.add(signInButton);

        // stack everything togethr
        JPanel content = new JPanel(new BorderLayout(10,10));
        content.add(form, BorderLayout.NORTH);
        content.add(footer, BorderLayout.CENTER);
        add(content, BorderLayout.CENTER);
    }

    // Listener used for Sign In button
    private class SignInListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                mainFrame.signIn(new Customer("Daniel", "daniel@example.com", "password"));
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
            
        }
    }
}
