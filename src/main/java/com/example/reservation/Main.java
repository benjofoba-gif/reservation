package com.example.reservation;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            // Initialiser la base de données
            DB.init();

            // Lancer l'interface Swing sur l'EDT
            SwingUtilities.invokeLater(() -> {
                MainFrame frame = new MainFrame();
                frame.setVisible(true);
            });
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erreur d'initialisation: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }
}
