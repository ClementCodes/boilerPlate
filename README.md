# Projet Pokes

Pokes est une application web "full-stack" conçue comme une plateforme de prise de notes. Elle est entièrement conteneurisée avec Docker et intègre un pipeline CI/CD automatisé grâce à Jenkins, illustrant ainsi des pratiques DevOps modernes.

## Fonctionnalités Principales

*   **Authentification des utilisateurs** : Inscription et connexion sécurisées à l'aide de JSON Web Tokens (JWT).
*   **Gestion de notes (CRUD)** : Les utilisateurs authentifiés peuvent créer, lire, mettre à jour et supprimer leurs propres notes.
*   **Environnement conteneurisé** : Tous les services (backend, frontend, base de données, Jenkins) sont gérés par Docker Compose pour un déploiement et un développement simplifiés.
*   **Intégration et Déploiement Continus (CI/CD)** : Un pipeline Jenkins (`Jenkinsfile`) automatise les tests et la construction des applications backend et frontend.

## Stack Technique

| Domaine      | Technologies                                                              |
|--------------|---------------------------------------------------------------------------|
| **Backend**  | Java 17, Spring Boot, Spring Security (JWT), JPA/Hibernate, Maven           |
| **Frontend** | Angular, TypeScript, RxJS                                                 |
| **Base de données** | PostgreSQL                                                              |
| **DevOps**   | Docker, Docker Compose, Jenkins (Configuration-as-Code avec `casc.yaml`)    |

---

## Démarrage et Commandes Docker

Le projet est conçu pour être lancé avec une seule commande grâce à Docker Compose.

1.  **Prérequis** : Assurez-vous d'avoir [Docker Desktop](https://www.docker.com/products/docker-desktop/) installé et en cours d'exécution.

2.  **Lancer l'environnement complet :**
    Ouvrez un terminal à la racine du projet et exécutez la commande suivante. Elle construira les images, démarrera tous les conteneurs et activera le "hot-reloading" pour le développement.

    ```bash
    # Construit les images et démarre les conteneurs en avant-plan (affiche les logs)
    docker-compose up --build
    ```

    Pour lancer les conteneurs en arrière-plan (mode détaché) :
    ```bash
    # Construit les images et démarre les conteneurs en arrière-plan
    docker-compose up --build -d
    ```

3.  **Accéder aux services :**
    *   **Application (Frontend Angular)** : [http://localhost:4200](http://localhost:4200)
    *   **API (Backend Spring Boot)** : [http://localhost:8081](http://localhost:8081)
    *   **Jenkins (CI/CD)** : [http://localhost:8080](http://localhost:8080)
    *   **Base de données (PostgreSQL)** : Accessible sur le port `5432`.

4.  **Autres commandes utiles :**
    ```bash
    # Arrêter et supprimer les conteneurs, réseaux et volumes
    docker-compose down

    # Visualiser les logs de tous les services (si en mode détaché)
    docker-compose logs -f

    # Visualiser les logs d'un service spécifique (ex: backend)
    docker-compose logs -f backend
    ```

---

## Architecture Détaillée

### Authentification et Sécurité (JWT)

Le processus d'authentification est sécurisé de bout en bout :

1.  **Frontend (Login/Register)** : L'utilisateur saisit ses identifiants sur l'interface Angular.
2.  **Appel API** : Le service `AuthService` d'Angular envoie une requête POST vers les endpoints `/api/v1/auth/register` ou `/api/v1/auth/authenticate` du backend Spring Boot.
3.  **Backend (Génération du Token)** : Spring Security valide les informations. Si elles sont correctes, le `JwtService` génère un JSON Web Token (JWT) qui contient les informations de l'utilisateur (comme son email et ses rôles) et une signature de sécurité.
4.  **Stockage du Token** : Le token est renvoyé au client Angular, qui le stocke de manière sécurisée (par exemple, dans le `localStorage`).
5.  **Requêtes Authentifiées** : Pour chaque requête ultérieure vers une ressource protégée, l'intercepteur `JwtInterceptor` d'Angular attache automatiquement le token JWT dans l'en-tête `Authorization`.
6.  **Validation Côté Backend** : Le filtre `JwtAuthenticationFilter` de Spring Security intercepte chaque requête, valide la signature et la date d'expiration du token, puis établit le contexte de sécurité de l'utilisateur pour la durée de la requête.

### Routage (Frontend & Backend)

#### Routage Backend (API Endpoints)

Le routage de l'API est géré par les contrôleurs Spring Boot (`@RestController`). Les routes principales sont :
-   `/api/v1/auth/**` : Routes publiques pour l'inscription (`/register`) et la connexion (`/authenticate`).
-   `/api/v1/notes/**` : Routes protégées pour les opérations CRUD sur les notes. L'accès n'est autorisé que si une requête contient un token JWT valide.

#### Routage Frontend (Angular)

Le routage de l'application est défini dans `app.routes.ts`.
-   `/login` : Affiche le composant de connexion.
-   `/register` : Affiche le composant d'inscription.
-   `/notes` : Affiche la liste des notes de l'utilisateur. Cette route est protégée par le `AuthGuard`. Si un utilisateur non authentifié tente d'y accéder, il est automatiquement redirigé vers la page `/login`.

---

## Environnement de Développement

### DevOps avec Docker et Jenkins

-   **Docker Compose** (`docker-compose.yml`) orchestre tous les services, garantissant un environnement de développement cohérent et reproductible. Le montage de volumes avec **hot-reloading** permet de voir les changements de code en temps réel sans reconstruire les images.
-   **Jenkins** (`Jenkinsfile`) automatise le pipeline CI/CD, incluant les étapes de test et de build pour le backend et le frontend. Sa configuration est entièrement versionnée grâce à `jenkins/casc.yaml` (Configuration-as-Code).

### Développement Local (Hors Docker)

Si vous préférez lancer les applications localement :

**Backend (`backSable`)**
```bash
cd backSable
# Lancer l'application (nécessite une base de données PostgreSQL accessible)
./mvnw spring-boot:run
```

**Frontend (`FrontSable`)**
```bash
cd FrontSable
npm install # Une seule fois
npm start
```

## Structure du Projet

```
.
├── backSable/           # Code source du backend (Spring Boot)
├── FrontSable/          # Code source du frontend (Angular)
├── jenkins/             # Configuration Jenkins (Dockerfile, casc.yaml)
├── docs/                # Documentation additionnelle du projet
├── docker-compose.yml   # Fichier d'orchestration des conteneurs
├── Jenkinsfile          # Définition du pipeline CI/CD
└── README.md            # Ce fichier
```
