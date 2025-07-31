// Jenkinsfile (Declarative Pipeline)

pipeline {
    // L'agent Jenkins doit avoir Docker, Docker Compose, et Java (JDK) installés.
    agent any

    stages {
        // Étape 1: Récupérer le code source depuis Git.
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        // Étape 2: Build du Backend avec Maven.
        stage('Build Backend') {
            steps {
                // Se place dans le répertoire du backend.
                dir('backSable') {
                    // Rend le wrapper Maven exécutable (nécessaire sur les systèmes Linux).
                    sh 'chmod +x mvnw'
                    // Compile, teste et package l'application Java.
                    sh './mvnw clean install -DskipTests'
                }
            }
        }

        // Étape 3: Build du Frontend avec npm.
        stage('Build Frontend') {
            steps {
                // Se place dans le répertoire du frontend.
                dir('FrontSable') {
                    // Installe les dépendances du projet.
                    sh 'npm install'
                    // Compile l'application Angular.
                    sh 'npm run build'
                }
            }
        }

        // Étape 4: Construit les images Docker pour les deux services.
        stage('Build Docker Images') {
            steps {
                // Utilise docker-compose pour builder les nouvelles images.
                sh 'docker-compose build backend frontend'
            }
        }

        // Étape 5: Redéploie les services avec les nouvelles images.
        stage('Deploy Services') {
            steps {
                // Recrée les conteneurs backend et frontend en mode détaché.
                // --no-deps évite de redémarrer les services dont ils dépendent (ex: la DB).
                sh 'docker-compose up -d --no-deps backend frontend'
            }
        }
    }

    post {
        // S'exécute toujours à la fin du pipeline.
        always {
            echo 'Pipeline terminé.'
        }
    }
}
