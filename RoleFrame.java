package finalsProjPackage2;

import javax.swing.*;
import java.awt.*;

public class RoleFrame extends JFrame {
    public RoleFrame() {
        setTitle("Photo & Video Studio System");
        setSize(320, 200);
        setLayout(new GridLayout(3, 1, 10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("Choose Role", SwingConstants.CENTER);
        JButton adminBtn = new JButton("Admin");	
        JButton customerBtn = new JButton("Customer");

        add(title);
        add(adminBtn);
        add(customerBtn);

        adminBtn.addActionListener(e -> new AdminChoiceFrame());
        customerBtn.addActionListener(e -> new CustomerChoiceFrame());

        setVisible(true);
    }
}