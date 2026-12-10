
pipeline {
    agent any

    tools {
        maven 'Maven-3.10'
    }

    environment {
        DOCKER_REPO = 'chiranjivisk04/fibonacci'
        DOCKER = '/Users/chiranjivis/.docker/bin/docker'
        PATH = "/Users/chiranjivis/.docker/bin:${env.PATH}"
    }

    stages {
        stage('Build and Test') {
            steps {
                sh 'mvn clean package'
            }
            post {
                always {
                    junit allowEmptyResults: true,
                          testResults: 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Build Docker Image') {
            steps {
                sh '"$DOCKER" build -t "$DOCKER_REPO:$BUILD_NUMBER" .'
            }
        }

        stage('Push Docker Image') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USERNAME',
                    passwordVariable: 'DOCKER_PASSWORD'
                )]) {
                    sh '''
                        echo "$DOCKER_PASSWORD" | "$DOCKER" login -u "$DOCKER_USERNAME" --password-stdin
                        "$DOCKER" push "$DOCKER_REPO:$BUILD_NUMBER"
                        "$DOCKER" logout
                    '''
                }
            }
        }
    }
}
