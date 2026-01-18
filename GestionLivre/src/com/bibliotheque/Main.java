package com.bibliotheque;

import com.bibliotheque.utilities.DBConnection;
import com.bibliotheque.model.Livre;
import com.bibliotheque.model.Membre;
import com.bibliotheque.model.Emprunt;
import com.bibliotheque.dao.LivreDAO;
import com.bibliotheque.dao.MembreDAO;
import com.bibliotheque.dao.EmpruntDAO;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

  static Scanner scanner = new Scanner(System.in);
  static LivreDAO livreDAO = new LivreDAO();
  static MembreDAO membreDAO = new MembreDAO();
  static EmpruntDAO empruntDAO = new EmpruntDAO();

  public static void main(String[] args) {
    // Vérifier connexion DB
    try {
      DBConnection.getConnection();
      System.out.println("Connexion à la base de données réussie !");
    } catch (Exception e) {
      System.out.println("Erreur de connexion à la DB !");
      e.printStackTrace();
      return;
    }

    int choix;
    do {
      afficherMenu();
      choix = scanner.nextInt();
      scanner.nextLine(); // consommer le saut de ligne
      switch (choix) {
        case 1:
          ajouterLivre();
          break;
        case 2:
          rechercherLivre();
          break;
        case 3:
          inscrireMembre();
          break;
        case 4:
          emprunterLivre();
          break;
        case 5:
          retournerLivre();
          break;
        case 6:
          afficherTousLivres();
          break;
        case 7:
          afficherTousEmprunts();
          break;
        case 8:
          System.out.println("Au revoir !");
          break;
        default:
          System.out.println("Choix invalide");
      }
    } while (choix != 8);
    scanner.close();
  }

  static void afficherMenu() {
    System.out.println("\n=== Menu ===");
    System.out.println("1. Ajouter un livre");
    System.out.println("2. Rechercher un livre par titre");
    System.out.println("3. Inscrire un nouveau membre");
    System.out.println("4. Enregistrer un emprunt");
    System.out.println("5. Retourner un livre");
    System.out.println("6. Afficher tous les livres");
    System.out.println("7. Afficher tous les emprunts");
    System.out.println("8. Quitter");
    System.out.print("Votre choix: ");
  }

  static void ajouterLivre() {
    System.out.print("Titre: ");
    String titre = scanner.nextLine();
    System.out.print("Auteur: ");
    String auteur = scanner.nextLine();
    System.out.print("Catégorie: ");
    String categorie = scanner.nextLine();
    System.out.print("Nombre d'exemplaires: ");
    int nombre_exemplaires = scanner.nextInt();
    scanner.nextLine();

    Livre livre = new Livre(titre, auteur, categorie, nombre_exemplaires);
    livreDAO.ajouterLivre(livre);
    System.out.println("Livre ajouté avec succès !");
  }

  static void rechercherLivre() {
    System.out.print("Entrer le titre du livre à rechercher: ");
    String titre = scanner.nextLine();
    List<Livre> livres = livreDAO.rechercherParTitre(titre);
    if (livres.isEmpty()) {
      System.out.println("Aucun livre trouvé.");
    } else {
      for (Livre l : livres) {
        l.afficherDetails();
        System.out.println("--------------");
      }
    }
  }

  static void inscrireMembre() {
    System.out.print("Nom: ");
    String nom = scanner.nextLine();
    System.out.print("Prénom: ");
    String prenom = scanner.nextLine();
    System.out.print("Email: ");
    String email = scanner.nextLine();
    LocalDate adhesion_date = LocalDate.now();

    Membre membre = new Membre(nom, prenom, email,adhesion_date);
    membreDAO.inscrireMembre(membre);
    System.out.println("Membre inscrit avec succès !");
  }

  static void emprunterLivre() {
    System.out.print("ID Membre: ");
    int membre_id = scanner.nextInt();
    System.out.print("ID Livre: ");
    int livre_id = scanner.nextInt();
    scanner.nextLine();

    // Vérifier si livre disponible
    Livre livre = livreDAO.getLivreById(livre_id);
    if (livre == null) {
      System.out.println("Livre introuvable.");
      return;
    }
    if (livre.getNombreExemplaires() <= 0) {
      System.out.println("Aucun exemplaire disponible pour ce livre.");
      return;
    }

    // Décrémenter stock
    livre.setNombreExemplaires(livre.getNombreExemplaires() - 1);
    livreDAO.updateLivre(livre);

    LocalDate date_emprunt = LocalDate.now();
    LocalDate date_retour_prevue = date_emprunt.plusWeeks(2); // 2 semaines

    Emprunt emprunt = new Emprunt(membre_id, livre_id, date_emprunt, date_retour_prevue);
    empruntDAO.enregistrerEmprunt(emprunt);
    System.out.println("Emprunt enregistré !");
  }

  static void retournerLivre() {
    System.out.print("ID Emprunt: ");
    int id_emprunt = scanner.nextInt();
    scanner.nextLine();

    // Récupérer l'emprunt en cours
    List<Emprunt> emprunts = empruntDAO.getAllEmprunts();
    Emprunt empruntARetourner = null;
    for (Emprunt e : emprunts) {
      if (e.getIdEmprunt() == id_emprunt && e.getDateRetourEffective() == null) {
        empruntARetourner = e;
        break;
      }
    }

    if (empruntARetourner == null) {
      System.out.println("Emprunt introuvable ou déjà retourné.");
      return;
    }

    LocalDate dateRetour = LocalDate.now();
    empruntDAO.retournerLivre(id_emprunt, dateRetour);
    System.out.println("Livre retourné !");

    // Mise à jour stock
    Livre livre = livreDAO.getLivreById(empruntARetourner.getLivreId());
    if (livre != null) {
      livre.setNombreExemplaires(livre.getNombreExemplaires() + 1);
      livreDAO.updateLivre(livre);
    }

    // Afficher pénalité si retard
    double penalty = empruntARetourner.calculerPenalite();
    if (penalty > 0) {
      System.out.println("Retard détecté. Pénalité: " + penalty + " F CFA");
    } else {
      System.out.println("Retour dans les délais. Pas de pénalité.");
    }
  }

  static void afficherTousLivres() {
    List<Livre> livres = livreDAO.getAllLivres();
    for (Livre l : livres) {
      l.afficherDetails();
      System.out.println("--------------");
    }
  }

  static void afficherTousEmprunts() {
    List<Emprunt> emprunts = empruntDAO.getAllEmprunts();
    for (Emprunt e : emprunts) {
      e.afficherDetails();
      System.out.println("--------------");
    }
  }
}