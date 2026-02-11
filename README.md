# Application SpringBoot — Gestion des Réparations

Application web de **gestion des réparations d’appareils informatiques** (TechRepair). Elle permet aux propriétaires d’atelier de gérer des réparateurs, des clients, des appareils et des réparations, avec suivi d’état et suivi des recettes.

---

## Technologies

| Technologie | Rôle |
|-------------|------|
| **Java 17** | Langage |
| **Spring Boot 3.5** | Framework applicatif |
| **Spring Data JPA** | Persistance et accès base de données |
| **Thymeleaf** | Templates HTML côté serveur |
| **MySQL** | Base de données |
| **Lombok** | Réduction du code boilerplate |
| **Maven** | Gestion des dépendances et du build |

---

## Prérequis

- **JDK 17** ou plus
- **Maven 3.6+**
- **MySQL** (ex. 8.x) installé et en cours d’exécution

---

## Installation et exécution

### 1. Cloner ou récupérer le projet


### 2. Base de données MySQL

- Démarrer MySQL.
- Créer une base (optionnel) : l’application peut la créer automatiquement si `createDatabaseIfNotExist=true` est activé dans la configuration.

Par défaut, la configuration attend :

- **URL** : `jdbc:mysql://127.0.0.1:3306/gestionreparation`
- **Utilisateur** : `root`
- **Mot de passe** : vide

Modifier si besoin dans `src/main/resources/application.properties` :

```properties
spring.datasource.url=jdbc:mysql://127.0.0.1:3306/gestionreparation?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=VOTRE_MOT_DE_PASSE
```

### 3. Lancer l’application

**Avec Maven :**

```bash
./mvnw spring-boot:run
```

Sous Windows :

```bash
mvnw.cmd spring-boot:run
```

**Ou après build :**

```bash
./mvnw clean package
java -jar target/projet_jee_4iir4-0.0.1-SNAPSHOT.jar
```

### 4. Accès à l’application

- **URL** : [http://localhost:8081](http://localhost:8081)  
  (port configurable dans `application.properties` via `server.port`)

---



### Aperçu

**Page d’accueil**

![Page d’accueil](screenshots/01-accueil.png)

**Connexion Propriétaire**

![Connexion Propriétaire](screenshots/03-login-proprietaire.png)

**Dashboard Propriétaire**

![Dashboard Propriétaire](screenshots/04-dashboard-proprietaire.png)

**Suivi d’état**

![Suivi d’état](screenshots/07-suivi-etat.png)

---

## Structure du projet

```
src/main/java/gestionReparation/
├── ProjetJee4iir4Application.java    # Point d’entrée Spring Boot
├── dao/
│   ├── entities/                      # Entités JPA
│   │   ├── Personne.java              # Classe de base (Propriétaire / Réparateur)
│   │   ├── Proprietaire.java
│   │   ├── Reparateur.java
│   │   ├── Client.java
│   │   ├── Appareil.java
│   │   ├── Reparation.java
│   │   └── Emprunt.java
│   └── repositories/                  # Spring Data JPA repositories
├── metier/                            # Couche métier (services)
│   ├── GestionProprietaire.java
│   ├── GestionReparateur.java
│   ├── GestionClient.java
│   ├── GestionAppareil.java
│   ├── GestionReparation.java
│   └── GestionPersonne.java
└── presentation/                      # Contrôleurs web
    ├── HomePageController.java
    ├── ProprietaireController.java
    ├── ReparateurController.java
    └── ClientController.java
```

---

## Modèle de domaine (résumé)

- **Personne** : base pour Propriétaire et Réparateur (héritage JPA `JOINED`).
- **Propriétaire** : gère l’atelier, les réparateurs et les réparations.
- **Réparateur** : lié à un propriétaire, effectue des réparations.
- **Client** : détient des appareils.
- **Appareil** : type, marque, modèle, IMEI, état, code de suivi.
- **Réparation** : date, coût, avance, lien appareil / réparateur ou propriétaire.

---

## Fonctionnalités principales

### Accueil

- Page d’accueil avec liens vers connexion **Propriétaire** et **Réparateur**.

### Espace Propriétaire (`/Proprietaire`)

- **Inscription** : `/Proprietaire/register`
- **Connexion** : `/Proprietaire/login`
- **Tableau de bord** : `/Proprietaire/dashboard`
  - Liste des réparateurs associés
  - Liste des réparations (propres et des réparateurs)
  - Ajout de réparateur
  - Ajout de réparation (client + appareil + réparation)
- **Réparateurs** : édition, modification, suppression
- **Réparations** : édition, modification, mise à jour de l’état de l’appareil
- **Recettes** : filtre par année / mois / jour et calcul du total
- **Compte** : suppression du compte propriétaire

### Espace Réparateur

- Connexion et page dédiée (voir `ReparateurController` et templates `login_Reparateur.html`, `reparateur_page.html`).

### Suivi

- Suivi d’état des réparations (template `Suivi_etat.html`).
- Code de suivi généré pour chaque appareil en réparation.

---

## Configuration (`application.properties`)

| Propriété | Description | Valeur par défaut |
|-----------|-------------|-------------------|
| `server.port` | Port HTTP | `8081` |
| `spring.datasource.url` | URL JDBC MySQL | `jdbc:mysql://127.0.0.1:3306/gestionreparation?createDatabaseIfNotExist=true` |
| `spring.jpa.hibernate.ddl-auto` | Création/mise à jour du schéma | `update` |
| `spring.jpa.show-sql` | Affichage des requêtes SQL | `true` |
| `server.servlet.session.timeout` | Durée de session | `30m` |

---

## Tests

Lancer les tests avec Maven :

```bash
./mvnw test
```

---

## Licence

Créer par Mohamed Amine Rezoum.
