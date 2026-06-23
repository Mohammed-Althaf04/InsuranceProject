pipeline {
    agent any

    stages {

        stage('Build JAR') {
            steps {
                bat 'mvnw clean package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                bat 'docker build -t insurance-app .'
            }
        }

        stage('Stop Old Container') {
            steps {
                bat 'docker rm -f insurance-container || exit 0'
            }
        }

        stage('Run Container') {
            steps {
                bat 'docker run -d -p 8080:8080 --name insurance-container insurance-app'
            }
        }
    }
}