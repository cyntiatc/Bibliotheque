package com.bibliotheque.model;

import java.time.LocalDate;

public class Emprunt {
    private int id_emprunt;
    private int membre_id;
    private int livre_id;
    private LocalDate date_emprunt;
    private LocalDate date_retour_prevue;
    private LocalDate date_retour_effective;

    public Emprunt(int id_emprunt, int membre_id, int livre_id, LocalDate date_emprunt,
                   LocalDate date_retour_prevue, LocalDate date_retour_effective) {
        this.id_emprunt = id_emprunt;
        this.membre_id = membre_id;
        this.livre_id = livre_id;
        this.date_emprunt = date_emprunt;
        this.date_retour_prevue = date_retour_prevue;
        this.date_retour_effective = date_retour_effective;
    }

    public Emprunt(int membre_id, int livre_id, LocalDate date_emprunt, LocalDate date_retour_prevue) {
        this.membre_id = membre_id;
        this.livre_id = livre_id;
        this.date_emprunt = date_emprunt;
        this.date_retour_prevue = date_retour_prevue;
    }

    public int getIdEmprunt() { return id_emprunt; }
    public void setIdEmprunt(int id_emprunt) { this.id_emprunt = id_emprunt; }

    public int getMembreId() { return membre_id; }
    public void setMembreId(int membre_id) { this.membre_id = membre_id; }

    public int getLivreId() { return livre_id; }
    public void setLivreId(int livre_id) { this.livre_id = livre_id; }

    public LocalDate getDateEmprunt() { return date_emprunt; }
    public void setDateEmprunt(LocalDate date_emprunt) { this.date_emprunt = date_emprunt; }

    public LocalDate getDateRetourPrevue() { return date_retour_prevue; }
    public void setDateRetourPrevue(LocalDate date_retour_prevue) { this.date_retour_prevue = date_retour_prevue;}

    public LocalDate getDateRetourEffective() { return date_retour_effective; }
    public void setDateRetourEffective(LocalDate date_retour_effective) { this.date_retour_effective = date_retour_effective; }

    public double calculerPenalite() {
        if (date_retour_effective != null && date_retour_prevue != null && date_retour_effective.isAfter(date_retour_prevue)) {
            long joursRetard = java.time.temporal.ChronoUnit.DAYS.between(date_retour_prevue, date_retour_effective);
            return joursRetard * 100; // 100 F CFA par jour
        }
        return 0;
    }

    public void afficherDetails() {
        System.out.println("ID Emprunt: " + id_emprunt);
        System.out.println("Membre ID: " + membre_id);
        System.out.println("Livre ID: " + livre_id);
        System.out.println("Date d'emprunt: " + date_emprunt);
        System.out.println("Date de retour prévue: " + date_retour_prevue);
        System.out.println("Date de retour effective: " + date_retour_effective);
        System.out.println("Pénalité: " + calculerPenalite() + " F CFA");
    }
}