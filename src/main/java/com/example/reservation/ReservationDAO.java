package com.example.reservation;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO {

    public static List<Reservation> getAllReservations() throws SQLException {
        List<Reservation> reservations = new ArrayList<>();
        String query = "SELECT id, date, heure_debut, heure_fin, resource, user_nom, user_email FROM reserve ORDER BY date, heure_debut";
        
        try (Connection conn = DB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Reservation res = new Reservation(
                    rs.getInt("id"),
                    rs.getString("date"),
                    rs.getString("heure_debut"),
                    rs.getString("heure_fin"),
                    rs.getString("resource"),
                    rs.getString("user_nom"),
                    rs.getString("user_email")
                );
                reservations.add(res);
            }
        }
        return reservations;
    }

    public static void addReservation(Reservation reservation) throws SQLException {
        String query = "INSERT INTO reserve(date, heure_debut, heure_fin, resource, user_nom, user_email) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, reservation.getDate());
            pstmt.setString(2, reservation.getHeureDebut());
            pstmt.setString(3, reservation.getHeureFin());
            pstmt.setString(4, reservation.getResource());
            pstmt.setString(5, reservation.getUserNom());
            pstmt.setString(6, reservation.getUserEmail());
            pstmt.executeUpdate();
        }
    }

    public static void deleteReservation(int id) throws SQLException {
        String query = "DELETE FROM reserve WHERE id = ?";
        
        try (Connection conn = DB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
}
