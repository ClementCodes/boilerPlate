# Analyse et Configuration du Projet "pokes"

Ce document récapitule l'analyse du projet "pokes" et les configurations mises en place ou discutées.

## 1. Structure Générale du Projet

Le projet "pokes" est une application web "full-stack" conteneurisée avec Docker et orchestrée par Docker Compose. Il intègre également Jenkins pour l'intégration continue.

*   **`backSable/`**: Le **backend** de l'application, développé en **Java Spring Boot** et géré par **Maven**.
*   **`FrontSable/`**: Le **frontend** de l'application, développé avec le framework **Angular**.
*   **`jenkins/`**: Contient la configuration pour l'automatisation des builds et des déploiements via **Jenkins**.
*   **`docker-compose.yml`**: Fichier de configuration pour **Docker Compose**, permettant de lancer tous les services de l'application de manière coordonnée.
*   **`.git/`**: Indique que le projet est sous gestion de version avec **Git**.
*   **`README.md`**: Fichier de documentation principal du projet, généré suite à nos discussions.
*   **`log.txt`**: Fichier temporaire utilisé pour le débogage et le partage des logs.

## 2. Démarrage et Gestion des Services Docker

Toutes les commandes Docker Compose doivent être exécutées depuis la **racine du projet** (`C:\Users\mrdom\Documents\WorkSpaces\pokes`).

### Démarrer tous les services

Pour démarrer l'ensemble de l'application (backend, frontend, PostgreSQL, Jenkins) :

```bash
docker-compose up --build
```
*   `--build` : Reconstruit les images Docker si des modifications ont été apportées aux `Dockerfile` ou au code source.

### Démarrer les services individuellement

Idéal pour le développement avec des terminaux séparés dans VS Code.

*   **Démarrer le Backend (et PostgreSQL)** :
    ```bash
    docker-compose up --build backend
    ```
    *(PostgreSQL (`db`) démarrera automatiquement car le backend en dépend.)*

*   **Démarrer le Frontend** :
    ```bash
    docker-compose up --build frontend
    ```

*   **Démarrer Jenkins** :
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

## 3. Accès aux Services

*   **Frontend (Angular)** : [http://localhost:4200](http://localhost:4200)
*   **Backend (Spring Boot)** : [http://localhost:8081](http://localhost:8081)
*   **Jenkins** : [http://localhost:8080](http://localhost:8080)
    *   Le mot de passe initial de Jenkins se trouve dans les logs du conteneur Jenkins lors de son premier démarrage, ou dans `/var/jenkins_home/secrets/initialAdminPassword` à l'intérieur du conteneur.

### Connexion à la Base de Données (PostgreSQL)

Informations pour DBeaver ou autres clients :

*   **Hôte (Host)** : `localhost`
*   **Port** : `5432`
*   **Base de données (Database)** : `sable`
*   **Utilisateur (Username)** : `sable`
*   **Mot de passe (Password)** : `sable`

## 4. Débogage du Backend (Java) avec VS Code

Le débogage à distance est configuré pour le service `backend`.

### Configuration `docker-compose.yml`

La section `backend` a été modifiée pour exposer le port 5005 et activer le débogage JVM :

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
*(Après modification, il faut reconstruire et relancer le backend : `docker-compose up -d --build backend`)*.

### Configuration VS Code (`backSable/.vscode/launch.json`)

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

### Lancer le débogage

1.  Assurez-vous que le conteneur `pokes-backend` est en cours d'exécution.
2.  Dans VS Code, ouvrez un fichier Java dans `backSable`.
3.  Placez un point d'arrêt.
4.  Allez dans l'onglet "Run and Debug", sélectionnez "Debug (Attach) - Remote" et cliquez sur le bouton vert "Start Debugging".

## 5. Gestion de Version (Git)

Commandes Git essentielles :

*   `git status` : Vérifier le statut des fichiers.
*   `git add .` ou `git add <fichier>` : Ajouter les modifications pour le commit.
*   `git diff` : Visualiser les modifications non stagées.
*   `git diff --staged` : Visualiser les modifications stagées.
*   `git commit -m "Votre message"` : Créer un commit.
*   `git log` : Voir l'historique des commits.
*   `git pull origin main` : Récupérer les dernières modifications du dépôt distant.
*   `git push origin main` : Envoyer vos modifications vers le dépôt distant.

**Note : Pour les futurs commits, veuillez utiliser des messages bilingues, avec une partie en français suivie de sa traduction en anglais, par exemple : `Sujet en français (Subject in English)` pour la première ligne, suivi du corps du message également bilingue.**

## 6. Dépannage Courant

*   **Erreur de connexion Docker (`The system cannot find the file specified.`)** : Docker Desktop n'est pas en cours d'exécution.
*   **Erreur réseau Docker (`network ... not found`)** : L'état de Docker est incohérent. Nettoyer avec `docker-compose down` puis `docker system prune -f` et relancer.
*   **Port 5005 non exposé pour le débogage** : La configuration dans `docker-compose.yml` n'a pas été appliquée. Exécuter `docker-compose up -d --build backend`.

## Problèmes de Hot-Reloading et Solutions

Le "hot-reloading" automatique du backend Spring Boot via `spring-boot-devtools` peut être capricieux sur Windows en raison de la détection des changements de fichiers à travers les volumes Docker. Si les modifications de code ne sont pas prises en compte automatiquement, la solution suivante est recommandée :

### Solution pour le Hot-Reloading (Backend sur Windows)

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

Ce problème de détection de changements est spécifique à Windows. Sur les systèmes basés sur Linux (comme Ubuntu), la détection automatique des changements par `spring-boot-devtools` via les volumes Docker est généralement plus fiable et ne nécessite pas `nodemon`. Vous prévoyez de tester sur Ubuntu pour confirmer ce comportement.

---

## 7. Configuration et Dépannage de Jenkins (Problèmes Actuels)

Nous avons rencontré plusieurs problèmes lors de la configuration de Jenkins pour construire le backend et le frontend. Voici un résumé des problèmes et des solutions tentées :

### Problèmes Résolus :

*   **`mvn: not found` (Maven non trouvé) / `Invalid tool type "nodejs"` (Type d'outil Node.js invalide) :**
    *   **Cause :** Le plugin "Configuration as Code" (CasC) n'était pas installé dans Jenkins, empêchant la lecture de `jenkins/casc.yaml` pour configurer les outils.
    *   **Solution :** Installation manuelle du plugin "Configuration as Code" et du plugin "NodeJS" via l'interface Jenkins. Configuration manuelle des outils "M3" (Maven 3.8.6) et "NodeJS 18" (Node.js 18.17.1) dans "Global Tool Configuration".

*   **`release version 21 not supported` (Version 21 non supportée) :**
    *   **Cause :** Le projet Java ciblait Java 21, mais l'image Jenkins utilise JDK 17.
    *   **Solution :** Modification de `backSable/pom.xml` pour cibler `java.version` à `17`.

*   **`Failed to determine a suitable driver class` (Pilote de base de données introuvable) :**
    *   **Cause :** Les tests du backend tentaient de se connecter à une base de données qui n'était pas disponible dans l'environnement de build Jenkins.
    *   **Solution :** Ajout de l'option `-DskipTests` à la commande `mvn clean install` dans le `Jenkinsfile` pour ignorer les tests.

*   **`Error reading archive file: zip END header not found` (Fichier zip corrompu) :**
    *   **Cause :** Cache Maven local corrompu.
    *   **Solution :** Nettoyage manuel du cache Maven (`/var/jenkins_home/.m2/repository`) à l'intérieur du conteneur Jenkins.

### Problème Actuel :

*   **`permission denied while trying to connect to the Docker daemon socket` (Permission refusée pour le socket Docker) :**
    *   **Cause :** L'utilisateur `jenkins` à l'intérieur du conteneur Jenkins n'a pas les permissions nécessaires pour interagir avec le démon Docker de l'hôte, ce qui empêche `docker build` de fonctionner.
    *   **Solutions tentées :**
        *   Ajout de `chmod -R 777 .` dans le `Jenkinsfile` (échec car l'utilisateur n'a pas la permission de changer les permissions sur les volumes montés depuis Windows).
        *   Ajout de `RUN groupadd -f docker && usermod -aG docker jenkins` dans `jenkins/Dockerfile` pour ajouter l'utilisateur `jenkins` au groupe `docker` (dernière tentative, en attente de confirmation de succès).

### Prochaine Étape :

1.  **Confirmer le succès de la dernière reconstruction Docker :** Vérifier que l'image Jenkins a été reconstruite avec succès et que l'utilisateur `jenkins` a les permissions Docker nécessaires.
2.  **Relancer le pipeline Jenkins :** Exécuter le job `pokes-full-pipeline` et analyser la sortie de la console pour voir si le build de l'image Docker du frontend réussit.

## 8. Prochains Objectifs de Développement

### Exploration des Signals Angular

L'objectif principal pour les prochaines sessions de développement est d'explorer et d'intégrer les **Signals Angular** dans l'application `FrontSable`.

Les points clés à aborder sont :
*   **Compréhension :** Étudier le fonctionnement des Signals, leurs avantages par rapport à RxJS/Observables pour la gestion d'état simple, et les cas d'usage pertinents.
*   **Implémentation :** Refactoriser un ou plusieurs composants existants pour remplacer la détection de changement basée sur `zone.js` et les `Observables` par une gestion d'état réactive basée sur les `signals`.
*   **Services :** Adapter les services (comme `welcome.service.ts`) pour qu'ils exposent des `signals` plutôt que des `Observables` lorsque c'est approprié.
*   **Performance :** Analyser l'impact sur la performance et la simplification du code.
