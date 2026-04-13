package finalsProjPackage2;

import javax.swing.*;
import java.awt.*;

public class AdminRegisterFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passField;
    private JPasswordField confirmField;

    public AdminRegisterFrame() {
        setTitle("Admin Register");
        setSize(350, 250);
        setLayout(new GridLayout(7, 1, 5, 5));
        setLocationRelativeTo(null);

        userField = new JTextField();
        passField = new JPasswordField();
        confirmField = new JPasswordField();
        JButton registerBtn = new JButton("Register");

        add(new JLabel("Username"));
        add(userField);
        add(new JLabel("Password"));
        add(passField);
        add(new JLabel("Confirm Password"));
        add(confirmField);
        add(registerBtn);

        registerBtn.addActionListener(e -> register());

        setVisible(true);
    }

    private void register() {
        String u = userField.getText();
        String p = new String(passField.getPassword());
        String c = new String(confirmField.getPassword());

        if (u.isEmpty() || p.isEmpty() || c.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all fields");
            return;
        }

        if (!p.equals(c)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match");
            return;
        }

        DataStore.admins.add(new Admin(u, p));
        JOptionPane.showMessageDialog(this, "Admin registered");
        dispose();
    }
}