package com.bibliotheque.model;

public class Livre {
    private int id;
    private String titre;
    private String auteur;
    private String categorie;
    private int nombre_exemplaires;

    public Livre(int id, String titre, String auteur, String categorie, int nombre_exemplaires) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.categorie = categorie;
        this.nombre_exemplaires = nombre_exemplaires;
    }

    public Livre(String titre, String auteur, String categorie, int nombre_exemplaires) {
        this.titre = titre;
        this.auteur = auteur;
        this.categorie = categorie;
        this.nombre_exemplaires = nombre_exemplaires;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getAuteur() { return auteur; }
    public void setAuteur(String auteur) { this.auteur = auteur; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    public int getNombreExemplaires() { return nombre_exemplaires; }
    public void setNombreExemplaires(int nombre_exemplaires) { this.nombre_exemplaires = nombre_exemplaires; }

    public void afficherDetails() {
        System.out.println("ID: " + id);
        System.out.println("Titre: " + titre);
        System.out.println("Auteur: " + auteur);
        System.out.println("Categorie: " + categorie);
        System.out.println("Exemplaires: " + nombre_exemplaires);
    }
}