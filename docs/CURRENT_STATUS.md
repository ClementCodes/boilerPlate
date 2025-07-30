# Statut Actuel du Projet Pokes

Ce document suit l'avancement à court terme et les tâches actives.

## Tâches en cours
- Vérification et correction des derniers problèmes liés à l'authentification (CORS, erreurs de configuration).
- Refactorisation des composants Login/Register avec Reactive Forms.

## Prochains objectifs immédiats
- Tester l'enregistrement et la connexion des utilisateurs de bout en bout.
- Commencer l'implémentation du CRUD pour les notes.

## Points de blocage / Défis
- Aucun blocage majeur identifié pour le moment.

## Tâches terminées récemment
- Mise en place de la structure de base de l'authentification Spring Boot + Angular.
- Ajout des dépendances JWT.
- Configuration initiale de Spring Security.

## Note pour la persistance de Jenkins (À reprendre)
Pour assurer la persistance et la portabilité de la configuration Jenkins (y compris les jobs de pipeline) entre différents environnements ou après recréation des conteneurs, il est crucial de:
1.  **Définir toute la configuration Jenkins dans `jenkins/casc.yaml`** (Configuration as Code).
2.  **S'assurer que les `Jenkinsfile` sont versionnés** dans le dépôt Git.
3.  **Vérifier que les variables d'environnement** nécessaires (ex: `GITLAB_USERNAME`, `GITLAB_TOKEN`) sont correctement définies (par exemple, dans un fichier `.env`).
4.  **Reconstruire et redémarrer le service Jenkins** (`docker-compose up --build jenkins`) après toute modification de `casc.yaml` ou des `Jenkinsfile` pour que les changements soient pris en compte.

Nous avons déjà décommenté la section `jobs` dans `jenkins/casc.yaml` pour créer un job de pipeline principal. La prochaine étape sera de s'assurer que le `Jenkinsfile` à la racine du projet est bien configuré pour ce pipeline.