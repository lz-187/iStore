package com.istore.view;
import com.istore.service.InventoryService;
import com.istore.service.StoreService;
import com.istore.model.Item;
import java.util.List;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import com.istore.model.Store;
import com.istore.model.User;

public class StoreView extends JPanel{
    public StoreView(Store store, StoreService storeService, InventoryService inventoryService) {
        List<User> employees = storeService.getEmployees(store.getId());    
        List<Item> inventory = storeService.getInventory(store.getId());

        JPanel mainPanel = new JPanel(new BorderLayout());

        //INVENTAIRE DU MAGASIN
        JLabel inventoryLabel = new JLabel("Inventaire du magasin : " + store.getName());
        inventoryLabel.setFont(new Font("Arial", Font.BOLD, 24));
        inventoryLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel inventoryPanel = new JPanel(new BorderLayout());

        JPanel inventoryHeaderPanel = new JPanel(new FlowLayout());
        inventoryHeaderPanel.add(new JLabel("ID"));
        inventoryHeaderPanel.add(new JLabel("Nom"));  
        inventoryHeaderPanel.add(new JLabel("Prix"));
        inventoryHeaderPanel.add(new JLabel("Stock"));
        inventoryHeaderPanel.add(new JLabel("Actions"));

        JPanel inventoryItemsPanel = new JPanel();
        inventoryItemsPanel.setLayout(new BoxLayout(inventoryItemsPanel, BoxLayout.Y_AXIS));

        for(Item item : inventory){
            JPanel itemPanel = new JPanel(new GridLayout(0, 4));

            JLabel idLabel = new JLabel("ID: " + item.getId());
            JLabel nameLabel = new JLabel("Nom: " + item.getName());
            JLabel priceLabel = new JLabel("Prix: " + item.getPrice());

            JPanel updatePanel = new JPanel(new FlowLayout());
            JTextField stockField = new JTextField(String.valueOf(item.getQuantity()), 5);
            updatePanel.add(new JLabel("Quantité: "));
            updatePanel.add(stockField);
            JButton setButton = new JButton("Modifier le stock");
            updatePanel.add(setButton);
            setButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        int newStock = Integer.parseInt(stockField.getText());
                        if(newStock >= 0){
                            inventoryService.updateQuantity(item.getId(), newStock);
                            item.setQuantity(newStock);
                        }
                        else{
                            JOptionPane.showMessageDialog(updatePanel, "La quantité ne peut pas être négative.", "Erreur", JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(updatePanel, "Veuillez entrer un nombre valide.", "Erreur", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            itemPanel.add(idLabel);
            itemPanel.add(nameLabel);
            itemPanel.add(priceLabel);
            itemPanel.add(updatePanel);
            inventoryItemsPanel.add(itemPanel);
        }

        JScrollPane scrollPane = new JScrollPane(inventoryItemsPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        inventoryPanel.add(inventoryLabel, BorderLayout.NORTH);
        inventoryPanel.add(inventoryHeaderPanel, BorderLayout.CENTER);
        inventoryPanel.add(scrollPane, BorderLayout.SOUTH);
        
        //EMPLOYES DU MAGASIN
        JLabel employeesLabel = new JLabel("Employés du magasin : " + store.getName());
        employeesLabel.setFont(new Font("Arial", Font.BOLD, 24));
        employeesLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JTable employeesTable = new JTable(new UserTableModel(employees));
        JScrollPane employeesScrollPane = new JScrollPane(employeesTable);
        employeesScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        JPanel employeesPanel = new JPanel(new BorderLayout());
        employeesPanel.add(employeesLabel, BorderLayout.NORTH);
        employeesPanel.add(employeesScrollPane, BorderLayout.CENTER);


        //AJOUT DES COMPOSANTS

        mainPanel.add(inventoryPanel, BorderLayout.NORTH);
        mainPanel.add(employeesPanel, BorderLayout.CENTER);
        add(mainPanel);
    }
}