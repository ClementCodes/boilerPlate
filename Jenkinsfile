// Jenkinsfile (Declarative Pipeline) - Version Améliorée
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        // --- On lance les builds en parallèle pour gagner du temps ---
        stage('Build Applications') {
            parallel {
                stage('Build & Test Backend') {
                    steps {
                        // On se place dans le dossier du backend
                        dir('backSable') {
                            sh 'chmod +x mvnw'
                            // On utilise 'verify' pour nettoyer, compiler ET lancer les tests.
                            // C'est la commande la plus complète et la bonne pratique.
                            sh './mvnw clean verify'
                        }
                    }
                    post {
                        // On archive les résultats des tests du backend
                        always {
                           junit 'backSable/target/surefire-reports/TEST-*.xml'
                        }
                    }
                }
                stage('Build Frontend') {
                    steps {
                        // On se place dans le dossier du frontend
                        dir('FrontSable') {
                            sh 'npm install'
                            sh 'npm run build'
                        }
                    }
                }
            }
        }
        // --- Fin des builds parallèles ---

        stage('Build Docker Images') {
            steps {
                // Cette étape ne change pas, elle est correcte.
                // docker-compose va utiliser les .jar et les fichiers statiques
                // créés dans les étapes précédentes.
                sh 'docker-compose build'
            }
        }

        stage('Deploy Services') {
            steps {
                // Cette étape ne change pas. On déploie les nouvelles images.
                sh 'docker-compose up -d'
            }
        }
    }

    post {
        always {
            echo 'Pipeline terminé.'
            // On peut aussi ajouter un nettoyage du workspace si besoin
            // cleanWs()
        }
    }
}