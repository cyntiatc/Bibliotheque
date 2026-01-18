package com.bibliotheque.dao;

import com.bibliotheque.model.Emprunt;
import com.bibliotheque.utilities.DBConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmpruntDAO {

    public void enregistrerEmprunt(Emprunt emprunt) {
        String sql = "INSERT INTO emprunts (membre_id, livre_id, date_emprunt, date_retour_prevue) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, emprunt.getMembreId());
            ps.setInt(2, emprunt.getLivreId());
            ps.setDate(3, Date.valueOf(emprunt.getDateEmprunt()));
            ps.setDate(4, Date.valueOf(emprunt.getDateRetourPrevue()));
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void retournerLivre(int idEmprunt, LocalDate dateRetourEffective) {
        String sql = "UPDATE emprunts SET date_retour_effective = ? WHERE id_emprunt = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(dateRetourEffective));
            ps.setInt(2, idEmprunt);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Emprunt> getAllEmprunts() {
        List<Emprunt> emprunts = new ArrayList<>();
        String sql = "SELECT * FROM emprunts";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Emprunt e = new Emprunt(
                        rs.getInt("id_emprunt"),
                        rs.getInt("membre_id"),
                        rs.getInt("livre_id"),
                        rs.getDate("date_emprunt").toLocalDate(),
                        rs.getDate("date_retour_prevue").toLocalDate(),
                        rs.getDate("date_retour_effective") != null ? rs.getDate("date_retour_effective").toLocalDate() : null
                );
                emprunts.add(e);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return emprunts;
    }

    // Méthère pour récupérer emprunts en cours (non retournés)
    public List<Emprunt> getEmpruntsEnCours() {
        List<Emprunt> emprunts = new ArrayList<>();
        String sql = "SELECT * FROM emprunts WHERE date_retour_effective IS NULL";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Emprunt e = new Emprunt(
                        rs.getInt("id_emprunt"),
                        rs.getInt("membre_id"),
                        rs.getInt("livre_id"),
                        rs.getDate("date_emprunt").toLocalDate(),
                        rs.getDate("date_retour_prevue").toLocalDate(),
                        rs.getDate("date_retour_effective") != null ? rs.getDate("date_retour_effective").toLocalDate() : null
                );
                emprunts.add(e);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return emprunts;
    }
}