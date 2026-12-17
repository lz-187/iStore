package com.istore.view;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import com.istore.service.*;

public class AuthFrame extends JFrame{

    public AuthFrame(AuthService authService, UserService userService, StoreService storeService, InventoryService inventoryService) {
        setTitle("Auth");
        setSize(1000, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();

        //LOGIN PANEL
        JLabel loginLabel = new JLabel("Connexion");
        loginLabel.setFont(new Font("Arial", Font.PLAIN, 30));
        loginLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JTextField emailField;
        JPasswordField passwordField;
        JButton loginButton;
        JPanel loginPanel = new JPanel(new BorderLayout());
        JPanel loginFieldsPanel = new JPanel(new FlowLayout());
        loginPanel.add(loginLabel, BorderLayout.NORTH);
        loginPanel.add(loginFieldsPanel, BorderLayout.CENTER);
        loginFieldsPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        emailField.setPreferredSize(new Dimension(120, 30));
        loginFieldsPanel.add(emailField);

        loginFieldsPanel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(120, 30));
        loginFieldsPanel.add(passwordField);

        loginButton = new JButton("Login");
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                String email = emailField.getText();
                String password = new String(passwordField.getPassword());

                try {
                    if (authService.login(email, password)) {
                        JOptionPane.showMessageDialog(AuthFrame.this, "Login successful!");
                        SoftwareFrame softwareFrame = new SoftwareFrame(authService, userService, storeService, inventoryService);
                        softwareFrame.setVisible(true);
                        AuthFrame.this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(AuthFrame.this, "Invalid credentials.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(AuthFrame.this, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        loginFieldsPanel.add(loginButton);


        //SIGNIN PANEL
        JLabel signinLabel = new JLabel("Inscription");
        signinLabel.setFont(new Font("Arial", Font.PLAIN, 30));
        signinLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JTextField pseudoField;
        JTextField sEmailField;
        JPasswordField sPasswordField;
        JButton signInButton;

        JPanel signinPanel = new JPanel(new BorderLayout());
        JPanel signinFieldsPanel = new JPanel(new FlowLayout());
        signinPanel.add(signinFieldsPanel, BorderLayout.CENTER);
        signinPanel.add(signinLabel, BorderLayout.NORTH);
        signinFieldsPanel.add(new JLabel("Pseudo:"));
        pseudoField = new JTextField();
        pseudoField.setPreferredSize(new Dimension(120, 30));
        signinFieldsPanel.add(pseudoField);

        signinFieldsPanel.add(new JLabel("Email:"));
        sEmailField = new JTextField();
        sEmailField.setPreferredSize(new Dimension(120, 30));
        signinFieldsPanel.add(sEmailField);

        signinFieldsPanel.add(new JLabel("Password:"));
        sPasswordField = new JPasswordField();
        sPasswordField.setPreferredSize(new Dimension(120, 30));
        signinFieldsPanel.add(sPasswordField);

        signInButton = new JButton("Sign In");
        signInButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String pseudo = pseudoField.getText();
                String email = sEmailField.getText();
                String password = new String(sPasswordField.getPassword());
                System.out.print(email);
                try {
                    authService.register(email, password, pseudo);
                    JOptionPane.showMessageDialog(AuthFrame.this, "Sign In successful!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(AuthFrame.this, "Error: " + ex.getMessage(), "Sign In Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        signinFieldsPanel.add(signInButton);

        tabs.addTab("Login", loginPanel);
        tabs.addTab("Signin", signinPanel);

        add(tabs, BorderLayout.CENTER);

        
    }

}
