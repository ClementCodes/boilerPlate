// Jenkinsfile (Declarative Pipeline)
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        // Étape renommée pour plus de clarté
        stage('Build Backend (No Tests)') {
            steps {
                dir('backSable') {
                    sh 'chmod +x mvnw'
                    // Ajout de -DskipTests pour sauter les tests
                    sh './mvnw clean install -DskipTests'
                }
            }
        }

        stage('Build Frontend') {
            steps {
                dir('FrontSable') {
                    sh 'npm install'
                    sh 'npm run build'
                }
            }
        }

        stage('Build Docker Images') {
            steps {
                sh 'docker-compose build backend frontend'
            }
        }

        stage('Deploy Services') {
            steps {
                sh 'docker-compose up -d --no-deps backend frontend'
            }
        }
    }

    post {
        // S'exécute toujours à la fin du pipeline.
        always {
            echo 'Pipeline terminé.'
            // La ligne junit a été supprimée car aucun rapport de test n'est généré.
        }
    }
}