pipeline {
    agent any

    tools {
        maven 'M3' // Utilise l'installation Maven nommée 'M3'
        nodejs 'NodeJS 18' // Utilise l'installation Node.js nommée 'NodeJS 18'
    }

    stages {
        stage('Build Backend') {
            steps {
                dir('backSable') {
                    sh 'mvn clean install'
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
    }
}