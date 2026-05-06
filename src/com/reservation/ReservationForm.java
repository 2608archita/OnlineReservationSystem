package com.reservation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.UUID;

public class ReservationForm extends JPanel {

    private Main mainFrame;
    private JTextField txtTrainNumber, txtTrainName, txtSource, txtDestination, txtPassengerName, txtAge, txtDateOfJourney;
    private JComboBox<String> cbClassType;
    private JButton btnInsert, btnBack;

    public ReservationForm(Main mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Train Reservation Form");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(title, gbc);

        gbc.gridwidth = 1;
        
        // Form Fields
        gbc.gridy++; gbc.gridx = 0; add(new JLabel("Passenger Name:"), gbc);
        gbc.gridx = 1; txtPassengerName = new JTextField(15); add(txtPassengerName, gbc);

        gbc.gridy++; gbc.gridx = 0; add(new JLabel("Age:"), gbc);
        gbc.gridx = 1; txtAge = new JTextField(15); add(txtAge, gbc);

        gbc.gridy++; gbc.gridx = 0; add(new JLabel("Train Number:"), gbc);
        gbc.gridx = 1; txtTrainNumber = new JTextField(15); add(txtTrainNumber, gbc);
        
        // Auto-fetch train name when focus is lost on train number field
        txtTrainNumber.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                String number = txtTrainNumber.getText().trim();
                Train train = Database.getInstance().getTrainByNumber(number);
                if (train != null) {
                    txtTrainName.setText(train.getTrainName());
                } else {
                    txtTrainName.setText("Train Not Found");
                }
            }
        });

        gbc.gridy++; gbc.gridx = 0; add(new JLabel("Train Name:"), gbc);
        gbc.gridx = 1; txtTrainName = new JTextField(15); txtTrainName.setEditable(false); add(txtTrainName, gbc);

        gbc.gridy++; gbc.gridx = 0; add(new JLabel("Class Type:"), gbc);
        gbc.gridx = 1; cbClassType = new JComboBox<>(new String[]{"1AC", "2AC", "3AC", "Sleeper", "General"}); add(cbClassType, gbc);

        gbc.gridy++; gbc.gridx = 0; add(new JLabel("Date of Journey (DD/MM/YYYY):"), gbc);
        gbc.gridx = 1; txtDateOfJourney = new JTextField(15); add(txtDateOfJourney, gbc);

        gbc.gridy++; gbc.gridx = 0; add(new JLabel("From (Source):"), gbc);
        gbc.gridx = 1; txtSource = new JTextField(15); add(txtSource, gbc);

        gbc.gridy++; gbc.gridx = 0; add(new JLabel("To (Destination):"), gbc);
        gbc.gridx = 1; txtDestination = new JTextField(15); add(txtDestination, gbc);

        // Buttons
        JPanel btnPanel = new JPanel();
        btnInsert = new JButton("Insert");
        btnBack = new JButton("Back");
        
        btnInsert.addActionListener(e -> insertReservation());
        btnBack.addActionListener(e -> mainFrame.showForm(Main.DASHBOARD_FORM));

        btnPanel.add(btnInsert);
        btnPanel.add(btnBack);

        gbc.gridy++; gbc.gridx = 0; gbc.gridwidth = 2;
        add(btnPanel, gbc);
    }

    private void insertReservation() {
        try {
            String pnr = "PNR" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
            String pName = txtPassengerName.getText();
            int age = Integer.parseInt(txtAge.getText());
            String tNum = txtTrainNumber.getText();
            String tName = txtTrainName.getText();
            
            if (tName.equals("Train Not Found") || tName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Valid Train Number is required.");
                return;
            }

            String cType = (String) cbClassType.getSelectedItem();
            String date = txtDateOfJourney.getText();
            String src = txtSource.getText();
            String dest = txtDestination.getText();

            Reservation res = new Reservation(pnr, tNum, tName, cType, date, src, dest, pName, age);
            Database.getInstance().addReservation(res);

            JOptionPane.showMessageDialog(this, "Reservation Successful!\nYour PNR Request is: " + pnr);
            
            // clear form
            txtPassengerName.setText(""); txtAge.setText(""); txtTrainNumber.setText("");
            txtTrainName.setText(""); txtDateOfJourney.setText(""); txtSource.setText(""); txtDestination.setText("");
            
            mainFrame.showForm(Main.DASHBOARD_FORM);
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid age.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error in reservation. Please check details.");
        }
    }
}
