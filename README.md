

Voici une version complète et mise à jour de votre `README.md`, intégrant toutes les améliorations que nous avons apportées (noms génériques, commandes Docker, gestion de la configuration, etc.). Vous pouvez copier-coller ce contenu directement dans votre fichier `README.md` à la racine du projet.

-----

# Boilerplate Full-Stack Professionnel (Java/Angular)

Ce projet est un boilerplate "full-stack" conçu pour servir de base de démarrage robuste pour des applications web modernes. Il intègre un backend **Java/Spring Boot** suivant une architecture hexagonale, un frontend **Angular**, et un environnement de développement et CI/CD entièrement conteneurisé avec **Docker** et **Jenkins**.

## Fonctionnalités Principales

  * **Stack Moderne** : Java 17, Spring Boot 3, Angular 17+, PostgreSQL.
  * **Architecture Robuste** : Backend en architecture hexagonale (Ports & Adapters) pour une testabilité et une maintenabilité maximales.
  * **Authentification Sécurisée** : Inscription et connexion basées sur JSON Web Tokens (JWT).
  * **Gestion de Base de Données** : Migrations de schéma versionnées et automatiques avec **Flyway**.
  * **Environnement Conteneurisé** : Tous les services (backend, frontend, BDD, Jenkins) sont gérés par Docker Compose pour un déploiement et un développement reproductibles.
  * **CI/CD Intégré** : Un pipeline Jenkins (`Jenkinsfile`) automatise les tests et le déploiement des applications.

## Stack Technique

| Domaine | Technologies |
|---|---|
| **Backend** | Java 17, Spring Boot 3, Spring Security (JWT), JPA/Hibernate, Maven, Flyway |
| **Frontend** | Angular 17+, TypeScript, RxJS |
| **Base de données** | PostgreSQL |
| **DevOps** | Docker, Docker Compose, Jenkins (Configuration-as-Code avec `casc.yaml`) |

-----

## Démarrage Rapide

Ce projet est conçu pour être lancé avec une seule commande.

### 1\. Prérequis

  * [Docker Desktop](https://www.docker.com/products/docker-desktop/) installé et en cours d'exécution.
  * Avoir cloné ce dépôt sur votre machine.

### 2\. Configuration Initiale

Avant le premier lancement, vous devez configurer votre environnement local.

1.  **Créez le fichier de configuration** : À la racine du projet, faites une copie du fichier `.env.example` (à créer si non existant) et renommez-la en `.env`.

2.  **Personnalisez votre environnement** : Ouvrez le fichier `.env` et ajustez les ports si nécessaire. C'est particulièrement utile si vous travaillez sur plusieurs projets en parallèle pour éviter les conflits.

    ```env
    # .env - Fichier de configuration local

    # Ports exposés sur votre machine. Modifiez-les si besoin.
    BACKEND_PORT_HOST=8081
    FRONTEND_PORT_HOST=4200
    DB_PORT_HOST=5433

    # ... autres variables (secrets Jenkins, etc.)
    ```

### 3\. Lancement de l'Environnement

Ouvrez un terminal à la racine du projet et exécutez la commande suivante. Elle construira les images, démarrera tous les conteneurs et activera le "hot-reloading" pour le développement.

Absolument. C'est une excellente idée de centraliser les commandes "officielles" dans le `README.md`. Cela rend le projet beaucoup plus facile à utiliser pour vous et pour toute autre personne.

Voici une version mise à jour de la section "Démarrage et Commandes Docker" de votre `README.md`. Vous pouvez remplacer l'ancienne section par celle-ci, ou l'intégrer comme vous le préférez.

-----

## Démarrage et Commandes Docker

Ce projet est conçu pour être entièrement géré avec Docker Compose. Assurez-vous d'avoir configuré votre fichier `.env` comme expliqué ci-dessus avant de lancer ces commandes.

### Commandes Principales

  * **Lancer l'environnement complet (en arrière-plan) :**
    *C'est la commande à utiliser 99% du temps pour démarrer votre projet.*

    ```bash
    docker-compose --env-file .env up --build -d
    ```

      * `--build` : Reconstruit les images si les `Dockerfile` ont changé.
      * `-d` : Mode "détaché", lance les conteneurs en arrière-plan.

  * **Arrêter les conteneurs :**
    *Arrête les services mais conserve les données de la base de données.*

    ```bash
    docker-compose --env-file .env down
    ```

### Commandes de Nettoyage

  * **Arrêter et supprimer TOUT (données incluses) :**
    *🚨 **Attention** : Cette commande supprime les conteneurs, les réseaux ET les volumes de données (votre base de données sera réinitialisée).*

    ```bash
    docker-compose --env-file .env down -v
    ```

  * **Faire le grand ménage Docker (libérer de l'espace disque) :**
    *Supprime toutes les images, réseaux et volumes non utilisés sur votre machine (pas seulement pour ce projet).*

    ```bash
    docker system prune -a --volumes
    ```

### Commandes de Débogage

  * **Voir les logs de tous les services en temps réel :**
    *Indispensable pour voir ce qui se passe et déboguer.*

    ```bash
    docker-compose --env-file .env logs -f
    ```

  * **Voir les logs d'un seul service (ex: le backend) :**

    ```bash
    docker-compose --env-file .env logs -f backend
    ```

  * **Lister les conteneurs en cours d'exécution :**
    *Permet de vérifier rapidement le statut de vos services.*

    ```bash
    docker-compose --env-file .env ps
    ```

  * **Redémarrer un seul service (ex: le backend après une modification) :**

    ```bash
    docker-compose --env-file .env restart backend
    ```


Pour afficher les logs de tous les services en temps réel :

```bash
docker-compose --env-file .env logs -f
```

### 4\. Accéder aux Services

Une fois les conteneurs démarrés, les services sont accessibles :

  * **Application Frontend (Angular)** : [http://localhost:4200](https://www.google.com/search?q=http://localhost:4200)
  * **API Backend (Spring Boot)** : [http://localhost:8081](https://www.google.com/search?q=http://localhost:8081)
  * **Jenkins (CI/CD)** : [http://localhost:8080](https://www.google.com/search?q=http://localhost:8080)
  * **Base de données (PostgreSQL)** : Accessible sur le port `5433` de votre machine.

-----

## Commandes Docker Utiles

  * **Tout arrêter et nettoyer (y compris la base de données) :**
    *Cette commande est destructive pour les données de la BDD.*

    ```bash
    docker-compose --env-file .env down -v
    ```

  * **Arrêter les conteneurs sans supprimer les données :**

    ```bash
    docker-compose --env-file .env down
    ```

  * **Voir les logs d'un service spécifique (ex: backend) :**

    ```bash
    docker-compose --env-file .env logs -f backend
    ```

## Dépannage (Troubleshooting)

### Avertissements sur les variables d'environnement manquantes

Si vous exécutez `docker-compose` et que vous voyez des avertissements comme `The "GITLAB_USERNAME" variable is not set`, cela signifie que le fichier `.env` n'a pas été chargé.

**Solution :** Utilisez toujours l'option `--env-file .env` pour indiquer explicitement à Docker Compose où trouver votre configuration, comme montré dans les commandes ci-dessus.

-----

## Démarrer un Nouveau Projet à partir de ce Boilerplate

1.  **Copiez les fichiers** : Copiez l'intégralité de ce projet dans un nouveau dossier.
2.  **Nettoyez l'historique Git** : Supprimez le dossier `.git` et initialisez un nouveau dépôt : `git init`.
3.  **Personnalisez le fichier `.env`** : Modifiez les ports (`BACKEND_PORT_HOST`, etc.) pour éviter les conflits avec d'autres projets.
4.  **Renommez le projet** :
      * Dans `backend/pom.xml`, changez le `groupId` et `artifactId`.
      * Refactorez les packages Java pour correspondre au nouveau `groupId`.
      * Dans `frontend/package.json`, changez le champ `name`.
5.  **Lancez votre nouvel environnement** : `docker-compose --env-file .env up --build -d`.

-----

## Structure du Projet

```
.
├── .env                 # Fichier de configuration local (à créer)
├── docker-compose.yml   # Orchestration des services Docker
├── Jenkinsfile          # Pipeline de CI/CD
├── README.md            # Ce fichier
├── backend/             # Application Backend (Spring Boot)
│   ├── Dockerfile         # Dockerfile de production (multi-stage)
│   ├── Dockerfile.dev     # Dockerfile pour le développement
│   ├── pom.xml
│   └── src/
│       └── main/
│           ├── java/...   # Code source Java
│           └── resources/
│               ├── application.yml
│               ├── application-dev.yml
│               └── db/migration/  # Scripts de migration Flyway
│
├── frontend/            # Application Frontend (Angular)
│   ├── Dockerfile         # Dockerfile de production (multi-stage)
│   └── ...
│
└── jenkins/             # Configuration de Jenkins (Configuration-as-Code)
    ├── Dockerfile
    ├── casc.yaml
    └── plugins.txt
```