pipeline {
    agent {
        label 'docker'
    }

    environment {
        IMAGE_NAME   = "go-counter"
        IMAGE_TAG    = "${env.BUILD_NUMBER}"
        REGISTRY_URL = "192.168.56.12:5000"
    }

    stages {
        stage('Build App Image') {
            steps {
                sh "docker build -t ${REGISTRY_URL}/${IMAGE_NAME}:${IMAGE_TAG} ."
            }
        }

        stage('Push') {
            steps {
                sh "docker push ${REGISTRY_URL}/${IMAGE_NAME}:${IMAGE_TAG}"
            }
        }

        stage('Clean') {
            steps {
                cleanWs()
            }
        }
    }
}