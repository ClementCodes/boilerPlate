// Jenkinsfile (Declarative Pipeline)
pipeline {
    // Définit l'agent sur lequel le pipeline s'exécutera
    agent any

    // Définit les différentes étapes du pipeline
    stages {
        // 1. Récupération du code source
        stage('Checkout') {
            steps {
                echo 'Récupération du code source...'
                checkout scm
            }
        }

        // 2. Lancement des tests pour le Backend
        stage('Test Backend') {
            steps {
                echo 'Lancement des tests unitaires et intégration du backend...'
                dir('backSable') {
                    sh 'chmod +x mvnw'
                    // La commande 'verify' compile, exécute les tests, et package l'application.
                    // C'est la commande standard pour une étape de CI.
                    sh './mvnw clean verify'
                }
            }
        }

        // 3. Lancement des tests pour le Frontend
        stage('Test Frontend') {
            steps {
                echo 'Lancement des tests unitaires du frontend...'
                dir('FrontSable') {
                    sh 'npm install'
                    // L'option --watch=false est cruciale pour que la commande se termine en CI
                    // L'option --browsers=ChromeHeadless lance les tests dans un navigateur sans interface graphique
                    sh 'npm test -- --watch=false --browsers=ChromeHeadless'
                }
            }
        }

        // 4. Construction des images Docker (uniquement si les tests passent)
        stage('Build Docker Images') {
            steps {
                echo 'Construction des images Docker de production...'
                // On build les images en utilisant les Dockerfiles de production (ceux avec multi-stage)
                sh 'docker-compose build backend frontend'
            }
        }

        // 5. Déploiement des services
        stage('Deploy Services') {
            steps {
                echo 'Déploiement des nouveaux conteneurs...'
                // Redémarre les services avec les nouvelles images
                sh 'docker-compose up -d --no-deps backend frontend'
            }
        }
    }

    // Actions à exécuter à la fin du pipeline
    post {
        // S'exécute toujours, que le pipeline ait réussi ou échoué
        always {
            echo 'Nettoyage du workspace...'
            // Publie les résultats des tests JUnit générés par Maven
            // Cela vous donnera un onglet "Test Result" dans Jenkins avec les détails
            junit 'backSable/target/surefire-reports/**/*.xml'
            
            // Supprime les conteneurs et réseaux Docker pour garder un environnement propre
            // (Optionnel, à commenter si vous voulez inspecter les conteneurs après un run)
            // sh 'docker-compose down'
        }
        success {
            echo 'Pipeline terminé avec succès !'
        }
        failure {
            echo 'Le pipeline a échoué.'
        }
    }
}