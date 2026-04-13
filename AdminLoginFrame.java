package finalsProjPackage2;

import javax.swing.*;
import java.awt.*;

public class AdminLoginFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passField;

    public AdminLoginFrame() {
        setTitle("Admin Login");
        setSize(350, 220);
        setLayout(new GridLayout(5, 1, 5, 5));
        setLocationRelativeTo(null);

        userField = new JTextField();
        passField = new JPasswordField();
        JButton loginBtn = new JButton("Login");

        add(new JLabel("Username"));
        add(userField);
        add(new JLabel("Password"));
        add(passField);
        add(loginBtn);

        loginBtn.addActionListener(e -> login());

        setVisible(true);
    }

    private void login() {
        String u = userField.getText();
        String p = new String(passField.getPassword());

        for (Admin a : DataStore.admins) {
            if (a.getUsername().equals(u) && a.getPassword().equals(p)) {
                new AdminDashboard();
                dispose();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Wrong admin account");
    }
}