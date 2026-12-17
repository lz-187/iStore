package com.istore.view;
import com.istore.service.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import com.istore.model.User;

public class UserProfileView extends JPanel {

    public UserProfileView(AuthService authService, UserService userService, StoreService storeService, InventoryService inventoryService, JFrame softwareFrame, UsersView usersView) {
        User loggedUser = authService.getLoggedUser();

        JLabel userLabel = new JLabel("Connecté en tant que : " + loggedUser.getPseudo());
        userLabel.setFont(new Font("Arial", Font.BOLD, 24));
        userLabel.setHorizontalAlignment(SwingConstants.CENTER);


        JButton logOutButton = new JButton("Se déconnecter");
        logOutButton.addActionListener(new ActionListener() {       
            @Override
            public void actionPerformed(ActionEvent e) {
                authService.logout();
                AuthFrame authFrame = new AuthFrame(authService, userService, storeService, inventoryService);
                authFrame.setVisible(true);
                softwareFrame.dispose();
            }
        });
        JButton delProfileButton = new JButton("Supprimer le profil");
        delProfileButton.addActionListener(new ActionListener() {           
            @Override
            public void actionPerformed(ActionEvent e) {
                userService.deleteUser(loggedUser.getId());
                authService.logout();
                AuthFrame authFrame = new AuthFrame(authService, userService, storeService, inventoryService);
                authFrame.setVisible(true);
                softwareFrame.dispose();
            }
        });

        JLabel idLabel = new JLabel("ID: " + loggedUser.getId());
        JLabel idValueLabel = new JLabel(String.valueOf(loggedUser.getId()));

        JLabel emailLabel = new JLabel("Email: ");
        JTextField emailField = new JTextField(loggedUser.getEmail());

        JLabel pseudoLabel = new JLabel("Pseudo:");
        JTextField pseudoField = new JTextField(loggedUser.getPseudo());

        JButton updateButton = new JButton("Modifier le profil");
        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String newEmail = emailField.getText();
                String newPseudo = pseudoField.getText();
                if(!newEmail.isEmpty() && !newPseudo.isEmpty()){
                    userService.update(loggedUser.getId(), newPseudo, newEmail);
                    loggedUser.setEmail(newEmail);
                    loggedUser.setPseudo(newPseudo);
                    userLabel.setText("Connecté en tant que : " + loggedUser.getPseudo());
                    UserTableModel userTableModel = usersView.getTableModel();
                    userTableModel.updateUser(newEmail, newPseudo, loggedUser.getId());    
                    JOptionPane.showMessageDialog(UserProfileView.this, "Profile mis à jour avec succès!");
                }
                else{
                    JOptionPane.showMessageDialog(UserProfileView.this, "Les champs ne doivent pas être vides.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });


        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel userPanel = new JPanel(new BorderLayout());
        JPanel userActionsPanel = new JPanel(new FlowLayout());
        JPanel userDataPanel = new JPanel();

        userPanel.add(userLabel, BorderLayout.NORTH);
        userActionsPanel.add(logOutButton);
        userActionsPanel.add(delProfileButton);
        userPanel.add(userActionsPanel, BorderLayout.CENTER);

        userDataPanel.add(idLabel);
        userDataPanel.add(idValueLabel);
        userDataPanel.add(emailLabel);      
        userDataPanel.add(emailField);
        userDataPanel.add(pseudoLabel);
        userDataPanel.add(pseudoField);
        userDataPanel.add(updateButton);

        mainPanel.add(userPanel, BorderLayout.NORTH);
        mainPanel.add(userDataPanel, BorderLayout.CENTER);

        setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);
    }
}