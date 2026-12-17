package com.istore;

import com.istore.service.*;
import com.istore.view.AuthFrame;

public class Main {

    private static final AuthService authService = new AuthService();
    private static final StoreService storeService = new StoreService();
    private static final InventoryService inventoryService = new InventoryService();
    private static final UserService userService = new UserService();

    public static void main(String[] args) {
        if(authService.getLoggedUser() == null) {
            AuthFrame authFrame = new AuthFrame(authService, userService, storeService, inventoryService);
            authFrame.setVisible(true);
        }
    }
}