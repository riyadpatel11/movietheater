package gui;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

import customer.Customer;

// Change password tab in AccountPanel
public class ChangePasswordPanel extends JPanel{
    private MainFrame mainFrame;

    private JPasswordField currentField;
    private JPasswordField newField;
    private JPasswordField repeatField;

    public ChangePasswordPanel(MainFrame mainFrame, AccountPanel accountPanel) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout(10,10));
        setBorder(BorderFactory.createEmptyBorder(20, 10,10, 10));

        currentField = new JPasswordField(15);
        newField = new JPasswordField(15);
        repeatField = new JPasswordField(15);

        JPanel panel = new JPanel(new GridLayout(3,2, 10, 20));

        panel.add(new JLabel("Current password:"));
        panel.add(currentField);
        panel.add(new JLabel("New password:"));
        panel.add(newField);
        panel.add(new JLabel("Repeat password:"));
        panel.add(repeatField);

        JPanel form = new JPanel(new FlowLayout(FlowLayout.CENTER));
        form.add(panel);


        JLabel hint = new JLabel("Password must be at least " + Customer.MIN_PASSWORD_LENGTH + " characters with no spaces.", SwingConstants.CENTER);
       

        // change password button
        JButton changeButton = new JButton("Change password");
        ChangeListener changeListener = new ChangeListener();
        changeButton.addActionListener(changeListener);
        JPanel footer = new JPanel(new FlowLayout());
        footer.add(changeButton);

        // stack everything together
        JPanel content = new JPanel(new BorderLayout(10,10));
        content.add(form, BorderLayout.NORTH);
        content.add(hint, BorderLayout.CENTER);
        content.add(footer, BorderLayout.SOUTH);
        add(content, BorderLayout.NORTH);
    }

    // empty the password fields
    public void refresh() {
        currentField.setText("");
        newField.setText("");
        repeatField.setText("");
    }

    private void change() {
        Customer customer = mainFrame.getCustomer();

        String currentPassword = new String(currentField.getPassword());
        String newPassword = new String(newField.getPassword());
        String repeatPassword = new String(repeatField.getPassword());

        // do all the checks
        // make sure current password is correct, and new and repeat passwords match and are valid
        if (currentPassword.isEmpty() || newPassword.isEmpty() || repeatPassword.isEmpty()) {
            showError("Cannot leave empty fields.");
        } else if (!customer.checkPassword(currentPassword)) {
            showError("Incorrect current password.");
        } else if (!newPassword.equals(repeatPassword)) {
            showError("New passwords do not match.");
        } else if (!Customer.isValidPassword(newPassword)) {
            showError("New password must be at least " + Customer.MIN_PASSWORD_LENGTH + " characters with no spaces.");
        } else if (newPassword.equals(currentPassword)) {
            showError("New password must be different from the current one.");
        } else {
            int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to change your password?", "Change Password", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION && customer.changePassword(currentPassword, newPassword)) {
                mainFrame.saveData();
                JOptionPane.showMessageDialog(this, "Successfully changed password.");
                refresh();
            }
        }
       
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Change Password", JOptionPane.ERROR_MESSAGE);
    }

    // Listener used for Change password button
    private class ChangeListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            change();
        }
    }
}
