package com.reservation;

import javax.swing.*;
import java.awt.*;

public class CancellationForm extends JPanel {

    private Main mainFrame;
    private JTextField txtPnr;
    private JTextArea txtDetails;
    private JButton btnSearch, btnCancel, btnBack;

    public CancellationForm(Main mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Ticket Cancellation Form");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(title, gbc);

        gbc.gridwidth = 1;
        
        gbc.gridy++; gbc.gridx = 0; add(new JLabel("Enter PNR Number:"), gbc);
        gbc.gridx = 1; txtPnr = new JTextField(15); add(txtPnr, gbc);

        btnSearch = new JButton("Search");
        btnSearch.addActionListener(e -> searchPnr());
        gbc.gridx = 2; add(btnSearch, gbc);

        gbc.gridy++; gbc.gridx = 0; gbc.gridwidth = 3;
        txtDetails = new JTextArea(5, 40);
        txtDetails.setEditable(false);
        add(new JScrollPane(txtDetails), gbc);

        // Buttons
        JPanel btnPanel = new JPanel();
        btnCancel = new JButton("Confirm Cancel (OK)");
        btnCancel.setEnabled(false); // Enabled only if PNR is valid
        btnBack = new JButton("Back");
        
        btnCancel.addActionListener(e -> confirmCancel());
        btnBack.addActionListener(e -> {
            txtPnr.setText("");
            txtDetails.setText("");
            btnCancel.setEnabled(false);
            mainFrame.showForm(Main.DASHBOARD_FORM);
        });

        btnPanel.add(btnCancel);
        btnPanel.add(btnBack);

        gbc.gridy++; gbc.gridx = 0; gbc.gridwidth = 3;
        add(btnPanel, gbc);
    }

    private void searchPnr() {
        String pnr = txtPnr.getText().trim();
        Reservation res = Database.getInstance().getReservationByPnr(pnr);
        
        if (res != null) {
            txtDetails.setText(res.toString());
            btnCancel.setEnabled(true);
        } else {
            txtDetails.setText("No reservation found for PNR: " + pnr);
            btnCancel.setEnabled(false);
        }
    }

    private void confirmCancel() {
        String pnr = txtPnr.getText().trim();
        int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel the ticket with PNR: " + pnr + "?", "Confirm Cancellation", JOptionPane.YES_NO_OPTION);
        
        if (response == JOptionPane.YES_OPTION) {
            boolean success = Database.getInstance().cancelReservation(pnr);
            if (success) {
                JOptionPane.showMessageDialog(this, "Ticket Cancelled Successfully!");
                txtPnr.setText("");
                txtDetails.setText("");
                btnCancel.setEnabled(false);
                mainFrame.showForm(Main.DASHBOARD_FORM);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to cancel ticket.");
            }
        }
    }
}
