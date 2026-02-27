pipeline {
    agent any

    triggers {
        cron('0 20 * * *')
    }

    environment {
        DOCKER_REGISTRY_URL = "192.168.56.12:5000"
    }

    stages {
        stage('Verify Images Exist') {
            steps {
                sh '''
                IMAGES=(
                  task-manager-api
                  task-manager-archiver
                  task-manager-frontend
                  task-manager-monitor
                )

                for IMAGE in "${IMAGES[@]}"; do
                  echo "Checking $IMAGE..."
                  docker pull $DOCKER_REGISTRY_URL/$IMAGE:latest
                done
                '''
            }
        }
    }
}