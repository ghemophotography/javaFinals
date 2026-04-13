


public class CustomerChoiceFrame extends JFrame {
    public CustomerChoiceFrame() {
        setTitle("Customer");
        setSize(300, 180);
        setLayout(new GridLayout(3, 1, 10, 10));
        setLocationRelativeTo(null);

        JLabel title = new JLabel("Customer Access", SwingConstants.CENTER);
        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");

        add(title);
        add(loginBtn);
        add(registerBtn);

        loginBtn.addActionListener(e -> new CustomerLoginFrame());
        registerBtn.addActionListener(e -> new CustomerRegisterFrame());

        setVisible(true);
    }
}