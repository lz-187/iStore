package com.istore.view;
import com.istore.service.AuthService;
import com.istore.service.UserService;
import com.istore.service.StoreService;
import com.istore.service.InventoryService;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.event.*;
import com.istore.model.Store;

public class StoreManagementView extends JPanel{

    public StoreManagementView(AuthService authService, UserService userService, StoreService storeService, InventoryService inventoryService) {

        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel findStorePanel = new JPanel();

        mainPanel.add(findStorePanel, BorderLayout.NORTH);

        JLabel findStoreLabel = new JLabel("Rechercher un magasin par nom:");
        JTextField storeNameField = new JTextField(10);
        JButton findStoreButton = new JButton("Rechercher");
        findStorePanel.add(findStoreLabel);
        findStorePanel.add(storeNameField);
        findStorePanel.add(findStoreButton);
        findStoreButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String storeNameText = storeNameField.getText();
                try {
                    Store store = storeService.findStoreByName(storeNameText);
                    if (store != null) {
                        if(storeService.isEmployee(authService.getLoggedUser().getId(), store.getId())) {
                        mainPanel.removeAll();
                        JPanel storeViewPanel = new StoreView(store, storeService, inventoryService);
                        mainPanel.add(findStorePanel, BorderLayout.NORTH);
                        mainPanel.add(storeViewPanel, BorderLayout.CENTER);
                        }
                        else if(authService.getLoggedUser().getRole().equals("ADMIN")){
                            mainPanel.removeAll();
                            JPanel storeViewPanel = new StoreView(store, storeService, inventoryService);
                            mainPanel.add(findStorePanel, BorderLayout.NORTH);
                            mainPanel.add(storeViewPanel, BorderLayout.CENTER);
                        }
                        else{
                            JOptionPane.showMessageDialog(StoreManagementView.this,
                                "Vous n'avez pas accès à ce magasin.",
                                "Erreur", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(StoreManagementView.this,
                                "Aucun magasin trouvé avec le nom: " + storeNameText,
                                "Erreur", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(StoreManagementView.this,
                            "Veuillez entrer un nom valide.",
                            "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        add(mainPanel);
    }
}