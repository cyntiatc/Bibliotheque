package com.bibliotheque.dao;

import com.bibliotheque.model.Membre;
import com.bibliotheque.utilities.DBConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MembreDAO {

    public void inscrireMembre(Membre membre) {
        String sql = "INSERT INTO membres (nom, prenom, email, adhesion_date) VALUES (?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, membre.getNom());
            ps.setString(2, membre.getPrenom());
            ps.setString(3, membre.getEmail());
            ps.setDate(4, Date.valueOf(membre.getAdhesionDate().toString()));
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'inscription du membre : " + e.getMessage());
        }
    }

    public List<Membre> getAllMembres() {
        List<Membre> membres = new ArrayList<>();
        String sql = "SELECT * FROM membres";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Membre membre = new Membre(
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        LocalDate.parse(rs.getString("adhesion_date"))
                );
                membres.add(membre);
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la récupération des membres : " + e.getMessage());
        }
        return membres;
    }

    public void modifierMembre(Membre membre) {
        String sql = "UPDATE membres SET nom =?, prenom =?, email =? WHERE id =?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, membre.getNom());
            ps.setString(2, membre.getPrenom());
            ps.setString(3, membre.getEmail());
            ps.setInt(4, membre.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erreur lors de la mise à jour du membre : " + e.getMessage());
        }
    }

    public void supprimerMembre(int id) {
        String sql = "DELETE FROM membres WHERE id =?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression du membre : " + e.getMessage());
        }
    }
}