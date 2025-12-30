# TP-JAVAFX – Gestion des Salaires (OCP)

Ce projet est une application **JavaFX** permettant la gestion des employés (Vendeur, Producteur, Manutentionnaire) avec calcul automatique des salaires et stockage des données dans une base **MySQL**.

---

## 🛠️ Technologies utilisées

- Java (JDK 17 ou supérieur recommandé)
- JavaFX
- MySQL
- JDBC (MySQL Connector)
- VS Code

---

## 📁 Structure du projet

TP-JAVAFX/
│
├── lib/ # Librairies externes (mysql-connector)
│ └── mysql-connector-j-9.5.0.jar
│
├── src/
│ └── 
│ ├── application/ # Classe Main (lancement JavaFX)
│ ├── connection/ # Connexion à la base de données
│ ├── controller/ # MainController (logique JavaFX)
│ ├── implimentation/ # Accès base de données (JDBC)
│ ├── model/ # Classes métier (Employe, Vendeur, etc.)
│ └── view/ # Interface graphique (FXML)
│
└── README.md


---

## 🧰 Prérequis

Avant de lancer le projet, assurez-vous d’avoir :

- Java JDK installé (`java --version`)
- MySQL installé et en cours d’exécution
- VS Code installé
- Les extensions VS Code :
  - **Extension Pack for Java**
  - **JavaFX Support** (optionnel mais recommandé)

---

## 🗄️ Configuration de la base de données

1. Ouvrir **phpMyAdmin** ou MySQL
2. Créer une base de données :

```sql
CREATE DATABASE gestion_ocp;

    Créer la table employe :

CREATE TABLE employe (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    date_entree VARCHAR(50) NOT NULL,
    type_employe VARCHAR(50) NOT NULL,
    valeur DOUBLE NOT NULL,
    salaire DOUBLE NOT NULL,
    a_risque TINYINT(1) DEFAULT 0
);

    Vérifier la configuration JDBC dans :

src/connection/DBConnection.java

jdbc:mysql://localhost:3306/gestion_ocp
user: root
password: ""

📦 Ajouter le driver MySQL dans VS Code

    Ouvrir le projet dans VS Code

    Vérifier que le fichier suivant existe :

lib/mysql-connector-j-9.5.0.jar

    Si nécessaire :

        Clic droit sur le projet

        Add to Java Project Classpath

▶️ Lancer le projet

    Ouvrir le fichier :

src/application/Main.java

    Cliquer sur Run ▶️
    ou exécuter via le terminal :

javac Main.java
java Main

L’interface Gestion des Salaires - OCP s’ouvrira automatiquement.
🖥️ Fonctionnalités de l’application

    ➕ Ajouter un employé

    ✏️ Modifier un employé

    ❌ Supprimer un employé

    📋 Afficher tous les employés

    📊 Calcul du salaire moyen

    🔄 Synchronisation avec la base MySQL

⚠️ Remarques importantes

    Les données sont enregistrées directement dans la base de données.

    La TableView est automatiquement mise à jour après chaque opération.

    Le champ ID est généré automatiquement par MySQL.

👨‍💻 Auteur

    Nom : zakaria khattar

    Projet : TP JavaFX – Programmation Orientée Objet
# TP-JAVAFx
