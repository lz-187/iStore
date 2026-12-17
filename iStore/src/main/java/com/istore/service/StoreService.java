package com.istore.service;

import com.istore.config.DatabaseManager;
import com.istore.model.Store;
import com.istore.model.User;
import com.istore.model.Item;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StoreService {
    public List<Store> getStores() {
        return Store.findAll();
    }
    public void createStore(String name) {
        if (alreadyExists(name)) {
            System.out.println("Erreur : Ce nom de magasin existe deja.");
            return;
        }
        Store newStore = new Store(name);
        newStore.save();
        System.out.println("Magasin cree avec succes.");
    }

    public void deleteStore(String name) {
        String sql = "DELETE FROM stores WHERE name = ?";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.executeUpdate();
            System.out.println("Magasin supprime avec succes.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public Store findStoreById(int id) {
        String sql = "SELECT * FROM stores WHERE id = ?";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Store store = new Store();
                store.setId(rs.getInt("id"));
                store.setName(rs.getString("name"));
                return store;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public Store findStoreByName(String name) {
        String sql = "SELECT * FROM stores WHERE name = ?";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Store store = new Store();
                store.setId(rs.getInt("id"));
                store.setName(rs.getString("name"));
                return store;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public boolean alreadyExists(String name) {
        String sql = "SELECT * FROM stores WHERE name = ?";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }
    public void assignEmployee(int userId, int storeId) {
        String sql = "INSERT INTO user_store_access (user_id, store_id) VALUES (?, ?)";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setInt(2, storeId);
            pstmt.executeUpdate();
            System.out.println("Employe assigne au magasin.");
        } catch (SQLException e) {
            System.out.println("Erreur : Cet employe est deja dans ce magasin.");
        }
    }

    public List<User> getEmployees(int storeId) {
        List<User> employees = new ArrayList<>();
        String sql = "SELECT u.id, u.email, u.pseudo, u.password, u.role FROM users u " +
                "JOIN user_store_access usa ON u.id = usa.user_id " +
                "WHERE usa.store_id = ?";

        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, storeId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                u.setPseudo(rs.getString("pseudo"));
                u.setRole(rs.getString("role"));
                employees.add(u);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return employees;
    }

    public List<Item> getInventory(int storeId) {
        List<Item> inventory = new ArrayList<>();
        String sql = "SELECT * FROM items WHERE store_id = ?";

        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, storeId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Item item = new Item();
                item.setId(rs.getInt("id"));
                item.setName(rs.getString("name"));
                item.setPrice(rs.getDouble("price"));
                item.setQuantity(rs.getInt("quantity"));
                item.setStoreId(rs.getInt("store_id"));
                inventory.add(item);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return inventory;
    }

    public Boolean itemAlreadyExists(String storeName, String itemName) {
        Store store = findStoreByName(storeName);
        String sql = "SELECT * FROM items WHERE store_id = ? AND name = ?";
        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, store.getId());
            pstmt.setString(2, itemName);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public Boolean isEmployee(int userId, int storeId){
        List<User> storeEmployees = getEmployees(storeId);
        for(int i=0; i<storeEmployees.size(); i++){
            if(storeEmployees.get(i).getId()==userId){
                return true;
            }
        }
        return false;
    }
}