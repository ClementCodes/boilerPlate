# Journal des Décisions Techniques et Architecturales

Ce document enregistre les décisions clés prises au cours du développement du projet.

## Décision 1: Choix de l'authentification JWT
- **Date:** 2025-07-30
- **Contexte:** Nécessité d'un système d'authentification stateless pour l'API RESTful et le frontend Angular.
- **Options envisagées:** Sessions basées sur des cookies, OAuth2/OIDC, JWT.
- **Décision prise:** Implémentation de l'authentification basée sur les JSON Web Tokens (JWT).
- **Justification:** Les JWT sont adaptés aux architectures microservices et aux APIs RESTful, permettant une authentification stateless et une meilleure scalabilité. Facilite l'intégration entre Spring Boot et Angular.
- **Conséquences:** Nécessite la gestion des tokens côté client (localStorage) et la mise en place de filtres/intercepteurs pour la validation.

## Décision 2: Utilisation de Reactive Forms pour les formulaires d'authentification Angular
- **Date:** 2025-07-30
- **Contexte:** Amélioration de la robustesse et de la maintenabilité des formulaires de connexion et d'inscription.
- **Options envisagées:** Template-driven Forms (actuellement utilisés), Reactive Forms.
- **Décision prise:** Migration vers Reactive Forms pour `LoginComponent` et `RegisterComponent`.
- **Justification:** Reactive Forms offrent un contrôle plus granulaire, une meilleure testabilité, une validation plus complexe et sont plus adaptés aux formulaires dynamiques ou complexes. S'aligne avec les bonnes pratiques modernes d'Angular.
- **Conséquences:** Nécessite une refactorisation des composants existants et une compréhension des concepts de `FormGroup`, `FormControl`, `FormBuilder` et `Validators`.
