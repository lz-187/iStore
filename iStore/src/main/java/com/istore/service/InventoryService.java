package com.istore.service;

import com.istore.config.DatabaseManager;
import com.istore.model.Item;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InventoryService {

    public void createItem(int storeId, String name, double price, int quantity) {
        String sql = "INSERT INTO items (name, price, quantity, store_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setDouble(2, price);
            pstmt.setInt(3, quantity);
            pstmt.setInt(4, storeId);
            pstmt.executeUpdate();
            System.out.println("Objet cree avec succes.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public List<Item> getInventory(int storeId) {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT * FROM items WHERE store_id = ?";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, storeId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                items.add(new Item(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getInt("store_id")
                ));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return items;
    }

    public void updateQuantity(int itemId, int newAmount) {
        String sql = "UPDATE items SET quantity = ? WHERE id = ?";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, newAmount);
            pstmt.setInt(2, itemId);
            pstmt.executeUpdate();
            System.out.println("Quantite mise a jour.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}