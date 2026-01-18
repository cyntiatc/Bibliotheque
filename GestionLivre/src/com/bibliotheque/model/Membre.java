package com.bibliotheque.model;

import java.time.LocalDate;

public class Membre {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private LocalDate adhesion_date;

    public Membre(int id, String nom, String prenom, String email, LocalDate adhesion_date) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.adhesion_date = adhesion_date;
    }

    public Membre(String nom, String prenom, String email, LocalDate adhesion_date) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.adhesion_date = adhesion_date;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDate getAdhesionDate() { return adhesion_date; }
    public void setAdhesionDate(LocalDate adhesion_date) { this.adhesion_date = adhesion_date; }

    public void afficherDetails() {
        System.out.println("ID: " + id);
        System.out.println("Nom: " + nom);
        System.out.println("Prénom: " + prenom);
        System.out.println("Email: " + email);
        System.out.println("Date d'adhésion: " + adhesion_date);
    }
}