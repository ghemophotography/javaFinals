package finalsProjPackage2;

import javax.swing.*;
import java.awt.*;

public class CustomerLoginFrame extends JFrame {
    private JTextField emailField;
    private JPasswordField passField;

    public CustomerLoginFrame() {
        setTitle("Customer Login");
        setSize(350, 220);
        setLayout(new GridLayout(5, 1, 5, 5));
        setLocationRelativeTo(null);

        emailField = new JTextField();
        passField = new JPasswordField();
        JButton loginBtn = new JButton("Login");

        add(new JLabel("Email"));
        add(emailField);
        add(new JLabel("Password"));
        add(passField);
        add(loginBtn);

        loginBtn.addActionListener(e -> login());

        setVisible(true);
    }

    private void login() {
        String e = emailField.getText();
        String p = new String(passField.getPassword());

        for (Customer c : DataStore.customers) {
            if (c.getEmail().equals(e) && c.getPassword().equals(p)) {
                new CustomerDashboard(c);
                dispose();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Wrong customer account");
    }
}