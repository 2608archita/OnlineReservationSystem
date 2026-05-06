package com.reservation;

import javax.swing.*;
import java.awt.*;

public class LoginForm extends JPanel {
    
    private Main mainFrame;
    private JTextField txtLoginId;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public LoginForm(Main mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        JLabel lblTitle = new JLabel("Online Reservation System Login");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(lblTitle, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        add(new JLabel("Login ID:"), gbc);
        
        txtLoginId = new JTextField(15);
        gbc.gridx = 1;
        add(txtLoginId, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Password:"), gbc);
        
        txtPassword = new JPasswordField(15);
        gbc.gridx = 1;
        add(txtPassword, gbc);
        
        btnLogin = new JButton("Login");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(btnLogin, gbc);
        
        btnLogin.addActionListener(e -> attemptLogin());
    }
    
    private void attemptLogin() {
        String loginId = txtLoginId.getText();
        String password = new String(txtPassword.getPassword());
        
        if (Database.getInstance().validateUser(loginId, password)) {
            JOptionPane.showMessageDialog(this, "Login Successful!");
            txtLoginId.setText("");
            txtPassword.setText("");
            mainFrame.showForm(Main.DASHBOARD_FORM);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Login ID or Password", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
