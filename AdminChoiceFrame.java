package finalsProjPackage2;

import javax.swing.*;
import java.awt.*;

public class AdminChoiceFrame extends JFrame {
    public AdminChoiceFrame() {
        setTitle("Admin");
        setSize(300, 180);
        setLayout(new GridLayout(3, 1, 10, 10));
        setLocationRelativeTo(null);

        JLabel title = new JLabel("Admin Access", SwingConstants.CENTER);
        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");

        add(title);
        add(loginBtn);
        add(registerBtn);

        loginBtn.addActionListener(e -> new AdminLoginFrame());
        registerBtn.addActionListener(e -> new AdminRegisterFrame());

        setVisible(true);
    }
}