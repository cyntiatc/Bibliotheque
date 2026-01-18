# Gestion d'une Bibliothèque - Projet Java + PostgreSQL

## Description
Ce projet consiste à développer une application Java pour gérer une bibliothèque. L'application permet de gérer les livres, les membres, les emprunts, les retours, et les pénalités de retard. La base de données utilisée est PostgreSQL.

---

## Fonctionnalités principales

- Ajouter, modifier, supprimer des livres
- Rechercher des livres par titre, auteur, catégorie
- Inscrire, supprimer des membres
- Enregistrer, gérer les emprunts et retours
- Calculer et appliquer des pénalités en cas de retard

---

## Technologies utilisées

- Java 17 (ou version récente)
- PostgreSQL 13+
- JDBC Driver PostgreSQL
- Outils UML pour la conception

---

## Structure du projet
src/
│
├── model/           # Classes de modèles (Livre, Membre, Emprunt)
├── dao/             # Classes d'accès aux données (LivreDAO, MembreDAO, EmpruntDAO)
├── util/            # Classe de gestion de la connexion à la DB
├── Main.java        # Classe principale avec menu interactif
├── Resources/ #Diagramme UML des classes   et # lien du repository Github
└── README.md
---

## Prérequis

- Installer PostgreSQL et créer la base bibliotheque avec les tables nécessaires.
- Ajouter le driver JDBC PostgreSQL à votre projet.

---

## Mise en place

1. Clonez ce dépôt.
2. Configurez la classe DBConnection.java avec vos identifiants PostgreSQL.

Compilez et exécutez le projet.
Utilisation
Lancez Main.java, et utilisez le menu interactif pour gérer la bibliothèque.

Contribution
Ce projet est une version de base, vous pouvez l'améliorer en ajoutant des fonctionnalités (ex: gestion des pénalités automatiques, interface graphique, etc.).

Licence
Ce projet est à usage éducatif.

Remarques
Pour toute modification, utilisez GitHub pour versionner votre code.
Le diagramme UML est disponible dans le fichier classes_UML.png.


3. Créez la base et les tables :

```sql
CREATE DATABASE bibliotheque;

-- Tables
CREATE TABLE livres (
  id SERIAL PRIMARY KEY,
  titre VARCHAR(255),
  auteur VARCHAR(255),
  categorie VARCHAR(100),
  nombre_exemplaires INT
);

CREATE TABLE membres (
  id SERIAL PRIMARY KEY,
  nom VARCHAR(100),
  prenom VARCHAR(100),
  email VARCHAR(100),
  adhesion_date DATE
);

CREATE TABLE emprunts (
  id_emprunt SERIAL PRIMARY KEY,
  membre_id INT REFERENCES membres(id),
  livre_id INT REFERENCES livres(id),
  date_emprunt DATE,
  date_retour_prevue DATE,
  date_retour_effective DATE
);


