**Contexte du Projet :**
Le projet est conteneurisé avec Docker et géré via un fichier `docker-compose.yml` à la racine.
L'architecture se compose de trois services principaux :
1.  **Backend (`backSable`)** : Une application Java Spring Boot, buildée avec Maven. Le `pom.xml` se trouve dans le dossier `backSable`.
2.  **Frontend (`FrontSable`)** : Une application Angular, buildée avec npm. Le `package.json` se trouve dans le dossier `FrontSable`.
3.  **Base de données (`db`)** : Un service PostgreSQL, qui n'a pas besoin d'être buildé par le pipeline.

**Objectif :**
Créer un `Jenkinsfile` en syntaxe déclarative qui automatise le processus de build et de déploiement pour le backend et le frontend.

**Étapes requises dans le pipeline :**
Le pipeline doit contenir les étapes (stages) suivantes :

1.  **Checkout** : Récupérer le code source depuis le SCM (Git).
2.  **Build Backend** :
    * Se placer dans le répertoire `backSable`.
    * Exécuter le build Maven pour compiler le code et créer le fichier `.jar`. Utiliser le Maven Wrapper (`mvnw`). La commande est `./mvnw clean install`.
3.  **Build Frontend** :
    * Se placer dans le répertoire `FrontSable`.
    * Installer les dépendances avec `npm install`.
    * Compiler l'application Angular avec `npm run build`.
4.  **Build Docker Images** :
    * Utiliser `docker-compose` pour builder les nouvelles images des services `backend` et `frontend` en se basant sur leurs `Dockerfile` respectifs.
5.  **Deploy Services** :
    * Utiliser `docker-compose` pour redémarrer les conteneurs `backend` et `frontend` avec les nouvelles images.

**Instructions supplémentaires :**
* Le Jenkinsfile doit se trouver à la racine du projet.
* Assume que l'agent Jenkins a Docker, Docker Compose, et Java (JDK) installés.
* Ajoute des commentaires clairs dans le code pour expliquer chaque étape du pipeline.
* Fournis uniquement le code du `Jenkinsfile` dans un seul bloc de code.