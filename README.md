# Projet Pokes


Spring (Java)
Injection de dépendances : Privilégiez l’injection par constructeur plutôt que par champs ou setters. Cela améliore la testabilité et l’immuabilité du code.

Annotations adaptées : Utilisez @Service, @Repository, @Component pour clarifier le rôle de chaque classe et favoriser une architecture claire.

Configuration claire : Séparez la configuration (ex : fichiers properties, YAML) de la logique métier.

SOLID & Clean Code : Respectez les principes SOLID et écrivez un code lisible, bien indenté, et documenté pour la maintenance et les évolutions.

Tests unitaires : Couvrez la logique métier à l’aide de tests unitaires (JUnit 5, Mockito…), et favorisez les tests d’intégration pour les composants critiques.

Gestion du cycle de vie : Gérez correctement le cycle de vie des beans avec les annotations appropriées et tenez compte des scopes (singleton, prototype, etc.).

Java (général)
Conventions : Suivez strictement les conventions de nommage Java (camelCase, PascalCase, etc.), clarifiez vos intentions dans le code.

Profilage & performance : Optimisez en profilant le code (outils comme VisualVM), choisissez les bonnes structures de données, évitez la création excessive d’objets.

Documentation : Utilisez JavaDoc pour documenter méthodes, classes, paramètres et exceptions.

Automatisation : Automatisez les builds et pipelines (Maven, Gradle, CI/CD).

Angular 20
Respect des guides de style : Suivez le guide de style officiel Angular pour la structure des fichiers, le nommage des composants, modules, services, etc.

Réactivité moderne : Utilisez les nouvelles fonctionnalités comme les signals, l’hydratation incrémentale, le rendu zoneless pour de meilleures performances et une expérience utilisateur optimisée.

Types robustes : Typage strict, vérification statique et diagnostics avancés, pour prévenir les erreurs courantes.

Utilisation efficace des templates : Profitez des expressions de template modernes et des diagnostics dans vos templates pour éviter les bugs et améliorer la maintenabilité.

Tests et outillage : Tirez parti d’outils comme Angular DevTools et rédigez des tests unitaires pour chaque composant/service.

SQL
Lisibilité : Majusculez les mots-clés SQL, soignez l’indentation et structurez vos requêtes pour qu’elles soient lisibles et faciles à maintenir.

Sécurité : Utilisez les requêtes préparées pour éviter les injections SQL et contrôlez les droits d’accès aux données.

Efficacité : Préférez les jointures appropriées plutôt que des sous-requêtes inutilement complexes. Optimisez l’ordre des clauses (SELECT, FROM, WHERE, GROUP BY, ORDER BY).

Documentation et conventions : Ajoutez des commentaires sur les requêtes complexes et adoptez des conventions de nommage cohérentes pour tables et colonnes.

Formations et veille : Actualisez régulièrement vos connaissances car les SGBD et les standards évoluent rapidement.

TypeScript
Mode strict : Activez le mode strict dans tsconfig.json pour un typage fort et préventif.

Types explicites : Préférez les types explicites aux inférences, notamment sur les entrées/sorties de fonctions et les variables critiques.

Utilisation des interfaces & types : Privilégiez interfaces, types, énumérations pour structurer vos modèles de données et éviter d’utiliser le type any.

Modularité : Organisez le code en modules bien identifiés pour favoriser la réutilisabilité et la lisibilité.

Tests et documentation : Rédigez des tests unitaires (ex : Jest), documentez le code et exploitez les outils TypeScript pour la génération de documentation.

Veille technique : Typescript et l’écosystème évoluent très vite, suivez les nouveautés régulièrement.

Ce projet est une application web "full-stack" conteneurisée avec Docker et configurée pour l'intégration continue avec Jenkins.

## Architecture et Scénario de Déploiement

### 1. Composants de l'Architecture

L'application est divisée en plusieurs services conteneurisés qui fonctionnent ensemble :

*   **Frontend (`FrontSable`)** :
    *   **Technologie** : Angular.
    *   **Rôle** : Interface utilisateur web (UI) pour les utilisateurs finaux.
    *   **Conteneur** : `pokes-frontend-1`. Il est servi par un serveur de développement Nginx.

*   **Backend (`backSable`)** :
    *   **Technologie** : Java Spring Boot.
    *   **Rôle** : Fournit une API RESTful pour la logique métier et la communication avec la base de données.
    *   **Conteneur** : `pokes-backend-1`.

*   **Base de Données (`db`)** :
    *   **Technologie** : PostgreSQL.
    *   **Rôle** : Stockage persistant des données de l'application.
    *   **Conteneur** : `pokes-db-1`.

*   **Intégration Continue (`jenkins`)** :
    *   **Technologie** : Jenkins.
    *   **Rôle** : Automatise le processus de build, de test et de déploiement de l'application.
    *   **Conteneur** : `pokes-jenkins-1`.

### 2. Scénario de Déploiement et d'Interaction

Le diagramme ci-dessous illustre comment les différents composants interagissent dans un environnement de développement et de CI/CD :

```mermaid
graph TD
    subgraph "Machine Hôte (Développeur)"
        A[Développeur] --> B{Code Source}
        B --> C{Git}
        C --> D[Jenkins]
    end

    subgraph "Docker"
        subgraph "Réseau Docker"
            E[Frontend: Angular] -- Requêtes HTTP --> F[Backend: Spring Boot]
            F -- Accès Données --> G[DB: PostgreSQL]
        end
    end

    D -- Déclenche Build --> H{Pipeline Jenkins}
    subgraph "Processus CI/CD dans Jenkins"
        H -- 1. Build Backend --> I[Maven Build]
        I -- 2. Build Frontend --> J[npm Build]
        J -- 3. Crée Image Docker --> K[Docker Build]
        K -- 4. Déploie Conteneur --> L[Déploiement Docker]
    end

    L --> E
    L --> F

    A -- Accède à --> E
```

**Flux de travail typique** :

1.  **Développement Local** : Le développeur modifie le code source du `Frontend` ou du `Backend` sur sa machine.
2.  **Contrôle de Version** : Les modifications sont commitées et poussées sur un dépôt Git (par exemple, GitHub, GitLab).
3.  **Déclenchement du Pipeline** : Jenkins détecte les nouvelles modifications dans le dépôt Git et déclenche automatiquement un pipeline de build.
4.  **Build du Backend** : Jenkins utilise Maven pour compiler le code Java, exécuter les tests et packager l'application Spring Boot dans un fichier `.jar`.
5.  **Build du Frontend** : Jenkins utilise Node.js/npm pour compiler l'application Angular.
6.  **Création des Images Docker** : Le pipeline Jenkins construit de nouvelles images Docker pour le frontend et le backend, en intégrant les artefacts de build (le `.jar` et les fichiers statiques d'Angular).
7.  **Déploiement** : Jenkins déploie les nouvelles images en tant que conteneurs dans l'environnement Docker, remplaçant les anciennes versions.
8.  **Accès Utilisateur** : L'utilisateur accède à l'application mise à jour via le service frontend.

## Structure des Dossiers du Projet

Voici une vue détaillée de l'arborescence du projet :

```
C:.
│   docker-compose.yml
│   Jenkinsfile
│   package.json
│   README.md
│
├───.vscode
│       settings.json
│
├───backSable
│   │   .gitattributes
│   │   .gitignore
│   │   .trigger
│   │   Dockerfile
│   │   Dockerfile.dev
│   │   Jenkinsfile
│   │   mvnw
│   │   mvnw.cmd
│   │   pom.xml
│   │   README.md
│   │
│   ├───.mvn
│   │   └───wrapper
│   │           maven-wrapper.properties
│   │
│   ├───.vscode
│   │       launch.json
│   │       settings.json
│   │
│   └───src
│       ├───main
│       │   ├───java
│       │   │   └───com
│       │   │       └───sable
│       │   │           └───sable
│       │   │                   SableApplication.java
│       │   │                   WelcomeController.java
│       │   │
│       │   └───resources
│       │           application.properties
│       │
│       └───test
│           └───java
│               └───com
│                   └───sable
│                       └───sable
│                               SableApplicationTests.java
│
├───FrontSable
│   │   .editorconfig
│   │   .gitignore
│   │   angular.json
│   │   Dockerfile
│   │   package-lock.json
│   │   package.json
│   │   README.md
│   │   tsconfig.app.json
│   │   tsconfig.json
│   │   tsconfig.spec.json
│   │
│   ├───.vscode
│   │       extensions.json
│   │       launch.json
│   │       tasks.json
│   │
│   ├───public
│   │       favicon.ico
│   │
│   └───src
│       │   index.html
│       │   main.ts
│       │   styles.scss
│       │
│       └───app
│           │   app.config.ts
│           │   app.html
│           │   app.routes.ts
│           │   app.scss
│           │   app.spec.ts
│           │   app.ts
│           │   welcome.service.ts
│           │
│           ├───features
│           └───shared
├───jenkins
│       casc.yaml
│       Dockerfile
│       plugins.txt
│
└───Lire
        gemini.md
        log.txt
```

## Prérequis

*   **Docker Desktop** : Assurez-vous qu'il est installé et en cours d'exécution.
*   **VS Code** : Avec l'extension "Extension Pack for Java" pour le développement backend.

## Démarrage des Services

Toutes les commandes doivent être exécutées depuis la **racine du projet** (`C:\Users\mrdom\Documents\WorkSpaces\pokes`).

### Démarrer tous les services (Backend, Frontend, PostgreSQL, Jenkins)

```bash
docker-compose up --build
```
*   `--build` : Reconstruit les images Docker si des modifications ont été apportées aux `Dockerfile` ou au code source.

### Démarrer les services individuellement

Vous pouvez démarrer les services séparément, idéal pour le développement où vous voulez voir les logs de chaque partie dans des terminaux distincts.

1.  **Démarrer le Backend (et PostgreSQL)** :
    Ouvrez un terminal VS Code et exécutez :
    ```bash
    docker-compose up --build backend
    ```
    *   PostgreSQL (`db`) démarrera automatiquement car le backend en dépend.

2.  **Démarrer le Frontend** :
    Ouvrez un **nouveau** terminal VS Code et exécutez :
    ```bash
docker-compose up --build frontend
    ```

3.  **Démarrer Jenkins** :
    Ouvrez un **nouveau** terminal VS Code et exécuteutez :
    ```bash
docker-compose up --build jenkins
    ```

### Arrêter les services

*   Pour arrêter tous les services :
    ```bash
docker-compose down
    ```
*   Pour arrêter un service spécifique (ex: `backend`) :
    ```bash
docker-compose stop backend
    ```

## Accès aux Services

Une fois les services démarrés, vous pouvez y accéder via votre navigateur ou des outils clients :

*   **Frontend (Angular)** : [http://localhost:4200](http://localhost:4200)
*   **Backend (Spring Boot)** : [http://localhost:8081](http://localhost:8081)
*   **Jenkins** : [http://localhost:8080](http://localhost:8080)
    *   Le mot de passe initial de Jenkins se trouve dans les logs du conteneur Jenkins lors de son premier démarrage, ou dans `/var/jenkins_home/secrets/initialAdminPassword` à l'intérieur du conteneur.

### Connexion à la Base de Données (PostgreSQL)

Vous pouvez vous connecter à la base de données `pokes-db` (PostgreSQL) via un outil comme DBeaver avec les informations suivantes :

*   **Hôte (Host)** : `localhost`
*   **Port** : `5432`
*   **Base de données (Database)** : `sable`
*   **Utilisateur (Username)** : `sable`
*   **Mot de passe (Password)** : `sable`

## Débogage du Backend (Java) avec VS Code

Le débogage à distance est configuré pour le service `backend`.

1.  **Vérifier `docker-compose.yml`** :
    Assurez-vous que la section `backend` de votre `docker-compose.yml` contient bien les lignes suivantes pour exposer le port 5005 et activer le débogage JVM :
    ```yaml
        ports:
          - "8081:8080"
          - "5005:5005" # Port pour le débogage
        environment:
          - SPRING_DATASOURCE_URL=jdbc:postgresql://db:5432/sable
          - SPRING_DATASOURCE_USERNAME=sable
          - SPRING_DATASOURCE_PASSWORD=sable
          - JAVA_TOOL_OPTIONS=-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005 # Activer le débogage
    ```
    Si vous avez modifié le `docker-compose.yml`, n'oubliez pas de reconstruire et relancer le backend : `docker-compose up -d --build backend`.

2.  **Configuration VS Code (`.vscode/launch.json`)** :
    Dans le dossier `backSable`, assurez-vous d'avoir un fichier `.vscode/launch.json` avec la configuration suivante :
    ```json
    {
        "version": "0.2.0",
        "configurations": [
            {
                "type": "java",
                "name": "Debug (Attach) - Remote",
                "request": "attach",
                "hostName": "localhost",
                "port": 5005,
                "projectName": "sable" // Nom de votre projet Maven
            }
        ]
    }
    ```

3.  **Lancer le débogage** :
    *   Assurez-vous que le conteneur `pokes-backend` est en cours d'exécution.
    *   Dans VS Code, ouvrez un fichier Java dans `backSable`.
    *   Placez un point d'arrêt.
    *   Allez dans l'onglet "Run and Debug", sélectionnez "Debug (Attach) - Remote" et cliquez sur le bouton vert "Start Debugging".

## Développement Local (Hot-Reloading du Backend sur Windows)

Le "hot-reloading" automatique du backend Spring Boot via `spring-boot-devtools` peut rencontrer des problèmes de détection de changements de fichiers lorsque le projet est monté via des volumes Docker sur Windows (en raison de la propagation des événements du système de fichiers).

Pour contourner ce problème et obtenir un rechargement automatique fiable, nous utilisons `nodemon` sur la machine hôte.

### Configuration du Hot-Reloading (Backend)

1.  **Installer `nodemon` globalement** (si ce n'est pas déjà fait) :
    ```bash
    npm install -g nodemon
    ```

2.  **Lancer le script de surveillance du backend** :
    Assurez-vous que votre backend est démarré (`docker-compose up backend`).
    Ouvrez un **nouveau terminal** à la racine du projet (`C:\Users\mrdom\Documents\WorkSpaces\pokes`) et exécutez :
    ```bash
    npm run watch:backend
    ```
    Ce script (`nodemon --watch backSable/src --ext java --exec "docker-compose restart backend"`) surveillera les modifications dans `backSable/src` et redémarrera automatiquement le conteneur `backend` via Docker Compose.

### Note sur les environnements

Ce problème de détection de changements est spécifique à Windows. Sur les systèmes basés sur Linux (comme Ubuntu), la détection automatique des changements par `spring-boot-devtools` via les volumes Docker est généralement plus fiable et ne nécessite pas `nodemon`.

## Dépannage courant

*   **Erreur de connexion Docker (`The system cannot find the file specified.`)** :
    Cela signifie généralement que **Docker Desktop n'est pas en cours d'exécution**. Démarrez Docker Desktop et attendez qu'il soit complètement initialisé.

*   **Erreur réseau Docker (`network ... not found`)** :
    L'état de Docker peut être incohérent. Essayez de nettoyer :
    ```bash
    docker-compose down
    docker system prune -f # -f pour forcer sans confirmation
    docker-compose up --build
    ```
*   **Port 5005 non exposé pour le débogage** :
    Si `docker ps` ne montre pas le port 5005 pour `pokes-backend`, cela signifie que la configuration dans `docker-compose.yml` n'a pas été appliquée. Assurez-vous d'avoir exécuté `docker-compose up -d --build backend` après avoir modifié le fichier.

## Gestion de Version (Git)

Ce projet est versionné avec Git. Voici quelques commandes utiles :

*   **Vérifier le statut des fichiers** :
    ```bash
    git status
    ```

*   **Ajouter les modifications pour le commit** :
    ```bash
    git add .
    # ou pour un fichier spécifique :
    # git add path/to/your/file.java
    ```

*   **Visualiser les modifications non stagées** :
    ```bash
    git diff
    ```

*   **Visualiser les modifications stagées** :
    ```bash
    git diff --staged
    ```

*   **Créer un commit** :
    ```bash
    git commit -m "Votre message de commit descriptif"
    ```

*   **Voir l'historique des commits** :
    ```bash
    git log
    ```

*   **Récupérer les dernières modifications du dépôt distant** :
    ```bash
    git pull origin main # ou le nom de votre branche principale
    ```

*   **Envoyer vos modifications vers le dépôt distant** :
    ```bash
    git push origin main # ou le nom de votre branche principale
    ```
    **Attention** : Ne poussez jamais de modifications sans être sûr de ce que vous faites et sans avoir testé vos changements.