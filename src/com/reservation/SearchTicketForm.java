package com.reservation;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SearchTicketForm extends JPanel {

    private JTextField txtPassengerName;
    private JTextArea txtResultArea;

    public SearchTicketForm(Main mainFrame) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("Find Ticket by Passenger Name");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(lblTitle, gbc);

        gbc.gridy = 1; gbc.gridwidth = 1;
        add(new JLabel("Passenger Name:"), gbc);

        gbc.gridx = 1;
        txtPassengerName = new JTextField(20);
        add(txtPassengerName, gbc);

        JButton btnSearch = new JButton("Search");
        btnSearch.addActionListener(e -> searchTicket());
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        add(btnSearch, gbc);

        txtResultArea = new JTextArea(10, 40);
        txtResultArea.setEditable(false);
        txtResultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(txtResultArea);
        
        gbc.gridy = 3; gbc.fill = GridBagConstraints.BOTH; gbc.weightx = 1.0; gbc.weighty = 1.0;
        add(scrollPane, gbc);

        JButton btnBack = new JButton("Back to Dashboard");
        btnBack.addActionListener(e -> {
            txtPassengerName.setText("");
            txtResultArea.setText("");
            mainFrame.showForm(Main.DASHBOARD_FORM);
        });
        gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0; gbc.weighty = 0;
        add(btnBack, gbc);
    }

    private void searchTicket() {
        String name = txtPassengerName.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a passenger name.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<Reservation> results = Database.getInstance().getReservationsByName(name);
        
        if (results.isEmpty()) {
            txtResultArea.setText("No reservations found for passenger: " + name);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("Found ").append(results.size()).append(" reservation(s):\n\n");
            for (Reservation r : results) {
                sb.append(r.toString()).append("\n--------------------------------------------------\n");
            }
            txtResultArea.setText(sb.toString());
            txtResultArea.setCaretPosition(0);
        }
    }
}
