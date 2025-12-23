package com.example.reservation;

import java.sql.*;

public class DB {
    private static final String DB_URL = "jdbc:sqlite:reservation.db";

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public static void init() throws SQLException {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            // Créer la table resource
            stmt.execute("CREATE TABLE IF NOT EXISTS resource (" +
                    "id TEXT PRIMARY KEY," +
                    "nom TEXT NOT NULL," +
                    "e_mail TEXT" +
                    ")");

            // Créer la table user
            stmt.execute("CREATE TABLE IF NOT EXISTS user (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "nom TEXT NOT NULL," +
                    "type TEXT," +
                    "etat TEXT" +
                    ")");

            // Créer la table reserve
            stmt.execute("CREATE TABLE IF NOT EXISTS reserve (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "date TEXT NOT NULL," +
                    "heure_debut TEXT NOT NULL," +
                    "heure_fin TEXT NOT NULL," +
                    "resource TEXT NOT NULL," +
                    "user_nom TEXT NOT NULL," +
                    "user_email TEXT" +
                    ")");

            // Insérer des ressources par défaut si la table est vide
            try (Statement checkStmt = conn.createStatement();
                 ResultSet rs = checkStmt.executeQuery("SELECT COUNT(*) FROM resource")) {
                if (rs.next() && rs.getInt(1) == 0) {
                    stmt.execute("INSERT INTO resource(id, nom, e_mail) VALUES ('R1', 'Salle de réunion A', 'salleA@example.com')");
                    stmt.execute("INSERT INTO resource(id, nom, e_mail) VALUES ('R2', 'Salle de réunion B', 'salleB@example.com')");
                    stmt.execute("INSERT INTO resource(id, nom, e_mail) VALUES ('R3', 'Projecteur', 'proj@example.com')");
                    stmt.execute("INSERT INTO resource(id, nom, e_mail) VALUES ('R4', 'Ordinateur portable', 'laptop@example.com')");
                }
            }
        }
    }
}
