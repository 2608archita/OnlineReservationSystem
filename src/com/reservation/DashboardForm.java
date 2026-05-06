package com.reservation;

import javax.swing.*;
import java.awt.*;

public class DashboardForm extends JPanel {
    
    public DashboardForm(Main mainFrame) {
        setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel lblTitle = new JLabel("Dashboard");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(lblTitle, gbc);
        
        JButton btnReservation = new JButton("Make Reservation");
        btnReservation.setFont(new Font("Arial", Font.PLAIN, 16));
        btnReservation.addActionListener(e -> mainFrame.showForm(Main.RESERVATION_FORM));
        gbc.gridy = 1;
        add(btnReservation, gbc);
        
        JButton btnCancellation = new JButton("Cancel Ticket");
        btnCancellation.setFont(new Font("Arial", Font.PLAIN, 16));
        btnCancellation.addActionListener(e -> mainFrame.showForm(Main.CANCELLATION_FORM));
        gbc.gridy = 2;
        add(btnCancellation, gbc);
        
        JButton btnSearchTicket = new JButton("Find Ticket (Forgot PNR?)");
        btnSearchTicket.setFont(new Font("Arial", Font.PLAIN, 16));
        btnSearchTicket.addActionListener(e -> mainFrame.showForm(Main.SEARCH_TICKET_FORM));
        gbc.gridy = 3;
        add(btnSearchTicket, gbc);
        
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Logged out successfully!");
            mainFrame.showForm(Main.LOGIN_FORM);
        });
        gbc.gridy = 4;
        add(btnLogout, gbc);
    }
}
