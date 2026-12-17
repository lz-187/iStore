package com.istore.view;
import com.istore.service.AuthService;
import com.istore.service.UserService;
import com.istore.service.StoreService;
import com.istore.service.InventoryService;
import java.util.List;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import com.istore.model.Store;
import com.istore.model.User;

public class AdminConsoleView extends JPanel{
    public AdminConsoleView(AuthService authService, UserService userService, StoreService storeService, InventoryService inventoryService) {
        
        if(authService.getLoggedUser().getRole().equals("ADMIN")) {
            //CREATION STORE
            JPanel storeCreationPanel = new JPanel(new FlowLayout());
            JLabel newStoreNameLabel = new JLabel("Nom du magasin:");
            JTextField newStoreNameField = new JTextField(15);
            JButton createStoreButton = new JButton("Créer le magasin");
            createStoreButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String storeName = newStoreNameField.getText();
                    if(authService.getLoggedUser().getRole().equals("ADMIN")) {
                        if(!storeName.isEmpty()) {
                            if(!storeService.alreadyExists(storeName)){
                                storeService.createStore(storeName);
                                AdminConsoleView.this.removeAll();
                                AdminConsoleView.this.add(new AdminConsoleView(authService, userService, storeService, inventoryService));
                                JOptionPane.showMessageDialog(AdminConsoleView.this,
                                        "Magasin créé avec succès!",
                                        "Succès", JOptionPane.INFORMATION_MESSAGE);
                                newStoreNameField.setText("");
                            }
                            else{
                                JOptionPane.showMessageDialog(AdminConsoleView.this,
                                        "Un magasin avec ce nom existe déjà.",
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
                            }
                        } else {
                            JOptionPane.showMessageDialog(AdminConsoleView.this,
                                    "Le nom du magasin ne peut pas être vide.",
                                    "Erreur", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    else{
                        JOptionPane.showMessageDialog(AdminConsoleView.this,
                                "Vous n'avez pas la permission de créer un magasin.",
                                "Erreur", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            JLabel delStoreNameLabel = new JLabel("Nom du magasin:");
            JTextField delStoreNameField = new JTextField(15);
            JButton delStoreButton = new JButton("Supprimer le magasin");
            delStoreButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String storeName = delStoreNameField.getText();
                    if(authService.getLoggedUser().getRole().equals("ADMIN")) {
                        if(!storeName.isEmpty()) {
                            if(storeService.alreadyExists(storeName)){
                                storeService.deleteStore(storeName);
                                AdminConsoleView.this.removeAll();
                                AdminConsoleView.this.add(new AdminConsoleView(authService, userService, storeService, inventoryService));
                                JOptionPane.showMessageDialog(AdminConsoleView.this,
                                        "Magasin supprimé avec succès!",
                                        "Succès", JOptionPane.INFORMATION_MESSAGE);
                                delStoreNameField.setText("");
                            }
                            else{
                                JOptionPane.showMessageDialog(AdminConsoleView.this,
                                        "Un magasin avec ce nom n'existe pas.",
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
                            }
                        } else {
                            JOptionPane.showMessageDialog(AdminConsoleView.this,
                                    "Le nom du magasin ne peut pas être vide.",
                                    "Erreur", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    else{
                        JOptionPane.showMessageDialog(AdminConsoleView.this,
                                "Vous n'avez pas la permission de supprimer un magasin.",
                                "Erreur", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });
            storeCreationPanel.add(newStoreNameLabel);
            storeCreationPanel.add(newStoreNameField);
            storeCreationPanel.add(createStoreButton);
            
            storeCreationPanel.add(delStoreNameLabel);
            storeCreationPanel.add(delStoreNameField);
            storeCreationPanel.add(delStoreButton);
            
            //ASSIGNATION EMPLOYE
            JPanel assignEmployeePanel = new JPanel(new FlowLayout());
            JLabel storeNameLabel = new JLabel("Nom du magasin:");
            JTextField storeNameField = new JTextField(10);
            JLabel employeeEmailLabel = new JLabel("Email de l'employé:");
            JTextField employeeEmailField = new JTextField(15);
            JButton assignEmployeeButton = new JButton("Assigner l'employé");
            assignEmployeeButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String storeName = storeNameField.getText();
                    String employeeEmail = employeeEmailField.getText();
                    if(authService.getLoggedUser().getRole().equals("ADMIN")) {
                        Store store = storeService.findStoreByName(storeName);
                        User user = UserService.getUserByEmail(employeeEmail);
                        List<User> employees = storeService.getEmployees(store.getId());
                        if((store != null && user != null)) {
                            if(!employees.contains(user)){
                                storeService.assignEmployee(user.getId(), store.getId());
                                JOptionPane.showMessageDialog(AdminConsoleView.this,
                                        "Employé assigné avec succès!",
                                        "Succès", JOptionPane.INFORMATION_MESSAGE);
                                storeNameField.setText("");
                                employeeEmailField.setText("");
                            }
                            else{
                                JOptionPane.showMessageDialog(AdminConsoleView.this,
                                        "Cet employé est déjà assigné à ce magasin.",
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
                            }
                        } else {
                            JOptionPane.showMessageDialog(AdminConsoleView.this,
                                    "Magasin ou employé introuvable.",
                                    "Erreur", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    else{
                        JOptionPane.showMessageDialog(AdminConsoleView.this,
                                "Vous n'avez pas la permission d'assigner un employé.",
                                "Erreur", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            assignEmployeePanel.add(storeNameLabel);
            assignEmployeePanel.add(storeNameField);    
            assignEmployeePanel.add(employeeEmailLabel);
            assignEmployeePanel.add(employeeEmailField);
            assignEmployeePanel.add(assignEmployeeButton);

            // CREATION ITEM

            JPanel itemCreationPanel = new JPanel(new FlowLayout());
            JLabel itemStoreNameLabel = new JLabel("Nom du magasin:");
            JTextField itemStoreNameField = new JTextField(10);
            JLabel itemNameLabel = new JLabel("Nom de l'article:");
            JTextField itemNameField = new JTextField(10);
            JLabel itemPriceLabel = new JLabel("Prix de l'article:");
            JTextField itemPriceField = new JTextField(7);
            JLabel itemQuantityLabel = new JLabel("Quantité de l'article:");
            JTextField itemQuantityField = new JTextField(5);
            JButton createItemButton = new JButton("Créer l'article");
            createItemButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String storeName = itemStoreNameField.getText();
                    String itemName = itemNameField.getText();
                    String itemPriceText = itemPriceField.getText();
                    String itemQuantityText = itemQuantityField.getText();
                    if(authService.getLoggedUser().getRole().equals("ADMIN")) {
                        Store store = storeService.findStoreByName(storeName);
                        if(!itemName.isEmpty() && !itemPriceText.isEmpty() && !itemQuantityText.isEmpty()) {
                            if(store != null) {
                                if(!storeService.itemAlreadyExists(store.getName(), itemName)){
                                    try {
                                        double itemPrice = Double.parseDouble(itemPriceText);
                                        int itemQuantity = Integer.parseInt(itemQuantityText);
                                        inventoryService.createItem(store.getId(), itemName, itemPrice, itemQuantity);
                                        JOptionPane.showMessageDialog(AdminConsoleView.this,
                                                "Article créé avec succès!",
                                                "Succès", JOptionPane.INFORMATION_MESSAGE);
                                        itemStoreNameField.setText("");
                                        itemNameField.setText("");
                                        itemPriceField.setText("");
                                        itemQuantityField.setText("");
                                    } catch (NumberFormatException ex) {
                                        JOptionPane.showMessageDialog(AdminConsoleView.this,
                                                "Prix ou quantité invalide.",
                                                "Erreur", JOptionPane.ERROR_MESSAGE);
                                    }
                                }
                                else{
                                    JOptionPane.showMessageDialog(AdminConsoleView.this,
                                            "Un article avec ce nom existe déjà dans ce magasin.",
                                            "Erreur", JOptionPane.ERROR_MESSAGE);
                                }
                            }
                            else{
                                JOptionPane.showMessageDialog(AdminConsoleView.this,
                                    "Magasin introuvable.",
                                    "Erreur", JOptionPane.ERROR_MESSAGE);
                            }
                        } else {
                            JOptionPane.showMessageDialog(AdminConsoleView.this,
                                        "Tous les champs doivent être remplis.",
                                        "Erreur", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    else{
                        JOptionPane.showMessageDialog(AdminConsoleView.this,
                                "Vous n'avez pas la permission de créer un article.",
                                "Erreur", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            itemCreationPanel.add(itemStoreNameLabel);
            itemCreationPanel.add(itemStoreNameField);
            itemCreationPanel.add(itemNameLabel);
            itemCreationPanel.add(itemNameField);
            itemCreationPanel.add(itemPriceLabel);
            itemCreationPanel.add(itemPriceField);
            itemCreationPanel.add(itemQuantityLabel);
            itemCreationPanel.add(itemQuantityField);
            itemCreationPanel.add(createItemButton);

            //LISTE DES MAGASINS
            JPanel storePanel = new JPanel(new BorderLayout());
    
            JLabel storeListLabel = new JLabel("Liste des magasins");
            storeListLabel.setFont(new Font("Arial", Font.PLAIN, 30));
            storeListLabel.setHorizontalAlignment(SwingConstants.LEFT);

            storePanel.add(storeListLabel, BorderLayout.NORTH);

            JPanel storeListHeaders = new JPanel(new FlowLayout(FlowLayout.LEFT));
            storeListHeaders.add(new JLabel("ID"));
            storeListHeaders.add(new JLabel(" - "));
            storeListHeaders.add(new JLabel("Nom"));
            
            storePanel.add(storeListHeaders, BorderLayout.CENTER);

            List<Store> stores = storeService.getStores();
            ScrollPane scrollListPanel = new ScrollPane();
            JPanel storeListPanel = new JPanel();
            storeListPanel.setLayout(new BoxLayout(storeListPanel, BoxLayout.Y_AXIS));
            for(Store store : stores){
                JPanel storeIterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
                JLabel storeIterIdLabel = new JLabel(String.valueOf(store.getId()));
                JLabel storeIterNameLabel = new JLabel(store.getName());

                storeIterPanel.add(storeIterIdLabel);
                storeIterPanel.add(new JLabel(" - "));
                storeIterPanel.add(storeIterNameLabel);
                storeListPanel.add(storeIterPanel);
            }
            scrollListPanel.add(storeListPanel);
            storePanel.add(scrollListPanel, BorderLayout.SOUTH);

            //AJOUT DES COMPOSANTS
            JPanel mainPanel = new JPanel(new BorderLayout());

            JPanel actionPanel = new JPanel(new BorderLayout());
            actionPanel.add(storeCreationPanel, BorderLayout.NORTH);
            actionPanel.add(assignEmployeePanel, BorderLayout.CENTER);
            actionPanel.add(itemCreationPanel, BorderLayout.SOUTH);
            mainPanel.add(actionPanel, BorderLayout.NORTH);

            mainPanel.add(storePanel, BorderLayout.CENTER);

            add(mainPanel);
            
        }
        else{
            JLabel noAccessLabel = new JLabel("Vous n'avez pas accès à la console de gestion.");
            noAccessLabel.setFont(new Font("Arial", Font.BOLD, 18));
            noAccessLabel.setHorizontalAlignment(SwingConstants.CENTER);
            this.setLayout(new BorderLayout());
            this.add(noAccessLabel, BorderLayout.CENTER);
            add(noAccessLabel);
        }
    }
}