## iStore - logiciel de gestion de magasin Java Swing

Ceci est un projet de Java en Swing, destiné à la gestion de magasins, employés et stocks avec console d'administration.

## Accès au logiciel

- Exécuter le Main.java dans src/main/java/com/istore
- Aller dans DatabaseManager.java dans src/main/java/com/istore/config pour voir les différents utilisateurs créés et leurs rôles, les mots de passe y sont mis volontairement pour tester facilment l'application avec différents rôles.

## Structure des Dossiers

L'architecture suit le pattern MVC / Active Record adapté pour Swing.

```text
src/main/java/com/istore
├── 📁 config
│   └── DatabaseManager.java   # Gestion de la connexion SQLite (Ne pas toucher)
│
├── 📁 model                   # [BACKEND] Les Données + SQL
│   ├── User.java              # Contient les champs + méthodes .save(), .delete()
│   └── Item.java              # Représente un objet de la BDD
│
├── 📁 service                 # [BACKEND] La Logique Métier
│   ├── AuthService.java       # Gère le login, register, hashage
│   └── AdminService.java      # Actions complexes (ban, whitelist)
│
├── 📁 view                    # [FRONTEND] Interface Graphique (Swing)
│   ├── LoginFrame.java        # Fenêtre de connexion
│   ├── DashboardFrame.java    # Menu principal
│   └── InventoryFrame.java    # Tableau de stock
│
├── 📁 util                    # Outils transverses
│   └── PasswordUtils.java     # Fonctions statiques (Hash)
│
└── Main.java                  # Point d'entrée de l'application
