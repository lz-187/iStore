package com.istore.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.istore.util.PasswordUtils;

public class DatabaseManager {

    private static DatabaseManager instance;
    private Connection connection;
    private final String URL = "jdbc:sqlite:istore.db";

    private DatabaseManager() {
        try {
            connection = DriverManager.getConnection(URL);
            System.out.println("Connexion à SQLite établie !");
            createTables();
        } catch (SQLException e) {
            System.err.println("Erreur de connexion : " + e.getMessage());
        }
    }

    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        } else {
            try {
                if (instance.getConnection().isClosed()) {
                    instance = new DatabaseManager();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    private void createTables() {
        String usersTable = "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "email TEXT UNIQUE NOT NULL," +
                "pseudo TEXT," +
                "password TEXT NOT NULL," +
                "role TEXT DEFAULT 'USER'" +
                ");";

        String itemsTable = "CREATE TABLE IF NOT EXISTS items (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "price REAL," +
                "quantity INTEGER," +
                "store_id INTEGER" +
                ");";

        String storesTable = "CREATE TABLE IF NOT EXISTS stores (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL" +
                ");";

        String whitelistTable = "CREATE TABLE IF NOT EXISTS whitelist (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "email TEXT UNIQUE NOT NULL" +
                ");";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(usersTable);
            stmt.execute(itemsTable);
            stmt.execute(storesTable);
            stmt.execute(whitelistTable);
            System.out.println("Tables vérifiées/créées.");
        } catch (SQLException e) {
            System.err.println("Erreur lors de la création des tables : " + e.getMessage());
        }
    }

    private void insertData(){
        String insertUsers =
        "INSERT OR IGNORE INTO users (email, pseudo, password, role) VALUES " +
        "('admin@istore.com','admin','" + PasswordUtils.hashPassword("admin123") + "','ADMIN')," +
        "('alice@istore.com','alice','" + PasswordUtils.hashPassword("alice123") + "','USER')," +
        "('bob@istore.com','bob','" + PasswordUtils.hashPassword("bob123") + "','USER')," +
        "('charlie@istore.com','charlie','" + PasswordUtils.hashPassword("charlie123") + "','USER')," +
        "('david@istore.com','david','" + PasswordUtils.hashPassword("david123") + "','USER')," +
        "('emma@istore.com','emma','" + PasswordUtils.hashPassword("emma123") + "','USER')," +
        "('frank@istore.com','frank','" + PasswordUtils.hashPassword("frank123") + "','USER')," +
        "('gina@istore.com','gina','" + PasswordUtils.hashPassword("gina123") + "','USER')," +
        "('henry@istore.com','henry','" + PasswordUtils.hashPassword("henry123") + "','USER')," +
        "('irene@istore.com','irene','" + PasswordUtils.hashPassword("irene123") + "','USER');";

        String insertStores =
                "INSERT OR IGNORE INTO stores (name) VALUES " +
                "('iStore Paris')," +
                "('iStore Lyon')," +
                "('iStore Marseille')," +
                "('iStore Lille')," +
                "('iStore Bordeaux');";

        String insertItems =
                "INSERT OR IGNORE INTO items (name, price, quantity, store_id) VALUES " +
                "('iPhone 15',1199.99,10,50)," +
                "('iPhone 15 Pro',1299.99,8,50)," +
                "('MacBook Air M2',1499.99,5,50)," +
                "('MacBook Pro M3',2499.99,3,50)," +

                "('iPad Pro',1099.99,7,51)," +
                "('iPad Air',699.99,12,51)," +
                "('Apple Watch S9',499.99,15,51)," +
                "('Apple Watch Ultra',899.99,4,51)," +

                "('AirPods Pro',279.99,20,52)," +
                "('AirPods Max',629.99,6,52)," +
                "('Magic Keyboard',199.99,10,52)," +
                "('Magic Mouse',99.99,18,52)," +

                "('Apple TV 4K',169.99,9,53)," +
                "('HomePod Mini',109.99,14,53)," +
                "('HomePod',349.99,5,53)," +
                "('AirTag (pack 4)',129.99,11,53)," +

                "('iMac M3',1799.99,4,54)," +
                "('Mac Studio',2299.99,2,54)," +
                "('Studio Display',1899.99,3,54)," +
                "('Magic Trackpad',149.99,8,54);";

        String insertWhitelist =
                "INSERT OR IGNORE INTO whitelist (email) VALUES " +
                "('admin@istore.com')," +
                "('alice@istore.com')," +
                "('bob@istore.com')," +
                "('charlie@istore.com')," +
                "('emma@istore.com');";
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(insertUsers);
            stmt.execute(insertStores);
            stmt.execute(insertItems);
            stmt.execute(insertWhitelist);
            System.out.println("Tables vérifiées/créées.");
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'insertion des données' : " + e.getMessage());
        }
    }

    private void deleteData(){
        String delUsers = "DELETE FROM users";
        String delWhiteListed = "DELETE FROM whitelist";
        String delItems = "DELETE FROM items";
        String delStores = "DELETE FROM stores";

        try (Statement stmt = connection.createStatement()) {
            // stmt.execute(delUsers);
            stmt.execute(delWhiteListed);
            stmt.execute(delItems);
            stmt.execute(delStores);
            System.out.println("Tables vérifiées/créées.");
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'insertion des données' : " + e.getMessage());
        }
    }
}