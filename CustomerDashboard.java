package finalsProjPackage2;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CustomerDashboard extends JFrame {
    private Customer customer;
    private JTextField nameField;
    private JTextField contactField;
    private JTextField emailField;
    private JTextField fbField;
    private JTextField dateField;
    private JTextField timeField;
    private JComboBox<String> packageBox;
    private JTable table;
    private DefaultTableModel model;

    public CustomerDashboard(Customer customer) {
        this.customer = customer;

        setTitle("Customer Dashboard");
        setSize(950, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(7, 2, 5, 5));
        nameField = new JTextField(customer.getName());
        contactField = new JTextField(customer.getContact());
        emailField = new JTextField(customer.getEmail());
        fbField = new JTextField(customer.getFacebook());
        dateField = new JTextField();
        timeField = new JTextField();
        packageBox = new JComboBox<>(new String[]{"Photo Package", "Video Package", "Photo & Video Package"});

        form.add(new JLabel("Name"));
        form.add(nameField);
        form.add(new JLabel("Contact"));
        form.add(contactField);
        form.add(new JLabel("Email"));
        form.add(emailField);
        form.add(new JLabel("Facebook"));
        form.add(fbField);
        form.add(new JLabel("Date (YYYY-MM-DD)"));
        form.add(dateField);
        form.add(new JLabel("Time (HH:MM)"));
        form.add(timeField);
        form.add(new JLabel("Package"));
        form.add(packageBox);

        add(form, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID", "Package", "Date", "Time", "Payment", "Status"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton addBtn = new JButton("Add Booking");
        JButton editBtn = new JButton("Edit Booking");
        JButton cancelBtn = new JButton("Cancel Booking");

        buttons.add(addBtn);
        buttons.add(editBtn);
        buttons.add(cancelBtn);
        add(buttons, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> addBooking());
        editBtn.addActionListener(e -> editBooking());
        cancelBtn.addActionListener(e -> cancelBooking());
        table.getSelectionModel().addListSelectionListener(e -> loadSelected());

        refreshTable();
        setVisible(true);
    }

    private void addBooking() {
        Booking b = new Booking(
                nameField.getText(),
                contactField.getText(),
                emailField.getText(),
                fbField.getText(),
                packageBox.getSelectedItem().toString(),
                dateField.getText(),
                timeField.getText()
        );
        DataStore.bookings.add(b);
        refreshTable();
    }

    private void editBooking() {
        int row = table.getSelectedRow();
        if (row == -1) {
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row, 0).toString());
        for (Booking b : DataStore.bookings) {
            if (b.getId() == id) {
                b.setPack(packageBox.getSelectedItem().toString());
                b.setDate(dateField.getText());
                b.setTime(timeField.getText());
                b.setStatus("Reserved");
            }
        }
        refreshTable();
    }

    private void cancelBooking() {
        int row = table.getSelectedRow();
        if (row == -1) {
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row, 0).toString());
        for (Booking b : DataStore.bookings) {
            if (b.getId() == id) {
                b.setStatus("Cancelled");
            }
        }
        refreshTable();
    }

    private void loadSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            return;
        }

        dateField.setText(model.getValueAt(row, 2).toString());
        timeField.setText(model.getValueAt(row, 3).toString());
        packageBox.setSelectedItem(model.getValueAt(row, 1).toString());
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (Booking b : DataStore.bookings) {
            if (b.getEmail().equalsIgnoreCase(customer.getEmail())) {
                model.addRow(new Object[]{
                        b.getId(),
                        b.getPack(),
                        b.getDate(),
                        b.getTime(),
                        b.getPayment(),
                        b.getStatus()
                });
            }
        }
    }
}