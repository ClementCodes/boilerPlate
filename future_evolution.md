# Évolution Future du Projet

Ce document liste les tâches et améliorations à considérer pour le développement futur du projet.

## Jenkins

*   Configurer un premier job Jenkins pour construire le backend (Maven).
*   Configurer un job Jenkins pour construire le frontend (Angular).
*   Mettre en place un pipeline CI/CD pour automatiser le build, les tests et le déploiement des applications.
*   Explorer l'intégration de tests unitaires et d'intégration dans le pipeline Jenkins.

## Backend (Java Spring Boot)

*   Implémenter les endpoints REST nécessaires pour l'application.
*   Mettre en place la couche de persistance (JPA/Hibernate) avec la base de données PostgreSQL.
*   Ajouter des tests unitaires et d'intégration pour le code du backend.
*   Sécuriser les API (authentification/autorisation).

## Frontend (Angular)

*   Développer l'interface utilisateur en fonction des maquettes ou des besoins fonctionnels.
*   Intégrer les appels aux API du backend.
*   Mettre en place la gestion des états de l'application.
*   Ajouter des tests unitaires et d'intégration pour les composants Angular.

## Docker / Docker Compose

*   **Simplifier le démarrage global** : Étudier la possibilité de lancer les applications frontend et backend (potentiellement avec leurs propres fichiers `docker-compose` séparés) et de s'assurer que Docker Desktop est démarré, le tout via une seule commande depuis la racine du projet.
*   Optimiser les images Docker pour réduire leur taille.
*   Mettre en place un registre Docker privé si nécessaire.
*   Explorer l'utilisation de volumes pour la persistance des données de l'application (si applicable au-delà de Jenkins/PostgreSQL).

## Général

*   Mettre en place un système de logging centralisé.
*   Configurer la surveillance et le monitoring des applications.
*   Déployer l'application sur un environnement de staging/production.