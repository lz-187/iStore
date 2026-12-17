package com.istore.model;

import com.istore.config.DatabaseManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Store {

    private int id;
    private String name;

    public Store() {
    }

    public Store(String name) {
        this.name = name;
    }

    public Store(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public static Store findById(int id) {
        Store store = null;
        String sql = "SELECT * FROM stores WHERE id = ?";

        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                store = new Store();
                store.setId(rs.getInt("id"));
                store.setName(rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return store;
    }

    public static List<Store> findAll() {
        List<Store> stores = new ArrayList<>();
        String sql = "SELECT * FROM stores";

        try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Store store = new Store();
                store.setId(rs.getInt("id"));
                store.setName(rs.getString("name"));
                stores.add(store);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stores;
    }

    public void save() {
        try {
            if (this.id == 0) {
                String sql = "INSERT INTO stores (name) VALUES (?)";
                try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
                    pstmt.setString(1, this.name);
                    pstmt.executeUpdate();
                }
            } else {
                String sql = "UPDATE stores SET name = ? WHERE id = ?";
                try (PreparedStatement pstmt = DatabaseManager.getInstance().getConnection().prepareStatement(sql)) {
                    pstmt.setString(1, this.name);
                    pstmt.setInt(2, this.id);
                    pstmt.executeUpdate();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}