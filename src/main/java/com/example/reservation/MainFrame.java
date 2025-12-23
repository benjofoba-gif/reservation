package com.example.reservation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class MainFrame extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtDate;
    private JTextField txtHeureDebut;
    private JTextField txtHeureFin;
    private JComboBox<Resource> cbResource;
    private JTextField txtNom;
    private JTextField txtEmail;

    public MainFrame() {
        setTitle("Application de Réservation de Ressources");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(true);

        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel du formulaire
        JPanel formPanel = createFormPanel();
        mainPanel.add(formPanel, BorderLayout.NORTH);

        // Panel du tableau
        JPanel tablePanel = createTablePanel();
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        // Panel des boutons
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        loadReservations();
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 6, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Nouvelle Réservation"));

        panel.add(new JLabel("Date (YYYY-MM-DD):"));
        txtDate = new JTextField();
        panel.add(txtDate);

        panel.add(new JLabel("Heure début (HH:MM):"));
        txtHeureDebut = new JTextField();
        panel.add(txtHeureDebut);

        panel.add(new JLabel("Heure fin (HH:MM):"));
        txtHeureFin = new JTextField();
        panel.add(txtHeureFin);

        panel.add(new JLabel("Ressource:"));
        cbResource = new JComboBox<>();
        panel.add(cbResource);

        panel.add(new JLabel("Votre nom:"));
        txtNom = new JTextField();
        panel.add(txtNom);

        panel.add(new JLabel("Votre email:"));
        txtEmail = new JTextField();
        panel.add(txtEmail);

        loadResources();
        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Réservations"));

        tableModel = new DefaultTableModel(
            new String[]{"ID", "Date", "Début", "Fin", "Ressource", "Nom", "Email"}, 
            0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));

        JButton btnAdd = new JButton("Réserver");
        btnAdd.addActionListener(e -> addReservation());
        panel.add(btnAdd);

        JButton btnDelete = new JButton("Annuler la réservation");
        btnDelete.addActionListener(e -> deleteReservation());
        panel.add(btnDelete);

        JButton btnRefresh = new JButton("Rafraîchir");
        btnRefresh.addActionListener(e -> loadReservations());
        panel.add(btnRefresh);

        JButton btnExit = new JButton("Quitter");
        btnExit.addActionListener(e -> System.exit(0));
        panel.add(btnExit);

        return panel;
    }

    private void loadResources() {
        try {
            cbResource.removeAllItems();
            List<Resource> resources = ResourceDAO.getAllResources();
            for (Resource res : resources) {
                cbResource.addItem(res);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement des ressources: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadReservations() {
        try {
            tableModel.setRowCount(0);
            List<Reservation> reservations = ReservationDAO.getAllReservations();
            for (Reservation res : reservations) {
                tableModel.addRow(new Object[]{
                    res.getId(),
                    res.getDate(),
                    res.getHeureDebut(),
                    res.getHeureFin(),
                    res.getResource(),
                    res.getUserNom(),
                    res.getUserEmail()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement des réservations: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addReservation() {
        String date = txtDate.getText().trim();
        String heureDebut = txtHeureDebut.getText().trim();
        String heureFin = txtHeureFin.getText().trim();
        String nom = txtNom.getText().trim();
        String email = txtEmail.getText().trim();

        if (date.isEmpty() || heureDebut.isEmpty() || heureFin.isEmpty() || nom.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs obligatoires.", 
                "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Resource selectedResource = (Resource) cbResource.getSelectedItem();
        if (selectedResource == null) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner une ressource.", 
                "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Reservation reservation = new Reservation();
            reservation.setDate(date);
            reservation.setHeureDebut(heureDebut);
            reservation.setHeureFin(heureFin);
            reservation.setResource(selectedResource.getId());
            reservation.setUserNom(nom);
            reservation.setUserEmail(email);

            ReservationDAO.addReservation(reservation);

            JOptionPane.showMessageDialog(this, "Réservation créée avec succès!", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);

            // Effacer les champs
            txtDate.setText("");
            txtHeureDebut.setText("");
            txtHeureFin.setText("");
            txtNom.setText("");
            txtEmail.setText("");

            // Rafraîchir le tableau
            loadReservations();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la création de la réservation: " + e.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteReservation() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner une réservation à annuler.", 
                "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (Integer) tableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Êtes-vous sûr de vouloir annuler cette réservation?", 
            "Confirmation", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                ReservationDAO.deleteReservation(id);
                JOptionPane.showMessageDialog(this, "Réservation annulée avec succès!", 
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
                loadReservations();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Erreur lors de l'annulation: " + e.getMessage(), 
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
