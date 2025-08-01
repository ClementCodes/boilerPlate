// Jenkinsfile (Declarative Pipeline)
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build & Test Backend') {
            steps {
                dir('backSable') {
                    sh 'chmod +x mvnw'
                    // Exécute le cycle de vie complet de Maven: compile, teste, et package.
                    // Les tests ne sont PLUS sautés.
                    sh './mvnw clean install'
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
            echo 'Pipeline terminé. Archivage des résultats de tests...'
            // Récupère les rapports de tests JUnit générés par Maven.
            junit 'backSable/target/surefire-reports/TEST-*.xml'
        }
    }
}