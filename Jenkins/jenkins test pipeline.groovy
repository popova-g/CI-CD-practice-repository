pipeline {
    agent {
        label 'docker'
    }

    environment {
        IMAGE_TAG = "${env.BUILD_NUMBER}"
    }

    stages {
        stage('Build App Image') {
            steps {
                script {
                    sh "docker build -t go-counter:${IMAGE_TAG} ."
                }
            }
        }

        stage('Clean') {
            steps {
                cleanWs()
            }
        }
    }
}