package com.istore.view;
import com.istore.service.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import com.istore.model.Whitelist;

public class UsersView extends JPanel {
    private UserTableModel tableModel;
    private Integer userToDeleteId = null;

    public UsersView(AuthService authService, UserService userService, StoreService storeService, InventoryService inventoryService, JFrame softwareFrame) {
        tableModel = new UserTableModel(UserService.getUsers());
        JTable usersTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(usersTable);

        usersTable.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;

            int viewRow = usersTable.getSelectedRow();
            if (viewRow == -1) return;

            this.userToDeleteId = tableModel.getUserAt(viewRow);
        });

        JButton delButton = new JButton("Supprimer Utilisateur");
        delButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(userToDeleteId!=null){
                    if(authService.getLoggedUser().getRole().equals("ADMIN")) {
                        userService.deleteUser(userToDeleteId);
                        tableModel.removeUserById(userToDeleteId);
                        if(authService.getLoggedUser().getId()==userToDeleteId){
                            userService.deleteUser(authService.getLoggedUser().getId());
                            authService.logout();
                            AuthFrame authFrame = new AuthFrame(authService, userService, storeService, inventoryService);
                            authFrame.setVisible(true);
                            softwareFrame.dispose();
                        }
                    }
                    else{
                        JOptionPane.showMessageDialog(UsersView.this, "Vous n'avez pas la permission de supprimer cet utilisateur.", "Erreur", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        JPanel whiteListPanel = new JPanel(new FlowLayout());
        JLabel whiteListLabel = new JLabel("Ajouter utilisateur dans la whitelist");
        JTextField whiteListField = new JTextField("Email", 20);
        JButton whiteListButton = new JButton("Ajouter à la whitelist");
        whiteListButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String emailToWhitelist = whiteListField.getText();
                if(authService.getLoggedUser().getRole().equals("ADMIN")) {
                    Whitelist.addEmail(emailToWhitelist);
                    JOptionPane.showMessageDialog(UsersView.this, "Email ajouté à la whitelist.");
                } else {
                    JOptionPane.showMessageDialog(UsersView.this, "Vous n'avez pas la permission d'ajouter des emails à la whitelist.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        whiteListPanel.add(whiteListLabel);
        whiteListPanel.add(whiteListField); 
        whiteListPanel.add(whiteListButton);
        

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(whiteListPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(delButton, BorderLayout.SOUTH);
        add(panel);
    }

    public UserTableModel getTableModel() {
        return tableModel;
    }
}