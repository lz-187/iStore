package com.istore.view;
import javax.swing.*;
import java.awt.*;
import com.istore.service.AuthService;
import com.istore.service.UserService;
import com.istore.service.StoreService;
import com.istore.service.InventoryService;

public class SoftwareFrame extends JFrame {
    public SoftwareFrame(AuthService authService, UserService userService, StoreService storeService, InventoryService inventoryService) {
        setTitle("Logiciel iStore");
        setSize(1200, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        if(authService.getLoggedUser() == null) {
            AuthFrame authFrame = new AuthFrame(authService,userService,storeService,inventoryService);
            authFrame.setVisible(true);
            this.dispose();
        }
        else{

            JTabbedPane tabs = new JTabbedPane();

            
            UsersView usersPanel = new UsersView(authService, userService, storeService, inventoryService, this); 
            UserProfileView userProfilePanel = new UserProfileView(authService, userService, storeService, inventoryService, this, usersPanel); 
            StoreManagementView storePanel = new StoreManagementView(authService, userService, storeService, inventoryService);
            AdminConsoleView managementConsolePanel = new AdminConsoleView(authService, userService, storeService, inventoryService);

            tabs.addTab("Mon compte", userProfilePanel);
            tabs.addTab("Utilisateurs", usersPanel);
            tabs.addTab("Gestion de Magasin", storePanel);
            tabs.addTab("Console d'administration", managementConsolePanel);

            add(tabs, BorderLayout.CENTER);

        }
    }
}