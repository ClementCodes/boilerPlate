# Projet Pokes

Ce projet est une application web "full-stack" conteneurisée avec Docker et configurée pour l'intégration continue avec Jenkins.

## Technologies

### Backend

*   Java 17
*   Spring Boot 3.5.3
*   Maven
*   PostgreSQL
*   JWT pour l'authentification

### Frontend

*   Angular 20
*   Node.js
*   TypeScript

### DevOps

*   Docker
*   Jenkins

## Prérequis

*   Docker Desktop
*   Node.js (pour les commandes `npm`)

## Démarrage

1.  **Démarrez tous les services (Backend, Frontend, PostgreSQL, Jenkins) :**

    ```bash
    docker-compose up --build
    ```

2.  **Accès aux services :**
    *   **Frontend (Angular)** : [http://localhost:4200](http://localhost:4200)
    *   **Backend (Spring Boot)** : [http://localhost:8081](http://localhost:8081)
    *   **Jenkins** : [http://localhost:8080](http://localhost:8080)

## Développement

### Backend (`backSable`)

*   **Exécuter les tests :**
    ```bash
    cd backSable
    ./mvnw test
    ```

*   **Construire le projet :**
    ```bash
    cd backSable
    ./mvnw clean install
    ```

### Frontend (`FrontSable`)

*   **Installer les dépendances :**
    ```bash
    cd FrontSable
    npm install
    ```

*   **Lancer le serveur de développement :**
    ```bash
    cd FrontSable
    npm start
    ```

*   **Exécuter les tests :**
    ```bash
    cd FrontSable
    npm test
    ```

*   **Construire le projet :**
    ```bash
    cd FrontSable
    npm run build
    ```

## Structure du projet

```
.
├── backSable/           # Code source du backend (Spring Boot)
├── FrontSable/          # Code source du frontend (Angular)
├── jenkins/             # Configuration de Jenkins
├── docker-compose.yml   # Configuration des services Docker
├── Jenkinsfile          # Pipeline Jenkins
└── README.md            # Ce fichier
```
