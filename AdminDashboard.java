package finalsProjPackage2;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AdminDashboard extends JFrame {
    private JTable table;
    private DefaultTableModel model;

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(1100, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        model = new DefaultTableModel(
                new String[]{"ID", "Name", "Contact", "Email", "Facebook", "Package", "Date", "Time", "Payment", "Status"}, 0
        );
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton editBtn = new JButton("Edit Booking");
        JButton cancelBtn = new JButton("Cancel Booking");
        JButton payBtn = new JButton("Verify Payment");
        JButton releaseBtn = new JButton("Release");

        buttons.add(editBtn);
        buttons.add(cancelBtn);
        buttons.add(payBtn);
        buttons.add(releaseBtn);
        add(buttons, BorderLayout.SOUTH);

        editBtn.addActionListener(e -> editBooking());
        cancelBtn.addActionListener(e -> cancelBooking());
        payBtn.addActionListener(e -> verifyPayment());
        releaseBtn.addActionListener(e -> releaseOutput());

        refreshTable();
        setVisible(true);
    }

    private void editBooking() {
        int row = table.getSelectedRow();
        if (row == -1) {
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row, 0).toString());
        String newDate = JOptionPane.showInputDialog(this, "New Date", model.getValueAt(row, 6));
        String newTime = JOptionPane.showInputDialog(this, "New Time", model.getValueAt(row, 7));

        if (newDate == null || newTime == null) {
            return;
        }

        for (Booking b : DataStore.bookings) {
            if (b.getId() == id) {
                b.setDate(newDate);
                b.setTime(newTime);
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

    private void verifyPayment() {
        int row = table.getSelectedRow();
        if (row == -1) {
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row, 0).toString());
        for (Booking b : DataStore.bookings) {
            if (b.getId() == id) {
                b.setPayment("Verified");
                b.setStatus("Confirmed");
            }
        }
        refreshTable();
    }

    private void releaseOutput() {
        int row = table.getSelectedRow();
        if (row == -1) {
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row, 0).toString());
        for (Booking b : DataStore.bookings) {
            if (b.getId() == id) {
                b.setStatus("Released");
            }
        }
        refreshTable();
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (Booking b : DataStore.bookings) {
            model.addRow(new Object[]{
                    b.getId(),
                    b.getName(),
                    b.getContact(),
                    b.getEmail(),
                    b.getFacebook(),
                    b.getPack(),
                    b.getDate(),
                    b.getTime(),
                    b.getPayment(),
                    b.getStatus()
            });
        }
    }
}