package finalsProjPackage2;

import javax.swing.*;
import java.awt.*;

public class CustomerRegisterFrame extends JFrame {
    private JTextField nameField;
    private JTextField contactField;
    private JTextField emailField;
    private JTextField fbField;
    private JPasswordField passField;
    private JPasswordField confirmField;

    public CustomerRegisterFrame() {
        setTitle("Customer Register");
        setSize(400, 380);
        setLayout(new GridLayout(13, 1, 5, 5));
        setLocationRelativeTo(null);

        nameField = new JTextField();
        contactField = new JTextField();
        emailField = new JTextField();
        fbField = new JTextField();
        passField = new JPasswordField();
        confirmField = new JPasswordField();
        JButton registerBtn = new JButton("Register");

        add(new JLabel("Name"));
        add(nameField);
        add(new JLabel("Contact Number"));
        add(contactField);
        add(new JLabel("Email"));
        add(emailField);
        add(new JLabel("Facebook"));
        add(fbField);
        add(new JLabel("Password"));
        add(passField);
        add(new JLabel("Confirm Password"));
        add(confirmField);
        add(registerBtn);

        registerBtn.addActionListener(e -> register());

        setVisible(true);
    }

    private void register() {
        String n = nameField.getText();
        String c = contactField.getText();
        String e = emailField.getText();
        String f = fbField.getText();
        String p = new String(passField.getPassword());
        String cp = new String(confirmField.getPassword());

        if (n.isEmpty() || c.isEmpty() || e.isEmpty() || f.isEmpty() || p.isEmpty() || cp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all fields");
            return;
        }

        if (!p.equals(cp)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match");
            return;
        }

        Customer customer = new Customer(n, c, e, f, p);
        DataStore.customers.add(customer);
        JOptionPane.showMessageDialog(this, "Customer registered");
        new CustomerDashboard(customer);
        dispose();
    }
}