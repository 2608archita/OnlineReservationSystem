package com.reservation;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    
    // Form names for CardLayout
    public static final String LOGIN_FORM = "LOGIN";
    public static final String DASHBOARD_FORM = "DASHBOARD";
    public static final String RESERVATION_FORM = "RESERVATION";
    public static final String CANCELLATION_FORM = "CANCELLATION";
    public static final String SEARCH_TICKET_FORM = "SEARCH_TICKET";

    public Main() {
        setTitle("Online Reservation System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add forms to main panel
        mainPanel.add(new LoginForm(this), LOGIN_FORM);
        mainPanel.add(new DashboardForm(this), DASHBOARD_FORM);
        mainPanel.add(new ReservationForm(this), RESERVATION_FORM);
        mainPanel.add(new CancellationForm(this), CANCELLATION_FORM);
        mainPanel.add(new SearchTicketForm(this), SEARCH_TICKET_FORM);

        add(mainPanel);

        // Ensure database is initialized
        Database.getInstance();

        // Show login form initially
        cardLayout.show(mainPanel, LOGIN_FORM);
    }

    public void showForm(String formName) {
        cardLayout.show(mainPanel, formName);
    }

    public static void main(String[] args) {
        // Run GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Set system look and feel
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new Main().setVisible(true);
        });
    }
}
